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
public final class v58 extends e implements p62, a38 {
    public int H;
    public int I;
    public int J;
    public t58 K;
    public boolean L;
    public final SparseArray M;
    public wb2 N;
    public long O;
    public int P;
    public t58 Q;
    public t42 R;
    public Ringtone S;
    public long T;
    public int U;
    public int V;
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public oo9 d;
    public zc e;
    public final krd f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public v58(Bundle bundle, krd krdVar) {
        super(bundle);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.J = 100;
        this.M = new SparseArray();
        this.P = -1;
        this.T = 0L;
        this.f = krdVar;
    }

    public static void n0(View view, int i, int i2) {
        if (view instanceof y63) {
            y63 y63Var = (y63) view;
            for (int i3 = 0; i3 < y63Var.getChildCount(); i3++) {
                View childAt = y63Var.getChildAt(i3);
                if (childAt instanceof ImageView) {
                    ImageView imageView = (ImageView) childAt;
                    if (imageView.getDrawable() instanceof kr2) {
                        kr2 kr2Var = (kr2) imageView.getDrawable();
                        Drawable drawable = kr2Var.a;
                        if (drawable != null) {
                            drawable.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                        }
                        Drawable drawable2 = kr2Var.b;
                        if (drawable2 != null) {
                            drawable2.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
                        }
                        childAt.invalidate();
                    }
                }
            }
        }
    }

    public static String o0(TLRPC.Document document, String str) {
        int lastIndexOf;
        if (str != null && (lastIndexOf = str.lastIndexOf(46)) != -1) {
            str = str.substring(0, lastIndexOf);
        }
        if (TextUtils.isEmpty(str) && document != null) {
            return qo6.a0("SoundNameEmpty", null, 2131744805, qo6.u(document.date, true));
        }
        return str;
    }

