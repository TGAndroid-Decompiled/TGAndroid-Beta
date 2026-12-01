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
public final class ov3 implements ed, xa9, m7, thc, fb6, m38, za3, WriteToSocketDelegate, k8, fb9, OnTokenCanceledListener, xi0, nf9, kb9, OnSuccessListener, vv7, g15 {
    public final byte a;
    public final Object b;

    public ov3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(ab3 ab3Var) {
        ((FfmpegAudioDecoder) this.b).o((SimpleDecoderOutputBuffer) ab3Var);
    }

    @Override
    public final boolean c(int i, View view) {
        yv4 yv4Var = (yv4) this.b;
        ArrayList arrayList = yv4Var.c0;
        ArrayList arrayList2 = yv4Var.k0;
        if (i >= 2 && yv4Var.a0 != null && (view instanceof uv4)) {
            int i2 = i - 2;
            if (yv4Var.d0) {
                if (i2 != 0) {
                    i2 = i - 3;
                } else {
                    return false;
                }
            } else if (yv4Var.e0) {
                if (i2 < 0 || i2 >= arrayList.size()) {
                    i2 -= arrayList.size();
                } else {
                    return false;
                }
            }
            if (i2 >= 0 && i2 < yv4Var.g0.size()) {
                rr6 rr6Var = (rr6) yv4Var.g0.get(i2);
                if (arrayList2.isEmpty() && !yv4Var.R) {
                    if (arrayList2.contains(rr6Var)) {
                        arrayList2.remove(rr6Var);
                    } else if (arrayList2.size() + 1 > yv4Var.S) {
                        int i3 = -yv4Var.O;
                        yv4Var.O = i3;
                        gl.B3(i3, view, null);
                        jx0.APP_ERROR.a();
                        return true;
                    } else {
                        arrayList2.add(rr6Var);
                    }
                    gl.W3(yv4Var.d);
                    yv4Var.k();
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
        em4 em4Var = (em4) this.b;
        return mhc.j((j * em4Var.e) / 1000000, 0L, em4Var.j - 1);
    }

    @Override
    public final void e() {
        ((nx3) this.b).invalidate();
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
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
                w24 w24Var = (w24) obj3;
                hdc hdcVar = (hdc) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f2 = (Float) serializable;
                Float f3 = (Float) serializable2;
                r24 r24Var = w24Var.c;
                w34 w34Var = w24Var.G;
                qm0 qm0Var = w34Var.b;
                Object obj4 = hdcVar.H;
                if (obj4 instanceof TLRPC.StickerSetCovered) {
                    p24 p24Var = (p24) hdcVar.I;
                    long j = w24Var.d;
                    TLRPC.StickerSet stickerSet3 = ((TLRPC.StickerSetCovered) obj4).set;
                    long j2 = stickerSet3.id;
                    if (j == j2) {
                        w24Var.d = 0L;
                        stickerSet3 = null;
                    } else {
                        w24Var.d = j2;
                        w24Var.f = p24Var.d;
                        w24Var.e = stickerSet3;
                    }
                    stickerSet = stickerSet3;
                } else {
                    if (obj4 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj4;
                        long j3 = w24Var.d;
                        TLRPC.StickerSet stickerSet4 = tL_messages_stickerSet.set;
                        long j4 = stickerSet4.id;
                        if (j3 == j4) {
                            w24Var.d = 0L;
                        } else {
                            w24Var.d = j4;
                            w24Var.f = tL_messages_stickerSet.documents;
                            w24Var.e = stickerSet4;
                            stickerSet = stickerSet4;
                        }
                    }
                    stickerSet = null;
                }
                int childCount = r24Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    zq4 zq4Var = (zq4) r24Var.getChildAt(i);
                    if (zq4Var != view) {
                        zq4Var.a(false, true);
                    }
                }
                if (w24Var.d != 0 && w24Var.f.size() < w24Var.e.count) {
                    nv6 d0 = nv6.d0(w34Var.d1);
                    TLRPC.StickerSet stickerSet5 = w24Var.e;
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID.id = stickerSet5.id;
                    tL_inputStickerSetID.access_hash = stickerSet5.access_hash;
                    TLRPC.TL_messages_stickerSet n0 = d0.n0(tL_inputStickerSetID, false);
                    if (n0 != null) {
                        w24Var.f = n0.documents;
                    }
                }
                TLObject tLObject = (TLObject) hdcVar.H;
                yq4 yq4Var = w34Var.M;
                ArrayList arrayList = w24Var.f;
                if (arrayList != null && !arrayList.isEmpty()) {
                    document = (TLRPC.Document) w24Var.f.get(0);
                } else {
                    document = null;
                }
                if (qm0Var.e > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                w34Var.J(yq4Var, tLObject, stickerSet, document, true, z);
                zq4 zq4Var2 = (zq4) view;
                if (w24Var.d != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zq4Var2.a(z2, true);
                if (w24Var.d != 0) {
                    z5 = true;
                }
                qm0Var.a(z5, true);
                w24Var.f();
                w34Var.W.a();
                if (w24Var.d != 0) {
                    r24Var.R1(view);
                    return;
                }
                return;
            case 5:
            default:
                p44 p44Var = (p44) obj3;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f4 = (Float) serializable;
                Float f5 = (Float) serializable2;
                if (((hdc) obj).d == 1 && p44Var.b != null) {
                    boolean z6 = !p44Var.c;
                    p44Var.c = z6;
                    bp0 bp0Var = p44Var.h;
                    if (bp0Var != null) {
                        bp0Var.a(Boolean.valueOf(z6), Boolean.valueOf(p44Var.d), Boolean.valueOf(p44Var.e));
                    }
                    ((bqb) view2).setChecked(p44Var.c);
                    p44Var.f.g3.O(true);
                    return;
                }
                return;
            case 6:
                r34 r34Var = (r34) obj3;
                hdc hdcVar2 = (hdc) obj;
                View view3 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f6 = (Float) serializable;
                Float f7 = (Float) serializable2;
                r24 r24Var2 = r34Var.c;
                w34 w34Var2 = r34Var.R;
                qm0 qm0Var2 = w34Var2.a;
                Object obj5 = hdcVar2.H;
                if (obj5 instanceof TLRPC.StickerSetCovered) {
                    p24 p24Var2 = (p24) hdcVar2.I;
                    long j5 = r34Var.d;
                    TLRPC.StickerSet stickerSet6 = ((TLRPC.StickerSetCovered) obj5).set;
                    f = 0.0f;
                    long j6 = stickerSet6.id;
                    if (j5 == j6) {
                        r34Var.d = 0L;
                        stickerSet6 = null;
                    } else {
                        r34Var.d = j6;
                        r34Var.f = p24Var2.d;
                        r34Var.e = stickerSet6;
                    }
                    stickerSet2 = stickerSet6;
                } else {
                    f = 0.0f;
                    if (obj5 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj5;
                        long j7 = r34Var.d;
                        stickerSet2 = tL_messages_stickerSet2.set;
                        long j8 = stickerSet2.id;
                        if (j7 == j8) {
                            r34Var.d = 0L;
                        } else {
                            r34Var.d = j8;
                            r34Var.f = tL_messages_stickerSet2.documents;
                            r34Var.e = stickerSet2;
                        }
                    }
                    stickerSet2 = null;
                }
                int childCount2 = r24Var2.getChildCount();
                for (int i2 = 0; i2 < childCount2; i2++) {
                    zq4 zq4Var3 = (zq4) r24Var2.getChildAt(i2);
                    if (zq4Var3 != view3) {
                        zq4Var3.a(false, true);
                    }
                }
                if (r34Var.d != 0 && r34Var.f.size() < r34Var.e.count) {
                    nv6 d02 = nv6.d0(w34Var2.d1);
                    TLRPC.StickerSet stickerSet7 = r34Var.e;
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID2.id = stickerSet7.id;
                    tL_inputStickerSetID2.access_hash = stickerSet7.access_hash;
                    TLRPC.TL_messages_stickerSet n02 = d02.n0(tL_inputStickerSetID2, false);
                    if (n02 != null) {
                        r34Var.f = n02.documents;
                    }
                }
                TLObject tLObject2 = (TLObject) hdcVar2.H;
                yq4 yq4Var2 = w34Var2.O;
                ArrayList arrayList2 = r34Var.f;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    document2 = (TLRPC.Document) r34Var.f.get(0);
                } else {
                    document2 = null;
                }
                if (qm0Var2.e > f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                w34Var2.J(yq4Var2, tLObject2, stickerSet2, document2, false, z3);
                zq4 zq4Var4 = (zq4) view3;
                if (r34Var.d != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zq4Var4.a(z4, true);
                if (r34Var.d != 0) {
                    z5 = true;
                }
                qm0Var2.a(z5, true);
                r34Var.f();
                w34Var2.H0.a();
                if (r34Var.d != 0) {
                    r24Var2.R1(view3);
                    return;
                }
                return;
        }
    }

    @Override
    public final int g() {
        return etb.v0(etb.a7, ((pz4) this.b).H0);
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                ((rk8) obj).B((qw6) obj2);
                return;
            case 9:
                ((rk8) obj).l((a00) obj2);
                return;
            case 10:
                ((rk8) obj).m((h7c) obj2);
                return;
            case 11:
                ((rk8) obj).x((t53) obj2);
                return;
            case 12:
                ((rk8) obj).B(((t74) obj2).a.Q);
                return;
            case 13:
                ((rk8) obj).L((gj7) obj2);
                return;
            default:
                ((rk8) obj).G((de9) obj2);
                return;
        }
    }

    @Override
    public final void j(o38 o38Var) {
        ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
        ArrayList arrayList = ExternalActionActivity.y;
        wja.B = false;
        Intent intent = externalActionActivity.h;
        if (intent != null) {
            externalActionActivity.d(intent, externalActionActivity.n, externalActionActivity.w, true, externalActionActivity.r, externalActionActivity.s ? 1 : 0);
            externalActionActivity.h = null;
        }
        externalActionActivity.c.e0();
        if (gl.P1()) {
            externalActionActivity.d.e0();
        }
        or7.e().k(or7.o0, o38Var);
    }

    @Override
    public final void k(int i) {
        ArrayList arrayList;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        String str;
        Context context;
        tz3 tz3Var = (tz3) this.b;
        Pattern pattern = tz3.L1;
        e eVar = tz3Var.i1;
        fz3 fz3Var = tz3Var.k1;
        if (fz3Var != null && (arrayList = fz3Var.b) != null && !arrayList.isEmpty()) {
            TLRPC.StickerSet stickerSet = ((TLRPC.TL_messages_stickerSet) fz3Var.b.get(0)).set;
            if (stickerSet != null && stickerSet.emojis) {
                str = "https://" + fg7.s1(tz3Var.a).N2 + "/addemoji/" + tL_messages_stickerSet.set.short_name;
            } else {
                str = "https://" + fg7.s1(tz3Var.a).N2 + "/addstickers/" + tL_messages_stickerSet.set.short_name;
            }
            String str2 = str;
            if (i == 1) {
                if (eVar != null) {
                    context = eVar.getParentActivity();
                } else {
                    context = null;
                }
                if (context == null) {
                    context = tz3Var.getContext();
                }
                iz3 iz3Var = new iz3(tz3Var, context, str2, str2, tz3Var.H0);
                if (eVar != null) {
                    eVar.showDialog(iz3Var);
                } else {
                    iz3Var.show();
                }
            } else if (i == 2) {
                try {
                    gl.g(str2);
                    new p31((FrameLayout) tz3Var.b, tz3Var.H0).k(false).j();
                } catch (Exception e) {
                    zd4.g(e, true);
                }
            }
        }
    }

    @Override
    public final void m(KeyEvent keyEvent) {
        fg4 fg4Var = (fg4) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && fg4Var.y.isShowing()) {
            fg4Var.y.d(true);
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
    public final f8d q0(View view, f8d f8dVar) {
        ((vy4) this.b).m1.j(f8dVar);
        return f8d.b;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((qv3) obj).a.d.p();
                return;
            case 5:
                nv6 d0 = nv6.d0(((o34) obj).w.d1);
                d0.getConnectionsManager().sendRequest(new TLRPC.TL_messages_clearRecentStickers(), new js6(d0, (byte) 2));
                return;
            case 23:
                ((li7) obj).run();
                return;
            default:
                ((p05) obj).z0();
                return;
        }
    }

    @Override
    public final void run() {
        Utilities.d.c(new gf4((kf4) this.b, (byte) 3));
    }

    @Override
    public final void t(long j, n28 n28Var) {
        g1e.a(j, n28Var, ((ft4) this.b).K);
    }

    @Override
    public final int run() {
        return ((FiltersSetupActivity) this.b).x;
    }
}
