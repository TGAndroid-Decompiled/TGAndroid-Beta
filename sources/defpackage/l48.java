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
public final class l48 extends e implements z52, r18 {
    public int H;
    public int I;
    public int J;
    public j48 K;
    public boolean L;
    public final SparseArray M;
    public db2 N;
    public long O;
    public int P;
    public j48 Q;
    public d42 R;
    public Ringtone S;
    public long T;
    public int U;
    public int V;
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public bn9 d;
    public kz0 e;
    public final f6c f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public l48(Bundle bundle, f6c f6cVar) {
        super(bundle);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.J = 100;
        this.M = new SparseArray();
        this.P = -1;
        this.T = 0L;
        this.f = f6cVar;
    }

    public static void m0(View view, int i, int i2) {
        if (view instanceof c63) {
            c63 c63Var = (c63) view;
            for (int i3 = 0; i3 < c63Var.getChildCount(); i3++) {
                View childAt = c63Var.getChildAt(i3);
                if (childAt instanceof ImageView) {
                    ImageView imageView = (ImageView) childAt;
                    if (imageView.getDrawable() instanceof pq2) {
                        pq2 pq2Var = (pq2) imageView.getDrawable();
                        Drawable drawable = pq2Var.a;
                        if (drawable != null) {
                            drawable.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                        }
                        Drawable drawable2 = pq2Var.b;
                        if (drawable2 != null) {
                            drawable2.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
                        }
                        childAt.invalidate();
                    }
                }
            }
        }
    }

    public static String n0(TLRPC.Document document, String str) {
        int lastIndexOf;
        if (str != null && (lastIndexOf = str.lastIndexOf(46)) != -1) {
            str = str.substring(0, lastIndexOf);
        }
        if (TextUtils.isEmpty(str) && document != null) {
            return on6.a0("SoundNameEmpty", null, 2131744876, on6.u(document.date, true));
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
            pj4.g(e, true);
        }
    }