    @Override
    public final void D() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType("audio/mpeg");
            startActivityForResult(intent, 21);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final View createView(Context context) {
        TLRPC.Document document;
        TLRPC.Document document2;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new yf0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new s58(this, context));
        if (this.O == 0) {
            int i = this.P;
            if (i == 1) {
                this.simpleActionBar.setTitle(qo6.M0(2131747433, null));
            } else if (i == 0) {
                this.simpleActionBar.setTitle(qo6.M0(2131747434, null));
            } else if (i == 2) {
                this.simpleActionBar.setTitle(qo6.M0(2131747435, null));
            } else if (i == 3) {
                this.simpleActionBar.setTitle(qo6.M0(2131747431, null));
            } else if (i == 5 || i == 4) {
                this.simpleActionBar.setTitle(qo6.M0(2131747432, null));
            }
        } else {
            this.N = new wb2(context, null, false, this.f);
            if (this.O < 0) {
                if (this.T != 0) {
                    TLRPC.TL_forumTopic g = getMessagesController().m4.g(-this.O, this.T);
                    jx4.p(this.N.getAvatarImageView(), g, false, true, this.f);
                    this.simpleActionBar.setTitle(g.title);
                } else {
                    TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-this.O));
                    this.N.setChatAvatar(O0);
                    this.simpleActionBar.setTitle(O0.title);
                }
            } else {
                TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.O));
                if (b2 != null) {
                    this.N.setUserAvatar(b2);
                    this.simpleActionBar.setTitle(b03.m(0, b2.first_name, b2.last_name));
                }
            }
            this.simpleActionBar.setSubtitle(qo6.M0(2131747436, null));
            an.F2(this.N.e);
            this.simpleActionBar.addView(this.N.e, tzg.d(42, 42.0f, 5, 0.0f, 0.0f, 8.0f, 0.0f));
        }
        t4b B = this.simpleActionBar.B();
        B.c(2, 2131232180, an.M(54.0f), qo6.M0(2131745015, null));
        B.c(1, 2131232123, an.M(54.0f), qo6.M0(2131751521, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        oo9 oo9Var = new oo9(context, null);
        this.d = oo9Var;
        oo9Var.z1();
        this.d.setSectionsDrawBackground(true);
        frameLayout.addView(this.d, tzg.c(-1.0f, -1));
        zc zcVar = new zc(this, (byte) 9);
        this.e = zcVar;
        zcVar.C(true);
        this.d.setAdapter(this.e);
        ((lh3) this.d.getItemAnimator()).m = false;
        ((lh3) this.d.getItemAnimator()).C = false;
        this.d.setLayoutManager(new xh6());
        this.d.setOnItemClickListener(new k0(this, context, (byte) 17));
        this.d.setOnItemLongClickListener(new cs6(this, (byte) 26));
        getMediaDataController().D0.g(false);
        this.a.clear();
        this.b.clear();
        for (int i2 = 0; i2 < getMediaDataController().D0.e.size(); i2++) {
            b4a b4aVar = (b4a) getMediaDataController().D0.e.get(i2);
            ?? obj = new Object();
            int i3 = this.J;
            this.J = i3 + 1;
            obj.c = i3;
            obj.a = true;
            obj.d = b4aVar.c;
            TLRPC.Document document3 = b4aVar.a;
            String str = document3.file_name_fixed;
            obj.f = str;
            obj.e = document3;
            obj.f = o0(document3, str);
            obj.g = b4aVar.b;
            t58 t58Var = this.Q;
            if (t58Var != null && (document = t58Var.e) != null && (document2 = b4aVar.a) != null && document.id == document2.id) {
                this.Q = null;
                this.K = obj;
            }
            this.a.add(obj);
        }
        RingtoneManager ringtoneManager = new RingtoneManager(a.b);
        ringtoneManager.setType(2);
        Cursor cursor = ringtoneManager.getCursor();
        ?? obj2 = new Object();
        int i4 = this.J;
        this.J = i4 + 1;
        obj2.c = i4;
        obj2.f = qo6.M0(2131747720, null);
        this.b.add(obj2);
        ?? obj3 = new Object();
        int i5 = this.J;
        this.J = i5 + 1;
        obj3.c = i5;
        obj3.f = qo6.M0(2131751522, null);
        obj3.b = true;
        this.b.add(obj3);
        t58 t58Var2 = this.Q;
        if (t58Var2 != null && t58Var2.e == null && t58Var2.g.equals("NoSound")) {
            this.Q = null;
            this.K = obj2;
        }
        t58 t58Var3 = this.Q;
        if (t58Var3 != null && t58Var3.e == null && t58Var3.g.equals("Default")) {
            this.Q = null;
            this.K = obj3;
        }
        while (cursor.moveToNext()) {
            String string = cursor.getString(1);
            String str2 = cursor.getString(2) + "/" + cursor.getString(0);
            ?? obj4 = new Object();
            int i6 = this.J;
            this.J = i6 + 1;
            obj4.c = i6;
            obj4.f = string;
            obj4.g = str2;
            t58 t58Var4 = this.Q;
            if (t58Var4 != null && t58Var4.e == null && t58Var4.g.equals(str2)) {
                this.Q = null;
                this.K = obj4;
            }
            this.b.add(obj4);
        }
        if (getMediaDataController().D0.f && this.K == null) {
            this.K = obj3;
            this.L = true;
        }
        q0();
        q0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        String name;
        TLRPC.Document document;
        TLRPC.Document document2;
        if (i == e38.n5) {
            HashMap hashMap = new HashMap();
            int i3 = 0;
            while (true) {
                arrayList = this.a;
                if (i3 >= arrayList.size()) {
                    break;
                }
                hashMap.put(Integer.valueOf(((t58) arrayList.get(i3)).d), (t58) arrayList.get(i3));
                i3++;
            }
            arrayList.clear();
            for (int i4 = 0; i4 < getMediaDataController().D0.e.size(); i4++) {
                b4a b4aVar = (b4a) getMediaDataController().D0.e.get(i4);
                ?? obj = new Object();
                t58 t58Var = (t58) hashMap.get(Integer.valueOf(b4aVar.c));
                if (t58Var != null) {
                    if (t58Var == this.K) {
                        this.K = obj;
                    }
                    obj.c = t58Var.c;
                } else {
                    int i5 = this.J;
                    this.J = i5 + 1;
                    obj.c = i5;
                }
                obj.a = true;
                obj.d = b4aVar.c;
                TLRPC.Document document3 = b4aVar.a;
                if (document3 != null) {
                    name = document3.file_name_fixed;
                    obj.f = name;
                } else {
                    name = new File(b4aVar.b).getName();
                    obj.f = name;
                }
                TLRPC.Document document4 = b4aVar.a;
                obj.e = document4;
                obj.f = o0(document4, name);
                obj.g = b4aVar.b;
                t58 t58Var2 = this.Q;
                if (t58Var2 != null && (document = t58Var2.e) != null && (document2 = b4aVar.a) != null && document.id == document2.id) {
                    this.Q = null;
                    this.K = obj;
                }
                arrayList.add(obj);
            }
            q0();
            this.e.f();
            if (getMediaDataController().D0.f && this.K == null) {
                ArrayList arrayList2 = this.b;
                if (arrayList2.size() > 0) {
                    this.Q = null;
                    this.K = (t58) arrayList2.get(0);
                }
            }
        }
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override
    public final krd getResourceProvider() {
        return this.f;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void k0(t58 t58Var) {
        int i = t58Var.c;
        SparseArray sparseArray = this.M;
        if (sparseArray.get(i) != null) {
            sparseArray.remove(t58Var.c);
        } else if (t58Var.a) {
            sparseArray.put(t58Var.c, t58Var);
        } else {
            return;
        }
        p0();
        zc zcVar = this.e;
        zcVar.m(0, ((v58) zcVar.d).h);
    }

    public final void l0() {
        this.M.clear();
        zc zcVar = this.e;
        zcVar.m(0, ((v58) zcVar.d).h);
        p0();
    }

    @Override
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            getMediaDataController().p2((String) arrayList.get(i2));
        }
        getNotificationCenter().k(e38.n5, new Object[0]);
    }

    public final void m0(android.content.Context r11, android.view.View r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v58.m0(android.content.Context, android.view.View, int):void");
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i == 21 && intent != null && this.R != null) {
            Uri data = intent.getData();
            int i3 = e38.n5;
            boolean z = true;
            boolean z2 = false;
            if (data != null) {
                String V0 = an.V0(intent.getData());
                if (V0 != null) {
                    if (V0.startsWith("content://")) {
                        V0 = MediaController.o(-1L, intent.getData(), "mp3");
                    }
                    if (this.R.y1.d0(new File(V0))) {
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
                        uri2 = MediaController.o(-1L, uri, "mp3");
                    }
                    if (this.R.y1.d0(new File(uri2))) {
                        getMediaDataController().p2(uri2);
                        getNotificationCenter().k(i3, new Object[0]);
                        z3 = true;
                    }
                }
                z2 = z3;
            }
            if (z2) {
                this.R.dismiss();
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        String str;
        String str2;
        if (getArguments() != null) {
            this.O = getArguments().getLong("dialog_id", 0L);
            this.T = getArguments().getLong("topic_id", 0L);
            this.P = getArguments().getInt("type", -1);
        }
        long j = this.O;
        if (j != 0) {
            String p = c58.p(j, this.T, false);
            str2 = w50.i("sound_document_id_", p);
            str = w50.i("sound_path_", p);
        } else {
            int i = this.P;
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
                ar4.i("Unsupported type");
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
        this.Q = obj;
        if (j2 != 0) {
            obj.e = new TLRPC.TL_document();
            this.Q.e.id = j2;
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
        if (this.K != null && this.L) {
            SharedPreferences.Editor edit = getNotificationsSettings().edit();
            if (this.O != 0) {
                str = "sound_" + c58.p(this.O, this.T, false);
                str2 = "sound_path_" + c58.p(this.O, this.T, false);
                str3 = "sound_document_id_" + c58.p(this.O, this.T, false);
                edit.putBoolean("sound_enabled_" + c58.p(this.O, this.T, false), true);
            } else {
                int i = this.P;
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
                    ar4.i("Unsupported type");
                    return;
                } else {
                    str = "ReactionSound";
                    str2 = "ReactionSoundPath";
                    str3 = "ReactionSoundDocId";
                }
            }
            t58 t58Var = this.K;
            if (t58Var.a && (document = t58Var.e) != null) {
                edit.putLong(str3, document.id);
                edit.putString(str, this.K.f);
                edit.putString(str2, "NoSound");
            } else if (t58Var.g != null) {
                edit.putString(str, t58Var.f);
                edit.putString(str2, this.K.g);
                edit.remove(str3);
            } else if (t58Var.b) {
                edit.putString(str, "Default");
                edit.putString(str2, "Default");
                edit.remove(str3);
            } else {
                edit.putString(str, "NoSound");
                edit.putString(str2, "NoSound");
                edit.remove(str3);
            }
            edit.apply();
            if (this.O != 0) {
                getNotificationsController().c0(this.O, this.T, true);
                return;
            }
            getNotificationsController().b0(this.P);
            getNotificationCenter().k(e38.h0, new Object[0]);
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        getNotificationCenter().n(this, e38.n5);
    }

    @Override
    public final void onResume() {
        super.onResume();
        getNotificationCenter().b(this, e38.n5);
    }

    @Override
    public final void onThemeColorsChanged() {
        krd krdVar = this.f;
        try {
            int u0 = ord.u0(ord.H6, krdVar);
            int u02 = ord.u0(ord.e7, krdVar);
            if (this.d != null) {
                if (u0 != this.U || u02 != this.V) {
                    this.U = u0;
                    this.V = u02;
                    for (int i = 0; i < this.d.getChildCount(); i++) {
                        n0(this.d.getChildAt(i), u0, u02);
                    }
                    for (int i2 = 0; i2 < this.d.getCachedChildCount(); i2++) {
                        n0(this.d.S(i2), u0, u02);
                    }
                    for (int i3 = 0; i3 < this.d.getHiddenChildCount(); i3++) {
                        n0(this.d.Z(i3), u0, u02);
                    }
                    for (int i4 = 0; i4 < this.d.getAttachedScrapChildCount(); i4++) {
                        n0(this.d.R(i4), u0, u02);
                    }
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void p0() {
        SparseArray sparseArray = this.M;
        int size = sparseArray.size();
        n4b n4bVar = this.simpleActionBar;
        if (size > 0) {
            n4bVar.Z(sparseArray.size(), this.simpleActionBar.M());
            this.simpleActionBar.h0();
            return;
        }
        n4bVar.L();
    }

    public final void q0() {
        this.n = -1;
        this.r = -1;
        this.s = -1;
        this.w = -1;
        this.y = -1;
        this.H = -1;
        this.I = -1;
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
            this.H = i4;
            int size2 = arrayList2.size() + i4;
            this.h = size2;
            this.I = size2;
        }
        int i5 = this.h;
        this.h = i5 + 1;
        this.x = i5;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void Y() {
    }

    @Override
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
    }
}
