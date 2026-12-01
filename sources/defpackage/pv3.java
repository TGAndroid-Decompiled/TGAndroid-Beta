package defpackage;

import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import androidx.media3.decoder.ffmpeg.FfmpegAudioDecoder;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.OnTokenCanceledListener;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.WriteToSocketDelegate;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.FiltersSetupActivity;
public final class pv3 implements ed, wa9, m7, qhc, fb6, m38, za3, WriteToSocketDelegate, k8, eb9, OnTokenCanceledListener, xi0, mf9, jb9, OnSuccessListener, uv7, h15 {
    public final byte a;
    public final Object b;

    public pv3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(ab3 ab3Var) {
        ((FfmpegAudioDecoder) this.b).o((SimpleDecoderOutputBuffer) ab3Var);
    }

    @Override
    public final void b(o38 o38Var) {
        ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
        ArrayList arrayList = ExternalActionActivity.y;
        vja.B = false;
        Intent intent = externalActionActivity.h;
        if (intent != null) {
            externalActionActivity.d(intent, externalActionActivity.n, externalActionActivity.w, true, externalActionActivity.r, externalActionActivity.s ? 1 : 0);
            externalActionActivity.h = null;
        }
        externalActionActivity.c.e0();
        if (gl.P1()) {
            externalActionActivity.d.e0();
        }
        nr7.e().k(nr7.o0, o38Var);
    }