    @Override
    public final View createView(Context context) {
        TLRPC.Document document;
        TLRPC.Document document2;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new af0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new i48(this, context));
        if (this.O == 0) {
            int i = this.P;
            if (i == 1) {
                this.simpleActionBar.setTitle(on6.M0(2131747474, null));
            } else if (i == 0) {
                this.simpleActionBar.setTitle(on6.M0(2131747475, null));
            } else if (i == 2) {
                this.simpleActionBar.setTitle(on6.M0(2131747476, null));
            } else if (i == 3) {
                this.simpleActionBar.setTitle(on6.M0(2131747472, null));
            } else if (i == 5 || i == 4) {
                this.simpleActionBar.setTitle(on6.M0(2131747473, null));
            }
        } else {
            this.N = new db2(context, null, false, this.f);
            if (this.O < 0) {
                if (this.T != 0) {
                    TLRPC.TL_forumTopic f = getMessagesController().m4.f(-this.O, this.T);
                    lw4.p(this.N.getAvatarImageView(), f, false, true, this.f);
                    this.simpleActionBar.setTitle(f.title);
                } else {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.O));
                    this.N.setChatAvatar(M0);
                    this.simpleActionBar.setTitle(M0.title);
                }
            } else {
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.O));
                if (X1 != null) {
                    this.N.setUserAvatar(X1);
                    this.simpleActionBar.setTitle(gz2.m(0, X1.first_name, X1.last_name));
                }
            }
            this.simpleActionBar.setSubtitle(on6.M0(2131747477, null));
            cm.E2(this.N.e);
            this.simpleActionBar.addView(this.N.e, zdf.d(42, 42.0f, 5, 0.0f, 0.0f, 8.0f, 0.0f));
        }
        f3b z = this.simpleActionBar.z();
        z.c(2, 2131232179, cm.M(54.0f), on6.M0(2131745057, null));
        z.c(1, 2131232122, cm.M(54.0f), on6.M0(2131751557, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        bn9 bn9Var = new bn9(context, null);
        this.d = bn9Var;
        bn9Var.y1();
        this.d.setSectionsDrawBackground(true);
        frameLayout.addView(this.d, zdf.c(-1.0f, -1));
        kz0 kz0Var = new kz0(this, (byte) 6);
        this.e = kz0Var;
        kz0Var.C(true);
        this.d.setAdapter(this.e);
        ((pg3) this.d.getItemAnimator()).m = false;
        ((pg3) this.d.getItemAnimator()).C = false;
        this.d.setLayoutManager(new ug6());
        this.d.setOnItemClickListener(new k0(this, context, (byte) 17));
        this.d.setOnItemLongClickListener(new vw6(this, (byte) 22));
        getMediaDataController().D0.g(false);
        this.a.clear();
        this.b.clear();
        for (int i2 = 0; i2 < getMediaDataController().D0.e.size(); i2++) {
            s2a s2aVar = (s2a) getMediaDataController().D0.e.get(i2);
            ?? obj = new Object();
            int i3 = this.J;
            this.J = i3 + 1;
            obj.c = i3;
            obj.a = true;
            obj.d = s2aVar.c;
            TLRPC.Document document3 = s2aVar.a;
            String str = document3.file_name_fixed;
            obj.f = str;
            obj.e = document3;
            obj.f = n0(document3, str);
            obj.g = s2aVar.b;
            j48 j48Var = this.Q;
            if (j48Var != null && (document = j48Var.e) != null && (document2 = s2aVar.a) != null && document.id == document2.id) {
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
        obj2.f = on6.M0(2131747761, null);
        this.b.add(obj2);
        ?? obj3 = new Object();
        int i5 = this.J;
        this.J = i5 + 1;
        obj3.c = i5;
        obj3.f = on6.M0(2131751558, null);
        obj3.b = true;
        this.b.add(obj3);
        j48 j48Var2 = this.Q;
        if (j48Var2 != null && j48Var2.e == null && j48Var2.g.equals("NoSound")) {
            this.Q = null;
            this.K = obj2;
        }
        j48 j48Var3 = this.Q;
        if (j48Var3 != null && j48Var3.e == null && j48Var3.g.equals("Default")) {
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
            j48 j48Var4 = this.Q;
            if (j48Var4 != null && j48Var4.e == null && j48Var4.g.equals(str2)) {
                this.Q = null;
                this.K = obj4;
            }
            this.b.add(obj4);
        }
        if (getMediaDataController().D0.f && this.K == null) {
            this.K = obj3;
            this.L = true;
        }
        p0();
        p0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        String name;
        TLRPC.Document document;
        TLRPC.Document document2;
        if (i == v18.j5) {
            HashMap hashMap = new HashMap();
            int i3 = 0;
            while (true) {
                arrayList = this.a;
                if (i3 >= arrayList.size()) {
                    break;
                }
                hashMap.put(Integer.valueOf(((j48) arrayList.get(i3)).d), (j48) arrayList.get(i3));
                i3++;
            }
            arrayList.clear();
            for (int i4 = 0; i4 < getMediaDataController().D0.e.size(); i4++) {
                s2a s2aVar = (s2a) getMediaDataController().D0.e.get(i4);
                ?? obj = new Object();
                j48 j48Var = (j48) hashMap.get(Integer.valueOf(s2aVar.c));
                if (j48Var != null) {
                    if (j48Var == this.K) {
                        this.K = obj;
                    }
                    obj.c = j48Var.c;
                } else {
                    int i5 = this.J;
                    this.J = i5 + 1;
                    obj.c = i5;
                }
                obj.a = true;
                obj.d = s2aVar.c;
                TLRPC.Document document3 = s2aVar.a;
                if (document3 != null) {
                    name = document3.file_name_fixed;
                    obj.f = name;
                } else {
                    name = new File(s2aVar.b).getName();
                    obj.f = name;
                }
                TLRPC.Document document4 = s2aVar.a;
                obj.e = document4;
                obj.f = n0(document4, name);
                obj.g = s2aVar.b;
                j48 j48Var2 = this.Q;
                if (j48Var2 != null && (document = j48Var2.e) != null && (document2 = s2aVar.a) != null && document.id == document2.id) {
                    this.Q = null;
                    this.K = obj;
                }
                arrayList.add(obj);
            }
            p0();
            this.e.f();
            if (getMediaDataController().D0.f && this.K == null) {
                ArrayList arrayList2 = this.b;
                if (arrayList2.size() > 0) {
                    this.Q = null;
                    this.K = (j48) arrayList2.get(0);
                }
            }
        }
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override
    public final f6c getResourceProvider() {
        return this.f;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(j48 j48Var) {
        int i = j48Var.c;
        SparseArray sparseArray = this.M;
        if (sparseArray.get(i) != null) {
            sparseArray.remove(j48Var.c);
        } else if (j48Var.a) {
            sparseArray.put(j48Var.c, j48Var);
        } else {
            return;
        }
        o0();
        kz0 kz0Var = this.e;
        kz0Var.m(0, ((l48) kz0Var.d).h);
    }

    public final void k0() {
        this.M.clear();
        kz0 kz0Var = this.e;
        kz0Var.m(0, ((l48) kz0Var.d).h);
        o0();
    }

    public final void l0(android.content.Context r11, android.view.View r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l48.l0(android.content.Context, android.view.View, int):void");
    }

    @Override
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            getMediaDataController().o2((String) arrayList.get(i2));
        }
        getNotificationCenter().k(v18.j5, new Object[0]);
    }

    public final void o0() {
        SparseArray sparseArray = this.M;
        int size = sparseArray.size();
        z2b z2bVar = this.simpleActionBar;
        if (size > 0) {
            z2bVar.X(sparseArray.size(), this.simpleActionBar.K());
            this.simpleActionBar.e0();
            return;
        }
        z2bVar.J();
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i == 21 && intent != null && this.R != null) {
            Uri data = intent.getData();
            int i3 = v18.j5;
            boolean z = true;
            boolean z2 = false;
            if (data != null) {
                String U0 = cm.U0(intent.getData());
                if (U0 != null) {
                    if (U0.startsWith("content://")) {
                        U0 = MediaController.o(-1L, intent.getData(), "mp3");
                    }
                    if (this.R.y1.d0(new File(U0))) {
                        getMediaDataController().o2(U0);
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
                        getMediaDataController().o2(uri2);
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
            String p = t38.p(j, this.T, false);
            str2 = y40.i("sound_document_id_", p);
            str = y40.i("sound_path_", p);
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
                cq4.i("Unsupported type");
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
                str = "sound_" + t38.p(this.O, this.T, false);
                str2 = "sound_path_" + t38.p(this.O, this.T, false);
                str3 = "sound_document_id_" + t38.p(this.O, this.T, false);
                edit.putBoolean("sound_enabled_" + t38.p(this.O, this.T, false), true);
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
                    cq4.i("Unsupported type");
                    return;
                } else {
                    str = "ReactionSound";
                    str2 = "ReactionSoundPath";
                    str3 = "ReactionSoundDocId";
                }
            }
            j48 j48Var = this.K;
            if (j48Var.a && (document = j48Var.e) != null) {
                edit.putLong(str3, document.id);
                edit.putString(str, this.K.f);
                edit.putString(str2, "NoSound");
            } else if (j48Var.g != null) {
                edit.putString(str, j48Var.f);
                edit.putString(str2, this.K.g);
                edit.remove(str3);
            } else if (j48Var.b) {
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
            getNotificationCenter().k(v18.h0, new Object[0]);
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        getNotificationCenter().n(this, v18.j5);
    }

    @Override
    public final void onResume() {
        super.onResume();
        getNotificationCenter().b(this, v18.j5);
    }

    @Override
    public final void onThemeColorsChanged() {
        f6c f6cVar = this.f;
        try {
            int u0 = j6c.u0(j6c.H6, f6cVar);
            int u02 = j6c.u0(j6c.e7, f6cVar);
            if (this.d != null) {
                if (u0 != this.U || u02 != this.V) {
                    this.U = u0;
                    this.V = u02;
                    for (int i = 0; i < this.d.getChildCount(); i++) {
                        m0(this.d.getChildAt(i), u0, u02);
                    }
                    for (int i2 = 0; i2 < this.d.getCachedChildCount(); i2++) {
                        m0(this.d.S(i2), u0, u02);
                    }
                    for (int i3 = 0; i3 < this.d.getHiddenChildCount(); i3++) {
                        m0(this.d.Z(i3), u0, u02);
                    }
                    for (int i4 = 0; i4 < this.d.getAttachedScrapChildCount(); i4++) {
                        m0(this.d.R(i4), u0, u02);
                    }
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void p0() {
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
