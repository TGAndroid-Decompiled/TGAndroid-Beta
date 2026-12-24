package defpackage;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class nz7 extends e implements r42, tw7 {
    public int E;
    public int F;
    public int G;
    public lz7 H;
    public boolean I;
    public final SparseArray J;
    public z92 K;
    public long L;
    public int M;
    public lz7 N;
    public u22 O;
    public Ringtone P;
    public long Q;
    public int R;
    public int S;
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public bi9 d;
    public sy0 e;
    public final k0c f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public nz7(Bundle bundle, k0c k0cVar) {
        super(bundle);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.G = 100;
        this.J = new SparseArray();
        this.M = -1;
        this.Q = 0L;
        this.f = k0cVar;
    }

    public static void f0(View view, int i, int i2) {
        if (view instanceof u43) {
            u43 u43Var = (u43) view;
            for (int i3 = 0; i3 < u43Var.getChildCount(); i3++) {
                View childAt = u43Var.getChildAt(i3);
                if (childAt instanceof ImageView) {
                    ImageView imageView = (ImageView) childAt;
                    if (imageView.getDrawable() instanceof jp2) {
                        jp2 jp2Var = (jp2) imageView.getDrawable();
                        Drawable drawable = jp2Var.a;
                        if (drawable != null) {
                            drawable.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                        }
                        Drawable drawable2 = jp2Var.b;
                        if (drawable2 != null) {
                            drawable2.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
                        }
                        childAt.invalidate();
                    }
                }
            }
        }
    }

    public static String g0(TLRPC.Document document, String str) {
        int lastIndexOf;
        if (str != null && (lastIndexOf = str.lastIndexOf(46)) != -1) {
            str = str.substring(0, lastIndexOf);
        }
        if (TextUtils.isEmpty(str) && document != null) {
            return wi6.a0("SoundNameEmpty", null, 2131744833, wi6.u(document.date, true));
        }
        return str;
    }

    @Override
    public final void A() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType("audio/mpeg");
            startActivityForResult(intent, 21);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void c0(lz7 lz7Var) {
        int i = lz7Var.c;
        SparseArray sparseArray = this.J;
        if (sparseArray.get(i) != null) {
            sparseArray.remove(lz7Var.c);
        } else if (lz7Var.a) {
            sparseArray.put(lz7Var.c, lz7Var);
        } else {
            return;
        }
        h0();
        sy0 sy0Var = this.e;
        sy0Var.m(0, ((nz7) sy0Var.d).h);
    }

    @Override
    public final View createView(Context context) {
        TLRPC.Document document;
        TLRPC.Document document2;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new pe0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new kz7(this, context));
        if (this.L == 0) {
            int i = this.M;
            if (i == 1) {
                this.simpleActionBar.setTitle(wi6.M0(2131747461, null));
            } else if (i == 0) {
                this.simpleActionBar.setTitle(wi6.M0(2131747462, null));
            } else if (i == 2) {
                this.simpleActionBar.setTitle(wi6.M0(2131747463, null));
            } else if (i == 3) {
                this.simpleActionBar.setTitle(wi6.M0(2131747459, null));
            } else if (i == 5 || i == 4) {
                this.simpleActionBar.setTitle(wi6.M0(2131747460, null));
            }
        } else {
            this.K = new z92(context, null, false, this.f);
            if (this.L < 0) {
                if (this.Q != 0) {
                    TLRPC.TL_forumTopic g = getMessagesController().j4.g(-this.L, this.Q);
                    ps4.p(this.K.getAvatarImageView(), g, false, true, this.f);
                    this.simpleActionBar.setTitle(g.title);
                } else {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.L));
                    this.K.setChatAvatar(M0);
                    this.simpleActionBar.setTitle(M0.title);
                }
            } else {
                TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(this.L));
                if (Z1 != null) {
                    this.K.setUserAvatar(Z1);
                    this.simpleActionBar.setTitle(yx2.m(0, Z1.first_name, Z1.last_name));
                }
            }
            this.simpleActionBar.setSubtitle(wi6.M0(2131747464, null));
            bm.F2(this.K.e);
            this.simpleActionBar.addView(this.K.e, n6f.d(42, 42.0f, 5, 0.0f, 0.0f, 8.0f, 0.0f));
        }
        jxa A = this.simpleActionBar.A();
        A.c(2, 2131232179, bm.M(54.0f), wi6.M0(2131745043, null));
        A.c(1, 2131232122, bm.M(54.0f), wi6.M0(2131751554, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        bi9 bi9Var = new bi9(context, null);
        this.d = bi9Var;
        bi9Var.z1();
        this.d.setSectionsDrawBackground(true);
        frameLayout.addView(this.d, n6f.c(-1.0f, -1));
        sy0 sy0Var = new sy0(this, (byte) 6);
        this.e = sy0Var;
        sy0Var.C(true);
        this.d.setAdapter(this.e);
        ((qe3) this.d.getItemAnimator()).m = false;
        ((qe3) this.d.getItemAnimator()).C = false;
        this.d.setLayoutManager(new cc6());
        this.d.setOnItemClickListener(new l0(this, context, (byte) 17));
        this.d.setOnItemLongClickListener(new rq6(this, (byte) 23));
        getMediaDataController().A0.g(false);
        this.a.clear();
        this.b.clear();
        for (int i2 = 0; i2 < getMediaDataController().A0.e.size(); i2++) {
            qx9 qx9Var = (qx9) getMediaDataController().A0.e.get(i2);
            ?? obj = new Object();
            int i3 = this.G;
            this.G = i3 + 1;
            obj.c = i3;
            obj.a = true;
            obj.d = qx9Var.c;
            TLRPC.Document document3 = qx9Var.a;
            String str = document3.file_name_fixed;
            obj.f = str;
            obj.e = document3;
            obj.f = g0(document3, str);
            obj.g = qx9Var.b;
            lz7 lz7Var = this.N;
            if (lz7Var != null && (document = lz7Var.e) != null && (document2 = qx9Var.a) != null && document.id == document2.id) {
                this.N = null;
                this.H = obj;
            }
            this.a.add(obj);
        }
        RingtoneManager ringtoneManager = new RingtoneManager(a.b);
        ringtoneManager.setType(2);
        Cursor cursor = ringtoneManager.getCursor();
        ?? obj2 = new Object();
        int i4 = this.G;
        this.G = i4 + 1;
        obj2.c = i4;
        obj2.f = wi6.M0(2131747748, null);
        this.b.add(obj2);
        ?? obj3 = new Object();
        int i5 = this.G;
        this.G = i5 + 1;
        obj3.c = i5;
        obj3.f = wi6.M0(2131751555, null);
        obj3.b = true;
        this.b.add(obj3);
        lz7 lz7Var2 = this.N;
        if (lz7Var2 != null && lz7Var2.e == null && lz7Var2.g.equals("NoSound")) {
            this.N = null;
            this.H = obj2;
        }
        lz7 lz7Var3 = this.N;
        if (lz7Var3 != null && lz7Var3.e == null && lz7Var3.g.equals("Default")) {
            this.N = null;
            this.H = obj3;
        }
        while (cursor.moveToNext()) {
            String string = cursor.getString(1);
            String str2 = cursor.getString(2) + "/" + cursor.getString(0);
            ?? obj4 = new Object();
            int i6 = this.G;
            this.G = i6 + 1;
            obj4.c = i6;
            obj4.f = string;
            obj4.g = str2;
            lz7 lz7Var4 = this.N;
            if (lz7Var4 != null && lz7Var4.e == null && lz7Var4.g.equals(str2)) {
                this.N = null;
                this.H = obj4;
            }
            this.b.add(obj4);
        }
        if (getMediaDataController().A0.f && this.H == null) {
            this.H = obj3;
            this.I = true;
        }
        i0();
        i0();
        return this.fragmentView;
    }

    public final void d0() {
        this.J.clear();
        sy0 sy0Var = this.e;
        sy0Var.m(0, ((nz7) sy0Var.d).h);
        h0();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        String name;
        TLRPC.Document document;
        TLRPC.Document document2;
        if (i == xw7.m5) {
            HashMap hashMap = new HashMap();
            int i3 = 0;
            while (true) {
                arrayList = this.a;
                if (i3 >= arrayList.size()) {
                    break;
                }
                hashMap.put(Integer.valueOf(((lz7) arrayList.get(i3)).d), (lz7) arrayList.get(i3));
                i3++;
            }
            arrayList.clear();
            for (int i4 = 0; i4 < getMediaDataController().A0.e.size(); i4++) {
                qx9 qx9Var = (qx9) getMediaDataController().A0.e.get(i4);
                ?? obj = new Object();
                lz7 lz7Var = (lz7) hashMap.get(Integer.valueOf(qx9Var.c));
                if (lz7Var != null) {
                    if (lz7Var == this.H) {
                        this.H = obj;
                    }
                    obj.c = lz7Var.c;
                } else {
                    int i5 = this.G;
                    this.G = i5 + 1;
                    obj.c = i5;
                }
                obj.a = true;
                obj.d = qx9Var.c;
                TLRPC.Document document3 = qx9Var.a;
                if (document3 != null) {
                    name = document3.file_name_fixed;
                    obj.f = name;
                } else {
                    name = new File(qx9Var.b).getName();
                    obj.f = name;
                }
                TLRPC.Document document4 = qx9Var.a;
                obj.e = document4;
                obj.f = g0(document4, name);
                obj.g = qx9Var.b;
                lz7 lz7Var2 = this.N;
                if (lz7Var2 != null && (document = lz7Var2.e) != null && (document2 = qx9Var.a) != null && document.id == document2.id) {
                    this.N = null;
                    this.H = obj;
                }
                arrayList.add(obj);
            }
            i0();
            this.e.f();
            if (getMediaDataController().A0.f && this.H == null) {
                ArrayList arrayList2 = this.b;
                if (arrayList2.size() > 0) {
                    this.N = null;
                    this.H = (lz7) arrayList2.get(0);
                }
            }
        }
    }

    public final void e0(android.content.Context r11, android.view.View r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nz7.e0(android.content.Context, android.view.View, int):void");
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override
    public final k0c getResourceProvider() {
        return this.f;
    }

    public final void h0() {
        SparseArray sparseArray = this.J;
        int size = sparseArray.size();
        dxa dxaVar = this.simpleActionBar;
        if (size > 0) {
            dxaVar.X(sparseArray.size(), this.simpleActionBar.L());
            this.simpleActionBar.e0();
            return;
        }
        dxaVar.K();
    }

    public final void i0() {
        this.n = -1;
        this.r = -1;
        this.s = -1;
        this.w = -1;
        this.y = -1;
        this.E = -1;
        this.F = -1;
        this.h = 1;
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            int i = this.h;
            this.n = i;
            int size = arrayList.size() + i;
            this.h = size;
            this.r = size;
        }
        int i2 = this.h;
        this.s = i2;
        this.h = i2 + 2;
        this.w = i2 + 1;
        ArrayList arrayList2 = this.b;
        if (!arrayList2.isEmpty()) {
            int i3 = this.h;
            int i4 = i3 + 1;
            this.h = i4;
            this.y = i3;
            this.E = i4;
            int size2 = arrayList2.size() + i4;
            this.h = size2;
            this.F = size2;
        }
        int i5 = this.h;
        this.h = i5 + 1;
        this.x = i5;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            getMediaDataController().p2((String) arrayList.get(i2));
        }
        getNotificationCenter().k(xw7.m5, new Object[0]);
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i == 21 && intent != null && this.O != null) {
            Uri data = intent.getData();
            int i3 = xw7.m5;
            boolean z = true;
            boolean z2 = false;
            if (data != null) {
                String V0 = bm.V0(intent.getData());
                if (V0 != null) {
                    if (V0.startsWith("content://")) {
                        V0 = MediaController.p(-1L, intent.getData(), "mp3");
                    }
                    if (this.O.v1.d0(new File(V0))) {
                        getMediaDataController().p2(V0);
                        getNotificationCenter().k(i3, new Object[0]);
                        z2 = z;
                    }
                }
                z = false;
                z2 = z;
            } else if (intent.getClipData() != null) {
                ClipData clipData = intent.getClipData();
                boolean z3 = false;
                for (int i4 = 0; i4 < clipData.getItemCount(); i4++) {
                    Uri uri = clipData.getItemAt(i4).getUri();
                    String uri2 = uri.toString();
                    if (uri2.startsWith("content://")) {
                        uri2 = MediaController.p(-1L, uri, "mp3");
                    }
                    if (this.O.v1.d0(new File(uri2))) {
                        getMediaDataController().p2(uri2);
                        getNotificationCenter().k(i3, new Object[0]);
                        z3 = true;
                    }
                }
                z2 = z3;
            }
            if (z2) {
                this.O.dismiss();
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        String str;
        String str2;
        if (getArguments() != null) {
            this.L = getArguments().getLong("dialog_id", 0L);
            this.Q = getArguments().getLong("topic_id", 0L);
            this.M = getArguments().getInt("type", -1);
        }
        long j = this.L;
        if (j != 0) {
            String p = vy7.p(j, this.Q, false);
            str2 = o40.j("sound_document_id_", p);
            str = o40.j("sound_path_", p);
        } else {
            int i = this.M;
            if (i == 1) {
                str = "GlobalSoundPath";
                str2 = "GlobalSoundDocId";
            } else if (i == 0) {
                str = "GroupSoundPath";
                str2 = "GroupSoundDocId";
            } else if (i == 2) {
                str = "ChannelSoundPath";
                str2 = "ChannelSoundDocId";
            } else if (i == 3) {
                str = "StoriesSoundPath";
                str2 = "StoriesSoundDocId";
            } else if (i != 4 && i != 5) {
                nm4.j("Unsupported type");
                return false;
            } else {
                str = "ReactionSoundPath";
                str2 = "ReactionSoundDocId";
            }
        }
        SharedPreferences notificationsSettings = getNotificationsSettings();
        long j2 = notificationsSettings.getLong(str2, 0L);
        String string = notificationsSettings.getString(str, "NoSound");
        ?? obj = new Object();
        this.N = obj;
        if (j2 != 0) {
            obj.e = new TLRPC.TL_document();
            this.N.e.id = j2;
        } else {
            obj.g = string;
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        String str;
        String str2;
        String str3;
        TLRPC.Document document;
        super.onFragmentDestroy();
        if (this.H != null && this.I) {
            SharedPreferences.Editor edit = getNotificationsSettings().edit();
            if (this.L != 0) {
                str = "sound_" + vy7.p(this.L, this.Q, false);
                str2 = "sound_path_" + vy7.p(this.L, this.Q, false);
                str3 = "sound_document_id_" + vy7.p(this.L, this.Q, false);
                edit.putBoolean("sound_enabled_" + vy7.p(this.L, this.Q, false), true);
            } else {
                int i = this.M;
                if (i == 1) {
                    str = "GlobalSound";
                    str2 = "GlobalSoundPath";
                    str3 = "GlobalSoundDocId";
                } else if (i == 0) {
                    str = "GroupSound";
                    str2 = "GroupSoundPath";
                    str3 = "GroupSoundDocId";
                } else if (i == 2) {
                    str = "ChannelSound";
                    str2 = "ChannelSoundPath";
                    str3 = "ChannelSoundDocId";
                } else if (i == 3) {
                    str = "StoriesSound";
                    str2 = "StoriesSoundPath";
                    str3 = "StoriesSoundDocId";
                } else if (i != 5 && i != 4) {
                    nm4.j("Unsupported type");
                    return;
                } else {
                    str = "ReactionSound";
                    str2 = "ReactionSoundPath";
                    str3 = "ReactionSoundDocId";
                }
            }
            lz7 lz7Var = this.H;
            if (lz7Var.a && (document = lz7Var.e) != null) {
                edit.putLong(str3, document.id);
                edit.putString(str, this.H.f);
                edit.putString(str2, "NoSound");
            } else if (lz7Var.g != null) {
                edit.putString(str, lz7Var.f);
                edit.putString(str2, this.H.g);
                edit.remove(str3);
            } else if (lz7Var.b) {
                edit.putString(str, "Default");
                edit.putString(str2, "Default");
                edit.remove(str3);
            } else {
                edit.putString(str, "NoSound");
                edit.putString(str2, "NoSound");
                edit.remove(str3);
            }
            edit.apply();
            if (this.L != 0) {
                getNotificationsController().c0(this.L, this.Q, true);
                return;
            }
            getNotificationsController().b0(this.M);
            getNotificationCenter().k(xw7.h0, new Object[0]);
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        getNotificationCenter().n(this, xw7.m5);
    }

    @Override
    public final void onResume() {
        super.onResume();
        getNotificationCenter().b(this, xw7.m5);
    }

    @Override
    public final void onThemeColorsChanged() {
        k0c k0cVar = this.f;
        try {
            int u0 = p0c.u0(p0c.H6, k0cVar);
            int u02 = p0c.u0(p0c.e7, k0cVar);
            if (this.d != null) {
                if (u0 != this.R || u02 != this.S) {
                    this.R = u0;
                    this.S = u02;
                    for (int i = 0; i < this.d.getChildCount(); i++) {
                        f0(this.d.getChildAt(i), u0, u02);
                    }
                    for (int i2 = 0; i2 < this.d.getCachedChildCount(); i2++) {
                        f0(this.d.S(i2), u0, u02);
                    }
                    for (int i3 = 0; i3 < this.d.getHiddenChildCount(); i3++) {
                        f0(this.d.Z(i3), u0, u02);
                    }
                    for (int i4 = 0; i4 < this.d.getAttachedScrapChildCount(); i4++) {
                        f0(this.d.R(i4), u0, u02);
                    }
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void S() {
    }

    @Override
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
    }
}