    @Override
    public final boolean c(int i, View view) {
        zv4 zv4Var = (zv4) this.b;
        ArrayList arrayList = zv4Var.c0;
        ArrayList arrayList2 = zv4Var.k0;
        if (i >= 2 && zv4Var.a0 != null && (view instanceof vv4)) {
            int i2 = i - 2;
            if (zv4Var.d0) {
                if (i2 != 0) {
                    i2 = i - 3;
                } else {
                    return false;
                }
            } else if (zv4Var.e0) {
                if (i2 < 0 || i2 >= arrayList.size()) {
                    i2 -= arrayList.size();
                } else {
                    return false;
                }
            }
            if (i2 >= 0 && i2 < zv4Var.g0.size()) {
                sr6 sr6Var = (sr6) zv4Var.g0.get(i2);
                if (arrayList2.isEmpty() && !zv4Var.R) {
                    if (arrayList2.contains(sr6Var)) {
                        arrayList2.remove(sr6Var);
                    } else if (arrayList2.size() + 1 > zv4Var.S) {
                        int i3 = -zv4Var.O;
                        zv4Var.O = i3;
                        gl.B3(i3, view, null);
                        jx0.APP_ERROR.a();
                        return true;
                    } else {
                        arrayList2.add(sr6Var);
                    }
                    gl.W3(zv4Var.d);
                    zv4Var.k();
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final long d(long j) {
        fm4 fm4Var = (fm4) this.b;
        return jhc.j((j * fm4Var.e) / 1000000, 0L, fm4Var.j - 1);
    }

    @Override
    public final void e() {
        ((nx3) this.b).invalidate();
    }

    @Override
    public final void f(long j, m28 m28Var) {
        f1e.a(j, m28Var, ((gt4) this.b).K);
    }

    @Override
    public final int g() {
        return ctb.v0(ctb.a7, ((qz4) this.b).H0);
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                ((pk8) obj).B((rw6) obj2);
                return;
            case 9:
                ((pk8) obj).l((a00) obj2);
                return;
            case 10:
                ((pk8) obj).m((f7c) obj2);
                return;
            case 11:
                ((pk8) obj).x((t53) obj2);
                return;
            case 12:
                ((pk8) obj).B(((u74) obj2).a.Q);
                return;
            case 13:
                ((pk8) obj).L((gj7) obj2);
                return;
            default:
                ((pk8) obj).G((ce9) obj2);
                return;
        }
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        TLRPC.StickerSet stickerSet;
        TLRPC.Document document;
        boolean z;
        boolean z2;
        float f;
        TLRPC.StickerSet stickerSet2;
        TLRPC.Document document2;
        boolean z3;
        boolean z4;
        byte b = this.a;
        boolean z5 = false;
        Object obj3 = this.b;
        switch (b) {
            case 4:
                x24 x24Var = (x24) obj3;
                fdc fdcVar = (fdc) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f2 = (Float) serializable;
                Float f3 = (Float) serializable2;
                s24 s24Var = x24Var.c;
                x34 x34Var = x24Var.G;
                qm0 qm0Var = x34Var.b;
                Object obj4 = fdcVar.H;
                if (obj4 instanceof TLRPC.StickerSetCovered) {
                    q24 q24Var = (q24) fdcVar.I;
                    long j = x24Var.d;
                    TLRPC.StickerSet stickerSet3 = ((TLRPC.StickerSetCovered) obj4).set;
                    long j2 = stickerSet3.id;
                    if (j == j2) {
                        x24Var.d = 0L;
                        stickerSet3 = null;
                    } else {
                        x24Var.d = j2;
                        x24Var.f = q24Var.d;
                        x24Var.e = stickerSet3;
                    }
                    stickerSet = stickerSet3;
                } else {
                    if (obj4 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj4;
                        long j3 = x24Var.d;
                        TLRPC.StickerSet stickerSet4 = tL_messages_stickerSet.set;
                        long j4 = stickerSet4.id;
                        if (j3 == j4) {
                            x24Var.d = 0L;
                        } else {
                            x24Var.d = j4;
                            x24Var.f = tL_messages_stickerSet.documents;
                            x24Var.e = stickerSet4;
                            stickerSet = stickerSet4;
                        }
                    }
                    stickerSet = null;
                }
                int childCount = s24Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    ar4 ar4Var = (ar4) s24Var.getChildAt(i);
                    if (ar4Var != view) {
                        ar4Var.a(false, true);
                    }
                }
                if (x24Var.d != 0 && x24Var.f.size() < x24Var.e.count) {
                    ov6 d0 = ov6.d0(x34Var.d1);
                    TLRPC.StickerSet stickerSet5 = x24Var.e;
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID.id = stickerSet5.id;
                    tL_inputStickerSetID.access_hash = stickerSet5.access_hash;
                    TLRPC.TL_messages_stickerSet n0 = d0.n0(tL_inputStickerSetID, false);
                    if (n0 != null) {
                        x24Var.f = n0.documents;
                    }
                }
                TLObject tLObject = (TLObject) fdcVar.H;
                zq4 zq4Var = x34Var.M;
                ArrayList arrayList = x24Var.f;
                if (arrayList != null && !arrayList.isEmpty()) {
                    document = (TLRPC.Document) x24Var.f.get(0);
                } else {
                    document = null;
                }
                if (qm0Var.e > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                x34Var.J(zq4Var, tLObject, stickerSet, document, true, z);
                ar4 ar4Var2 = (ar4) view;
                if (x24Var.d != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ar4Var2.a(z2, true);
                if (x24Var.d != 0) {
                    z5 = true;
                }
                qm0Var.a(z5, true);
                x24Var.f();
                x34Var.W.a();
                if (x24Var.d != 0) {
                    s24Var.R1(view);
                    return;
                }
                return;
            case 5:
            default:
                q44 q44Var = (q44) obj3;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f4 = (Float) serializable;
                Float f5 = (Float) serializable2;
                if (((fdc) obj).d == 1 && q44Var.b != null) {
                    boolean z6 = !q44Var.c;
                    q44Var.c = z6;
                    bp0 bp0Var = q44Var.h;
                    if (bp0Var != null) {
                        bp0Var.a(Boolean.valueOf(z6), Boolean.valueOf(q44Var.d), Boolean.valueOf(q44Var.e));
                    }
                    ((zpb) view2).setChecked(q44Var.c);
                    q44Var.f.g3.O(true);
                    return;
                }
                return;
            case 6:
                s34 s34Var = (s34) obj3;
                fdc fdcVar2 = (fdc) obj;
                View view3 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f6 = (Float) serializable;
                Float f7 = (Float) serializable2;
                s24 s24Var2 = s34Var.c;
                x34 x34Var2 = s34Var.R;
                qm0 qm0Var2 = x34Var2.a;
                Object obj5 = fdcVar2.H;
                if (obj5 instanceof TLRPC.StickerSetCovered) {
                    q24 q24Var2 = (q24) fdcVar2.I;
                    long j5 = s34Var.d;
                    TLRPC.StickerSet stickerSet6 = ((TLRPC.StickerSetCovered) obj5).set;
                    f = 0.0f;
                    long j6 = stickerSet6.id;
                    if (j5 == j6) {
                        s34Var.d = 0L;
                        stickerSet6 = null;
                    } else {
                        s34Var.d = j6;
                        s34Var.f = q24Var2.d;
                        s34Var.e = stickerSet6;
                    }
                    stickerSet2 = stickerSet6;
                } else {
                    f = 0.0f;
                    if (obj5 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj5;
                        long j7 = s34Var.d;
                        stickerSet2 = tL_messages_stickerSet2.set;
                        long j8 = stickerSet2.id;
                        if (j7 == j8) {
                            s34Var.d = 0L;
                        } else {
                            s34Var.d = j8;
                            s34Var.f = tL_messages_stickerSet2.documents;
                            s34Var.e = stickerSet2;
                        }
                    }
                    stickerSet2 = null;
                }
                int childCount2 = s24Var2.getChildCount();
                for (int i2 = 0; i2 < childCount2; i2++) {
                    ar4 ar4Var3 = (ar4) s24Var2.getChildAt(i2);
                    if (ar4Var3 != view3) {
                        ar4Var3.a(false, true);
                    }
                }
                if (s34Var.d != 0 && s34Var.f.size() < s34Var.e.count) {
                    ov6 d02 = ov6.d0(x34Var2.d1);
                    TLRPC.StickerSet stickerSet7 = s34Var.e;
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID2.id = stickerSet7.id;
                    tL_inputStickerSetID2.access_hash = stickerSet7.access_hash;
                    TLRPC.TL_messages_stickerSet n02 = d02.n0(tL_inputStickerSetID2, false);
                    if (n02 != null) {
                        s34Var.f = n02.documents;
                    }
                }
                TLObject tLObject2 = (TLObject) fdcVar2.H;
                zq4 zq4Var2 = x34Var2.O;
                ArrayList arrayList2 = s34Var.f;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    document2 = (TLRPC.Document) s34Var.f.get(0);
                } else {
                    document2 = null;
                }
                if (qm0Var2.e > f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                x34Var2.J(zq4Var2, tLObject2, stickerSet2, document2, false, z3);
                ar4 ar4Var4 = (ar4) view3;
                if (s34Var.d != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                ar4Var4.a(z4, true);
                if (s34Var.d != 0) {
                    z5 = true;
                }
                qm0Var2.a(z5, true);
                s34Var.f();
                x34Var2.H0.a();
                if (s34Var.d != 0) {
                    s24Var2.R1(view3);
                    return;
                }
                return;
        }
    }

    @Override
    public final void m(int i) {
        ArrayList arrayList;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        String str;
        Context context;
        uz3 uz3Var = (uz3) this.b;
        Pattern pattern = uz3.L1;
        e eVar = uz3Var.i1;
        gz3 gz3Var = uz3Var.k1;
        if (gz3Var != null && (arrayList = gz3Var.b) != null && !arrayList.isEmpty()) {
            TLRPC.StickerSet stickerSet = ((TLRPC.TL_messages_stickerSet) gz3Var.b.get(0)).set;
            if (stickerSet != null && stickerSet.emojis) {
                str = "https://" + fg7.s1(uz3Var.a).N2 + "/addemoji/" + tL_messages_stickerSet.set.short_name;
            } else {
                str = "https://" + fg7.s1(uz3Var.a).N2 + "/addstickers/" + tL_messages_stickerSet.set.short_name;
            }
            String str2 = str;
            if (i == 1) {
                if (eVar != null) {
                    context = eVar.getParentActivity();
                } else {
                    context = null;
                }
                if (context == null) {
                    context = uz3Var.getContext();
                }
                jz3 jz3Var = new jz3(uz3Var, context, str2, str2, uz3Var.H0);
                if (eVar != null) {
                    eVar.showDialog(jz3Var);
                } else {
                    jz3Var.show();
                }
            } else if (i == 2) {
                try {
                    gl.g(str2);
                    new p31((FrameLayout) uz3Var.b, uz3Var.H0).k(false).j();
                } catch (Exception e) {
                    ae4.g(e, true);
                }
            }
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        gg4 gg4Var = (gg4) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && gg4Var.y.isShowing()) {
            gg4Var.y.d(true);
        }
    }

    @Override
    public final void onCanceled() {
        Runnable runnable = ((Runnable[]) this.b)[0];
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        ((q23) this.b).invoke(obj);
    }

    @Override
    public final e8d q0(View view, e8d e8dVar) {
        ((wy4) this.b).m1.j(e8dVar);
        return e8d.b;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((rv3) obj).a.d.p();
                return;
            case 5:
                ov6 d0 = ov6.d0(((p34) obj).w.d1);
                d0.getConnectionsManager().sendRequest(new TLRPC.TL_messages_clearRecentStickers(), new ks6(d0, (byte) 2));
                return;
            case 23:
                ((mi7) obj).run();
                return;
            default:
                ((q05) obj).z0();
                return;
        }
    }

    @Override
    public final void run() {
        Utilities.d.c(new hf4((lf4) this.b, (byte) 3));
    }

    @Override
    public final int run() {
        return ((FiltersSetupActivity) this.b).x;
    }
}
