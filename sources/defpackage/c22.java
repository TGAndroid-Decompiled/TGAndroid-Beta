package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class c22 extends g12 implements ss7, ka4 {
    public int A0;
    public boolean B0;
    public final zn0 M;
    public final FrameLayout N;
    public final k12 O;
    public final za P;
    public final q12 Q;
    public final ml3 R;
    public String S;
    public int T;
    public boolean U;
    public boolean V;
    public ArrayList W;
    public final HashSet a0;
    public final bg7 b0;
    public final ArrayList c0;
    public final ArrayList d0;
    public final ArrayList e0;
    public z12 f0;
    public z77 g0;
    public final boolean h0;
    public final byte i0;
    public final byte j0;
    public final t12 k0;
    public int l0;
    public int m0;
    public String n0;
    public boolean o0;
    public final t12 p0;
    public int q0;
    public boolean r0;
    public int s0;
    public String t0;
    public final t12 u0;
    public boolean v0;
    public s8d w0;
    public boolean x0;
    public boolean y0;
    public String z0;

    public c22(s12 s12Var, wue wueVar, Context context) {
        super(s12Var, wueVar, context);
        FrameLayout frameLayout;
        this.M = new zn0(0, this, t43.h, 380L, false);
        this.T = -1;
        this.W = new ArrayList();
        this.a0 = new HashSet();
        this.c0 = new ArrayList();
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.h0 = true;
        this.i0 = (byte) 2;
        this.j0 = (byte) 3;
        this.k0 = new Runnable(this) {
            public final c22 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        za zaVar = this.b.P;
                        int i = -1;
                        boolean canScrollVertically = zaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < zaVar.getChildCount()) {
                                View childAt = zaVar.getChildAt(i3);
                                int U = RecyclerView.U(childAt);
                                int top = childAt.getTop();
                                if (U >= 0) {
                                    i2 = top;
                                    i = U;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = U;
                                }
                            }
                        }
                        zaVar.j3.O(true);
                        if (!canScrollVertically) {
                            zaVar.i3.g1(0, 0);
                            return;
                        } else if (i >= 0) {
                            zaVar.i3.g1(i, i2 - zaVar.getPaddingTop());
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        c22 c22Var = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                ?? obj = new Object();
                                query.getInt(0);
                                obj.a = query.getString(1);
                                obj.b = query.getString(2);
                                obj.d = query.getString(3);
                                obj.c = (int) (query.getLong(4) / 1000);
                                query.getString(5);
                                File file = new File(obj.d);
                                fac facVar = new fac();
                                facVar.out = true;
                                facVar.id = i4;
                                facVar.peer_id = new TLObject();
                                ?? tLObject = new TLObject();
                                facVar.from_id = tLObject;
                                bnc bncVar = facVar.peer_id;
                                long e = zhf.h(c22Var.d.Q2).e();
                                tLObject.user_id = e;
                                bncVar.user_id = e;
                                facVar.date = (int) (System.currentTimeMillis() / 1000);
                                facVar.message = "";
                                facVar.attachPath = obj.d;
                                mfc mfcVar = new mfc();
                                facVar.media = mfcVar;
                                mfcVar.flags |= 3;
                                mfcVar.document = new TLRPC.TL_document();
                                facVar.flags |= 768;
                                String F = le4.F(file);
                                TLRPC.Document document = facVar.media.document;
                                document.id = 0L;
                                document.access_hash = 0L;
                                document.file_reference = new byte[0];
                                document.date = facVar.date;
                                StringBuilder sb = new StringBuilder();
                                sb.append("audio/");
                                if (F.length() <= 0) {
                                    F = "mp3";
                                }
                                sb.append(F);
                                document.mime_type = sb.toString();
                                facVar.media.document.size = (int) file.length();
                                facVar.media.document.dc_id = 0;
                                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                tL_documentAttributeAudio.duration = obj.c;
                                tL_documentAttributeAudio.title = obj.b;
                                tL_documentAttributeAudio.performer = obj.a;
                                tL_documentAttributeAudio.flags |= 3;
                                facVar.media.document.attributes.add(tL_documentAttributeAudio);
                                ?? tLObject2 = new TLObject();
                                tLObject2.file_name = file.getName();
                                facVar.media.document.attributes.add(tLObject2);
                                obj.e = new z77(c22Var.d.Q2, facVar, false, true);
                                c20 a = c20.a(file);
                                if (a != null && a.o != null) {
                                    int M = pm.M(44.0f);
                                    Bitmap bitmap = a.o;
                                    if (bitmap.getWidth() <= M && bitmap.getHeight() <= M) {
                                        obj.e.J1 = bitmap;
                                    } else {
                                        float f = M;
                                        float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                        obj.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                    }
                                }
                                arrayList.add(obj);
                                i4--;
                            }
                            query.close();
                        } catch (Exception e2) {
                            qe4.g(e2, true);
                        }
                        pm.h3(new ay1(c22Var, arrayList, (byte) 10));
                        return;
                    case 2:
                        this.b.e0();
                        return;
                    case 3:
                        this.b.f0();
                        return;
                    default:
                        c22 c22Var2 = this.b;
                        c22Var2.c0();
                        c22Var2.Q.invalidate();
                        c22Var2.d.q1(c22Var2, 0);
                        return;
                }
            }
        };
        this.m0 = -1;
        this.p0 = new Runnable(this) {
            public final c22 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        za zaVar = this.b.P;
                        int i = -1;
                        boolean canScrollVertically = zaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < zaVar.getChildCount()) {
                                View childAt = zaVar.getChildAt(i3);
                                int U = RecyclerView.U(childAt);
                                int top = childAt.getTop();
                                if (U >= 0) {
                                    i2 = top;
                                    i = U;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = U;
                                }
                            }
                        }
                        zaVar.j3.O(true);
                        if (!canScrollVertically) {
                            zaVar.i3.g1(0, 0);
                            return;
                        } else if (i >= 0) {
                            zaVar.i3.g1(i, i2 - zaVar.getPaddingTop());
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        c22 c22Var = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                ?? obj = new Object();
                                query.getInt(0);
                                obj.a = query.getString(1);
                                obj.b = query.getString(2);
                                obj.d = query.getString(3);
                                obj.c = (int) (query.getLong(4) / 1000);
                                query.getString(5);
                                File file = new File(obj.d);
                                fac facVar = new fac();
                                facVar.out = true;
                                facVar.id = i4;
                                facVar.peer_id = new TLObject();
                                ?? tLObject = new TLObject();
                                facVar.from_id = tLObject;
                                bnc bncVar = facVar.peer_id;
                                long e = zhf.h(c22Var.d.Q2).e();
                                tLObject.user_id = e;
                                bncVar.user_id = e;
                                facVar.date = (int) (System.currentTimeMillis() / 1000);
                                facVar.message = "";
                                facVar.attachPath = obj.d;
                                mfc mfcVar = new mfc();
                                facVar.media = mfcVar;
                                mfcVar.flags |= 3;
                                mfcVar.document = new TLRPC.TL_document();
                                facVar.flags |= 768;
                                String F = le4.F(file);
                                TLRPC.Document document = facVar.media.document;
                                document.id = 0L;
                                document.access_hash = 0L;
                                document.file_reference = new byte[0];
                                document.date = facVar.date;
                                StringBuilder sb = new StringBuilder();
                                sb.append("audio/");
                                if (F.length() <= 0) {
                                    F = "mp3";
                                }
                                sb.append(F);
                                document.mime_type = sb.toString();
                                facVar.media.document.size = (int) file.length();
                                facVar.media.document.dc_id = 0;
                                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                tL_documentAttributeAudio.duration = obj.c;
                                tL_documentAttributeAudio.title = obj.b;
                                tL_documentAttributeAudio.performer = obj.a;
                                tL_documentAttributeAudio.flags |= 3;
                                facVar.media.document.attributes.add(tL_documentAttributeAudio);
                                ?? tLObject2 = new TLObject();
                                tLObject2.file_name = file.getName();
                                facVar.media.document.attributes.add(tLObject2);
                                obj.e = new z77(c22Var.d.Q2, facVar, false, true);
                                c20 a = c20.a(file);
                                if (a != null && a.o != null) {
                                    int M = pm.M(44.0f);
                                    Bitmap bitmap = a.o;
                                    if (bitmap.getWidth() <= M && bitmap.getHeight() <= M) {
                                        obj.e.J1 = bitmap;
                                    } else {
                                        float f = M;
                                        float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                        obj.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                    }
                                }
                                arrayList.add(obj);
                                i4--;
                            }
                            query.close();
                        } catch (Exception e2) {
                            qe4.g(e2, true);
                        }
                        pm.h3(new ay1(c22Var, arrayList, (byte) 10));
                        return;
                    case 2:
                        this.b.e0();
                        return;
                    case 3:
                        this.b.f0();
                        return;
                    default:
                        c22 c22Var2 = this.b;
                        c22Var2.c0();
                        c22Var2.Q.invalidate();
                        c22Var2.d.q1(c22Var2, 0);
                        return;
                }
            }
        };
        this.s0 = -1;
        this.u0 = new Runnable(this) {
            public final c22 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        za zaVar = this.b.P;
                        int i = -1;
                        boolean canScrollVertically = zaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < zaVar.getChildCount()) {
                                View childAt = zaVar.getChildAt(i3);
                                int U = RecyclerView.U(childAt);
                                int top = childAt.getTop();
                                if (U >= 0) {
                                    i2 = top;
                                    i = U;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = U;
                                }
                            }
                        }
                        zaVar.j3.O(true);
                        if (!canScrollVertically) {
                            zaVar.i3.g1(0, 0);
                            return;
                        } else if (i >= 0) {
                            zaVar.i3.g1(i, i2 - zaVar.getPaddingTop());
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        c22 c22Var = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                ?? obj = new Object();
                                query.getInt(0);
                                obj.a = query.getString(1);
                                obj.b = query.getString(2);
                                obj.d = query.getString(3);
                                obj.c = (int) (query.getLong(4) / 1000);
                                query.getString(5);
                                File file = new File(obj.d);
                                fac facVar = new fac();
                                facVar.out = true;
                                facVar.id = i4;
                                facVar.peer_id = new TLObject();
                                ?? tLObject = new TLObject();
                                facVar.from_id = tLObject;
                                bnc bncVar = facVar.peer_id;
                                long e = zhf.h(c22Var.d.Q2).e();
                                tLObject.user_id = e;
                                bncVar.user_id = e;
                                facVar.date = (int) (System.currentTimeMillis() / 1000);
                                facVar.message = "";
                                facVar.attachPath = obj.d;
                                mfc mfcVar = new mfc();
                                facVar.media = mfcVar;
                                mfcVar.flags |= 3;
                                mfcVar.document = new TLRPC.TL_document();
                                facVar.flags |= 768;
                                String F = le4.F(file);
                                TLRPC.Document document = facVar.media.document;
                                document.id = 0L;
                                document.access_hash = 0L;
                                document.file_reference = new byte[0];
                                document.date = facVar.date;
                                StringBuilder sb = new StringBuilder();
                                sb.append("audio/");
                                if (F.length() <= 0) {
                                    F = "mp3";
                                }
                                sb.append(F);
                                document.mime_type = sb.toString();
                                facVar.media.document.size = (int) file.length();
                                facVar.media.document.dc_id = 0;
                                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                tL_documentAttributeAudio.duration = obj.c;
                                tL_documentAttributeAudio.title = obj.b;
                                tL_documentAttributeAudio.performer = obj.a;
                                tL_documentAttributeAudio.flags |= 3;
                                facVar.media.document.attributes.add(tL_documentAttributeAudio);
                                ?? tLObject2 = new TLObject();
                                tLObject2.file_name = file.getName();
                                facVar.media.document.attributes.add(tLObject2);
                                obj.e = new z77(c22Var.d.Q2, facVar, false, true);
                                c20 a = c20.a(file);
                                if (a != null && a.o != null) {
                                    int M = pm.M(44.0f);
                                    Bitmap bitmap = a.o;
                                    if (bitmap.getWidth() <= M && bitmap.getHeight() <= M) {
                                        obj.e.J1 = bitmap;
                                    } else {
                                        float f = M;
                                        float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                        obj.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                    }
                                }
                                arrayList.add(obj);
                                i4--;
                            }
                            query.close();
                        } catch (Exception e2) {
                            qe4.g(e2, true);
                        }
                        pm.h3(new ay1(c22Var, arrayList, (byte) 10));
                        return;
                    case 2:
                        this.b.e0();
                        return;
                    case 3:
                        this.b.f0();
                        return;
                    default:
                        c22 c22Var2 = this.b;
                        c22Var2.c0();
                        c22Var2.Q.invalidate();
                        c22Var2.d.q1(c22Var2, 0);
                        return;
                }
            }
        };
        this.A0 = -1000000000;
        ws7.f(this.d.Q2).b(this, ws7.h2);
        ws7.f(this.d.Q2).b(this, ws7.j2);
        ws7.f(this.d.Q2).b(this, ws7.i2);
        ws7.f(this.d.Q2).b(this, ws7.a4);
        this.V = true;
        Utilities.e.b(new Runnable(this) {
            public final c22 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        za zaVar = this.b.P;
                        int i = -1;
                        boolean canScrollVertically = zaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < zaVar.getChildCount()) {
                                View childAt = zaVar.getChildAt(i3);
                                int U = RecyclerView.U(childAt);
                                int top = childAt.getTop();
                                if (U >= 0) {
                                    i2 = top;
                                    i = U;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = U;
                                }
                            }
                        }
                        zaVar.j3.O(true);
                        if (!canScrollVertically) {
                            zaVar.i3.g1(0, 0);
                            return;
                        } else if (i >= 0) {
                            zaVar.i3.g1(i, i2 - zaVar.getPaddingTop());
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        c22 c22Var = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                ?? obj = new Object();
                                query.getInt(0);
                                obj.a = query.getString(1);
                                obj.b = query.getString(2);
                                obj.d = query.getString(3);
                                obj.c = (int) (query.getLong(4) / 1000);
                                query.getString(5);
                                File file = new File(obj.d);
                                fac facVar = new fac();
                                facVar.out = true;
                                facVar.id = i4;
                                facVar.peer_id = new TLObject();
                                ?? tLObject = new TLObject();
                                facVar.from_id = tLObject;
                                bnc bncVar = facVar.peer_id;
                                long e = zhf.h(c22Var.d.Q2).e();
                                tLObject.user_id = e;
                                bncVar.user_id = e;
                                facVar.date = (int) (System.currentTimeMillis() / 1000);
                                facVar.message = "";
                                facVar.attachPath = obj.d;
                                mfc mfcVar = new mfc();
                                facVar.media = mfcVar;
                                mfcVar.flags |= 3;
                                mfcVar.document = new TLRPC.TL_document();
                                facVar.flags |= 768;
                                String F = le4.F(file);
                                TLRPC.Document document = facVar.media.document;
                                document.id = 0L;
                                document.access_hash = 0L;
                                document.file_reference = new byte[0];
                                document.date = facVar.date;
                                StringBuilder sb = new StringBuilder();
                                sb.append("audio/");
                                if (F.length() <= 0) {
                                    F = "mp3";
                                }
                                sb.append(F);
                                document.mime_type = sb.toString();
                                facVar.media.document.size = (int) file.length();
                                facVar.media.document.dc_id = 0;
                                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                tL_documentAttributeAudio.duration = obj.c;
                                tL_documentAttributeAudio.title = obj.b;
                                tL_documentAttributeAudio.performer = obj.a;
                                tL_documentAttributeAudio.flags |= 3;
                                facVar.media.document.attributes.add(tL_documentAttributeAudio);
                                ?? tLObject2 = new TLObject();
                                tLObject2.file_name = file.getName();
                                facVar.media.document.attributes.add(tLObject2);
                                obj.e = new z77(c22Var.d.Q2, facVar, false, true);
                                c20 a = c20.a(file);
                                if (a != null && a.o != null) {
                                    int M = pm.M(44.0f);
                                    Bitmap bitmap = a.o;
                                    if (bitmap.getWidth() <= M && bitmap.getHeight() <= M) {
                                        obj.e.J1 = bitmap;
                                    } else {
                                        float f = M;
                                        float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                        obj.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                    }
                                }
                                arrayList.add(obj);
                                i4--;
                            }
                            query.close();
                        } catch (Exception e2) {
                            qe4.g(e2, true);
                        }
                        pm.h3(new ay1(c22Var, arrayList, (byte) 10));
                        return;
                    case 2:
                        this.b.e0();
                        return;
                    case 3:
                        this.b.f0();
                        return;
                    default:
                        c22 c22Var2 = this.b;
                        c22Var2.c0();
                        c22Var2.Q.invalidate();
                        c22Var2.d.q1(c22Var2, 0);
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.N = frameLayout2;
        k12 k12Var = new k12(this.d, wueVar, context);
        this.O = k12Var;
        q12 q12Var = new q12(context, this.d, new w12(this));
        this.Q = q12Var;
        k12Var.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
        k12Var.r.addTextChangedListener(new u(this, (byte) 10));
        k12Var.r.setHint(rf6.M0(2131745269, null));
        frameLayout2.addView(q12Var, g2i.g());
        FrameLayout.LayoutParams d = g2i.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.W.c;
        frameLayout2.addView(k12Var, d);
        ?? ml3Var = new ml3(context);
        this.R = ml3Var;
        ml3Var.setPadding(pm.M(11.0f), pm.M(21.0f), pm.M(11.0f), pm.M(21.0f));
        ml3Var.setOnAnimatedHeightChangedListener(new Runnable(this) {
            public final c22 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        za zaVar = this.b.P;
                        int i = -1;
                        boolean canScrollVertically = zaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < zaVar.getChildCount()) {
                                View childAt = zaVar.getChildAt(i3);
                                int U = RecyclerView.U(childAt);
                                int top = childAt.getTop();
                                if (U >= 0) {
                                    i2 = top;
                                    i = U;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = U;
                                }
                            }
                        }
                        zaVar.j3.O(true);
                        if (!canScrollVertically) {
                            zaVar.i3.g1(0, 0);
                            return;
                        } else if (i >= 0) {
                            zaVar.i3.g1(i, i2 - zaVar.getPaddingTop());
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        c22 c22Var = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                ?? obj = new Object();
                                query.getInt(0);
                                obj.a = query.getString(1);
                                obj.b = query.getString(2);
                                obj.d = query.getString(3);
                                obj.c = (int) (query.getLong(4) / 1000);
                                query.getString(5);
                                File file = new File(obj.d);
                                fac facVar = new fac();
                                facVar.out = true;
                                facVar.id = i4;
                                facVar.peer_id = new TLObject();
                                ?? tLObject = new TLObject();
                                facVar.from_id = tLObject;
                                bnc bncVar = facVar.peer_id;
                                long e = zhf.h(c22Var.d.Q2).e();
                                tLObject.user_id = e;
                                bncVar.user_id = e;
                                facVar.date = (int) (System.currentTimeMillis() / 1000);
                                facVar.message = "";
                                facVar.attachPath = obj.d;
                                mfc mfcVar = new mfc();
                                facVar.media = mfcVar;
                                mfcVar.flags |= 3;
                                mfcVar.document = new TLRPC.TL_document();
                                facVar.flags |= 768;
                                String F = le4.F(file);
                                TLRPC.Document document = facVar.media.document;
                                document.id = 0L;
                                document.access_hash = 0L;
                                document.file_reference = new byte[0];
                                document.date = facVar.date;
                                StringBuilder sb = new StringBuilder();
                                sb.append("audio/");
                                if (F.length() <= 0) {
                                    F = "mp3";
                                }
                                sb.append(F);
                                document.mime_type = sb.toString();
                                facVar.media.document.size = (int) file.length();
                                facVar.media.document.dc_id = 0;
                                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                tL_documentAttributeAudio.duration = obj.c;
                                tL_documentAttributeAudio.title = obj.b;
                                tL_documentAttributeAudio.performer = obj.a;
                                tL_documentAttributeAudio.flags |= 3;
                                facVar.media.document.attributes.add(tL_documentAttributeAudio);
                                ?? tLObject2 = new TLObject();
                                tLObject2.file_name = file.getName();
                                facVar.media.document.attributes.add(tLObject2);
                                obj.e = new z77(c22Var.d.Q2, facVar, false, true);
                                c20 a = c20.a(file);
                                if (a != null && a.o != null) {
                                    int M = pm.M(44.0f);
                                    Bitmap bitmap = a.o;
                                    if (bitmap.getWidth() <= M && bitmap.getHeight() <= M) {
                                        obj.e.J1 = bitmap;
                                    } else {
                                        float f = M;
                                        float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                        obj.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                    }
                                }
                                arrayList.add(obj);
                                i4--;
                            }
                            query.close();
                        } catch (Exception e2) {
                            qe4.g(e2, true);
                        }
                        pm.h3(new ay1(c22Var, arrayList, (byte) 10));
                        return;
                    case 2:
                        this.b.e0();
                        return;
                    case 3:
                        this.b.f0();
                        return;
                    default:
                        c22 c22Var2 = this.b;
                        c22Var2.c0();
                        c22Var2.Q.invalidate();
                        c22Var2.d.q1(c22Var2, 0);
                        return;
                }
            }
        });
        if (s12Var.n1 != null) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            ml3Var.addView(frameLayout3);
            ml3Var.j(frameLayout3, true, false);
            y12 y12Var = new y12(this, context, s12Var.n1, frameLayout2, wueVar, frameLayout3);
            frameLayout = frameLayout2;
            frameLayout3.addView(y12Var);
            ml3Var.setCallFragmentContextView(y12Var);
        } else {
            frameLayout = frameLayout2;
        }
        FrameLayout.LayoutParams d2 = g2i.d(-1, -2.0f, 51, 0.0f, 8.0f, 0.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d2).topMargin = dd8.v(27.0f, this.d.W.c, ((ViewGroup.MarginLayoutParams) d2).topMargin);
        frameLayout.addView(ml3Var, d2);
        za zaVar = new za((c22) this, context, s12Var.Q2, new d(this, (byte) 27), new w12(this), new w12(this), wueVar);
        this.P = zaVar;
        zaVar.j3.r = false;
        zaVar.z1();
        setBlur3Capture(zaVar);
        this.r = true;
        this.n = true;
        zaVar.setClipToPadding(false);
        zaVar.setHorizontalScrollBarEnabled(false);
        zaVar.setVerticalScrollBarEnabled(false);
        addView(zaVar, g2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        bwe.l(zaVar, 21, ave.u5, wueVar);
        zaVar.setOnScrollListener(new x(this, (byte) 18));
        addView(frameLayout, g2i.e(-1, 200, 51));
        zaVar.j3.O(false);
        c0();
        int i = this.d.Q2;
        this.b0 = new bg7(i, zhf.h(i).e());
    }

    private void setAllowNestedScrollIfShown(boolean z) {
        s12 s12Var = this.d;
        if (s12Var.K1 != this && s12Var.L1 != this) {
            return;
        }
        s12Var.M = z;
    }

    @Override
    public final void B() {
        this.a0.clear();
    }

    @Override
    public final void C() {
        if (this.g0 != null && MediaController.x().H(this.g0)) {
            MediaController.x().l(true, true, false, false);
        }
        this.g0 = null;
    }

    @Override
    public final void L(int i, int i2) {
        this.l0 = i2;
        c0();
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        if (i == 0) {
            this.Q.setFadeAlpha(f);
        }
    }

    @Override
    public final void T(g12 g12Var) {
        e0();
        this.b0.b();
        za zaVar = this.P;
        zaVar.i3.g1(0, 0);
        zaVar.j3.O(false);
    }

    @Override
    public final void V() {
        this.P.E0(0);
    }

    @Override
    public final boolean W(final boolean z, final int i, final int i2, final long j, final boolean z2) {
        HashSet hashSet = this.a0;
        if (hashSet.size() != 0 && this.f0 != null && !this.U) {
            this.U = true;
            final ArrayList arrayList = new ArrayList();
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                arrayList.add(((vr6) it.next()).e);
            }
            s12 s12Var = this.d;
            return sk.Y(s12Var.Q2, s12Var.j0(), s12Var.e0() + arrayList.size(), new yjf() {
                @Override
                public final void a(Object obj) {
                    c22 c22Var = c22.this;
                    z12 z12Var = c22Var.f0;
                    s12 s12Var2 = c22Var.d;
                    z12Var.d(arrayList, s12Var2.i0().getText(), z, i, i2, j, z2, ((Long) obj).longValue());
                    s12Var2.V(true);
                }
            }, 0L);
        }
        return false;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    public final void c0() {
        int i;
        s12 s12Var = this.d;
        if (s12Var.B2.J() > pm.M(20.0f)) {
            i = pm.M(8.0f);
            setAllowNestedScrollIfShown(false);
        } else {
            boolean l = s12Var.l();
            int i2 = this.l0;
            if (l) {
                i = (int) (i2 / 3.5f);
            } else {
                i = (i2 / 5) << 1;
            }
            setAllowNestedScrollIfShown(true);
        }
        int i3 = i + s12Var.W.c;
        this.P.setPadding(0, (int) (this.R.c(0.0f) + pm.M(56.0f) + i3), 0, this.f);
    }

    public final void d0(aff affVar, View view) {
        if (affVar != null) {
            int i = affVar.d;
            if (i == this.j0) {
                this.b0.b();
                return;
            } else if (i == this.h0) {
                e0();
                return;
            } else if (i == this.i0) {
                f0();
                return;
            }
        }
        if (!(view instanceof mia)) {
            return;
        }
        mia miaVar = (mia) view;
        vr6 vr6Var = (vr6) miaVar.getTag();
        s12 s12Var = this.d;
        s12Var.getClass();
        int i2 = 1;
        if (s12Var.L0) {
            this.U = true;
            ArrayList arrayList = new ArrayList();
            arrayList.add(vr6Var.e);
            this.f0.d(arrayList, s12Var.i0().getText(), false, 0, 0, 0L, false, 0L);
        } else {
            HashSet hashSet = this.a0;
            if (hashSet.contains(vr6Var)) {
                hashSet.remove(vr6Var);
                affVar.e = false;
                miaVar.e(false, true);
                i2 = 2;
            } else {
                if (this.T >= 0) {
                    int size = hashSet.size();
                    int i3 = this.T;
                    if (size >= i3) {
                        String a0 = rf6.a0(null, null, 2131746983, rf6.G(i3, "Files", new Object[0]));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
                        String M0 = rf6.M0(2131689472, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = M0;
                        bfVar.X = a0;
                        c50.v(null, 2131747363, alertDialog$Builder, null);
                        return;
                    }
                }
                affVar.e = true;
                hashSet.add(vr6Var);
                miaVar.e(true, true);
            }
        }
        s12Var.m1(i2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ws7.i2;
        int i4 = ws7.j2;
        za zaVar = this.P;
        int i5 = ws7.h2;
        if (i != i5 && i != i4 && i != i3) {
            if (i == ws7.a4 && objArr[0] == this.b0 && zaVar != null) {
                zaVar.j3.O(true);
            }
        } else if (i != i5 && i != i3) {
            if (i == i4 && ((z77) objArr[0]).T == 0) {
                int childCount = zaVar.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = zaVar.getChildAt(i6);
                    if (childAt instanceof mia) {
                        mia miaVar = (mia) childAt;
                        if (miaVar.getMessage() != null) {
                            miaVar.g(false, true);
                        }
                    }
                }
            }
        } else {
            int childCount2 = zaVar.getChildCount();
            for (int i7 = 0; i7 < childCount2; i7++) {
                View childAt2 = zaVar.getChildAt(i7);
                if (childAt2 instanceof mia) {
                    mia miaVar2 = (mia) childAt2;
                    if (miaVar2.getMessage() != null) {
                        miaVar2.g(false, true);
                    }
                }
            }
        }
    }

    public final void e0() {
        pm.r(this.p0);
        String str = this.S;
        int i = 3;
        if (str != null && str.length() > 0 && this.S.length() < 3) {
            if (this.o0) {
                this.o0 = false;
                g0();
                return;
            }
            return;
        }
        boolean equals = TextUtils.equals(this.n0, this.S);
        ArrayList arrayList = this.d0;
        if (!equals) {
            arrayList.clear();
            this.q0 = 0;
            this.r0 = false;
        }
        if (!arrayList.isEmpty() && !this.r0) {
            if (this.o0) {
                this.o0 = false;
                g0();
                return;
            }
            return;
        }
        int i2 = this.d.Q2;
        gg7 w1 = gg7.w1(i2);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
        int i3 = this.m0;
        if (i3 >= 0) {
            connectionsManager.cancelRequest(i3, true);
            this.m0 = -1;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.filter = new TLObject();
        String str2 = this.S;
        this.n0 = str2;
        if (str2 == null) {
            str2 = "";
        }
        tLMethod.q = str2;
        if (!arrayList.isEmpty()) {
            i = 15;
        }
        tLMethod.limit = i;
        if (arrayList.size() > 0) {
            z77 z77Var = ((vr6) c50.g(1, arrayList)).e;
            tLMethod.offset_id = z77Var.j1();
            tLMethod.offset_rate = this.q0;
            tLMethod.offset_peer = w1.n1(z77.G1(z77Var.k.peer_id));
        } else {
            tLMethod.offset_rate = 0;
            tLMethod.offset_id = 0;
            tLMethod.offset_peer = new TLObject();
        }
        this.m0 = connectionsManager.sendRequestTyped(tLMethod, new mc((byte) 0), new v12(this, w1, i2, (byte) 1));
        g0();
    }

    public final void f0() {
        pm.r(this.u0);
        if (!TextUtils.isEmpty(this.S) && this.S.length() >= 3) {
            if (!TextUtils.equals(this.t0, this.S)) {
                this.e0.clear();
                this.v0 = false;
            }
            int i = this.d.Q2;
            gg7 w1 = gg7.w1(i);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
            int i2 = this.s0;
            if (i2 >= 0) {
                connectionsManager.cancelRequest(i2, true);
                this.s0 = -1;
            }
            String str = (String) w1.r4.X.g;
            if (!TextUtils.isEmpty(str)) {
                s8d s8dVar = this.w0;
                if (s8dVar == null) {
                    TLObject g2 = w1.g2(str);
                    if (g2 instanceof s8d) {
                        s8dVar = (s8d) g2;
                    } else {
                        s8dVar = null;
                    }
                    this.w0 = s8dVar;
                }
                if (s8dVar == null) {
                    if (!this.x0 && !this.y0) {
                        this.x0 = true;
                        w1.e2().A(str, null, new mw1(this, w1, (byte) 5));
                        return;
                    }
                    return;
                }
                s8d f = zhf.h(i).f();
                ?? tLMethod = new TLMethod();
                tLMethod.bot = w1.u1(this.w0);
                tLMethod.peer = gg7.q1(f);
                String str2 = "";
                tLMethod.offset = (this.e0.isEmpty() || (r4 = this.z0) == null) ? "" : "";
                String str3 = this.S;
                if (str3 != null) {
                    str2 = str3;
                }
                this.t0 = str2;
                tLMethod.query = str2;
                this.s0 = connectionsManager.sendRequestTyped(tLMethod, new mc((byte) 0), new v12(this, w1, i, (byte) 0));
                g0();
            }
        } else if (this.B0) {
            this.B0 = false;
            g0();
        }
    }

    public final void g0() {
        t12 t12Var = this.k0;
        pm.r(t12Var);
        pm.h3(t12Var);
    }

    @Override
    public int getCurrentItemTop() {
        int i;
        za zaVar = this.P;
        if (zaVar.getChildCount() > 0) {
            boolean z = false;
            int i2 = Integer.MAX_VALUE;
            for (int i3 = 0; i3 < zaVar.getChildCount(); i3++) {
                View childAt = zaVar.getChildAt(i3);
                int U = RecyclerView.U(childAt);
                if (U == 0) {
                    z = true;
                }
                if (U >= 0 && childAt.getTop() < i2) {
                    i2 = childAt.getTop();
                }
            }
            if (i2 != Integer.MAX_VALUE) {
                int M = (((i2 - pm.M(56.0f)) - ((int) this.R.c(0.0f))) - this.d.W.c) - pm.M(8.0f);
                if (M > 0 && z) {
                    i = M;
                } else {
                    i = 0;
                }
                zn0 zn0Var = this.M;
                if (M >= 0 && z) {
                    zn0Var.a(false, true);
                } else {
                    zn0Var.a(true, true);
                    M = i;
                }
                this.N.setTranslationY(M);
                return pm.M(12.0f) + M;
            }
        }
        return Integer.MAX_VALUE;
    }

    @Override
    public int getFirstOffset() {
        return pm.M(4.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return (this.P.getPaddingTop() - pm.M(56.0f)) - ((int) this.R.c(0.0f));
    }

    public ArrayList<z77> getSelected() {
        ArrayList<z77> arrayList = new ArrayList<>();
        Iterator it = this.a0.iterator();
        while (it.hasNext()) {
            arrayList.add(((vr6) it.next()).e);
        }
        return arrayList;
    }

    @Override
    public int getSelectedItemsCount() {
        return this.a0.size();
    }

    @Override
    public ArrayList<dwe> getThemeDescriptions() {
        ArrayList<dwe> arrayList = new ArrayList<>();
        int i = ave.u5;
        za zaVar = this.P;
        arrayList.add(new dwe(zaVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(zaVar, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.c6));
        arrayList.add(new dwe(zaVar, 0, new Class[]{View.class}, ave.h0, (Drawable[]) null, (cwe) null, ave.X6));
        arrayList.add(new dwe(zaVar, 8192, new Class[]{mia.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.c7));
        arrayList.add(new dwe(zaVar, 16384, new Class[]{mia.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.e7));
        arrayList.add(new dwe(zaVar, 4, new Class[]{mia.class}, ave.Z2, (Drawable[]) null, (cwe) null, ave.A6));
        arrayList.add(new dwe(zaVar, 4, new Class[]{mia.class}, ave.a3, (Drawable[]) null, (cwe) null, ave.t6));
        return arrayList;
    }

    @Override
    public final boolean s() {
        if (this.O.h()) {
            return true;
        }
        return false;
    }

    public void setDelegate(z12 z12Var) {
        this.f0 = z12Var;
    }

    public void setMaxSelectedFiles(int i) {
        this.T = i;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(en0 en0Var) {
        wue wueVar = this.c;
        k12 k12Var = this.O;
        if (k12Var != null) {
            k12Var.setupBlurredBackground(en0Var.c(k12Var, u3h.o(wueVar), false));
        }
        ml3 ml3Var = this.R;
        if (ml3Var != null) {
            cn0 c = en0Var.c(ml3Var, u3h.o(wueVar), false);
            c.s(pm.M(24.0f));
            c.r(pm.M(7.0f));
            ml3Var.setBlurredBackground(c);
        }
    }

    @Override
    public final void w() {
        C();
        s12 s12Var = this.d;
        ws7.f(s12Var.Q2).n(this, ws7.h2);
        int i = s12Var.Q2;
        ws7.f(i).n(this, ws7.j2);
        ws7.f(i).n(this, ws7.i2);
        ws7.f(i).n(this, ws7.a4);
    }

    @Override
    public final boolean x() {
        if (this.g0 != null && MediaController.x().H(this.g0)) {
            MediaController.x().l(true, true, false, false);
        }
        return false;
    }

    @Override
    public final void u() {
    }

    @Override
    public final void G0(float f, int i) {
    }
}
