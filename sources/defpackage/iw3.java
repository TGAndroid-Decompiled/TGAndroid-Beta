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
public final class iw3 implements md, pb9, m7, oic, zb6, c48, sb3, WriteToSocketDelegate, k8, xb9, OnTokenCanceledListener, kj0, dg9, cc9, OnSuccessListener, lw7, b25 {
    public final byte a;
    public final Object b;

    public iw3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(e48 e48Var) {
        ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
        ArrayList arrayList = ExternalActionActivity.y;
        mka.A = false;
        Intent intent = externalActionActivity.h;
        if (intent != null) {
            externalActionActivity.d(intent, externalActionActivity.n, externalActionActivity.w, true, externalActionActivity.r, externalActionActivity.s ? 1 : 0);
            externalActionActivity.h = null;
        }
        externalActionActivity.c.e0();
        if (ol.P1()) {
            externalActionActivity.d.e0();
        }
        es7.e().k(es7.o0, e48Var);
    }

    @Override
    public final void b(tb3 tb3Var) {
        ((FfmpegAudioDecoder) this.b).o((SimpleDecoderOutputBuffer) tb3Var);
    }

    @Override
    public final boolean c(int i, View view) {
        sw4 sw4Var = (sw4) this.b;
        ArrayList arrayList = sw4Var.c0;
        ArrayList arrayList2 = sw4Var.k0;
        if (i >= 2 && sw4Var.a0 != null && (view instanceof ow4)) {
            int i2 = i - 2;
            if (sw4Var.d0) {
                if (i2 != 0) {
                    i2 = i - 3;
                } else {
                    return false;
                }
            } else if (sw4Var.e0) {
                if (i2 < 0 || i2 >= arrayList.size()) {
                    i2 -= arrayList.size();
                } else {
                    return false;
                }
            }
            if (i2 >= 0 && i2 < sw4Var.g0.size()) {
                ls6 ls6Var = (ls6) sw4Var.g0.get(i2);
                if (arrayList2.isEmpty() && !sw4Var.R) {
                    if (arrayList2.contains(ls6Var)) {
                        arrayList2.remove(ls6Var);
                    } else if (arrayList2.size() + 1 > sw4Var.S) {
                        int i3 = -sw4Var.O;
                        sw4Var.O = i3;
                        ol.B3(i3, view, null);
                        vx0.APP_ERROR.a();
                        return true;
                    } else {
                        arrayList2.add(ls6Var);
                    }
                    ol.W3(sw4Var.d);
                    sw4Var.k();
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
        zm4 zm4Var = (zm4) this.b;
        return hic.j((j * zm4Var.e) / 1000000, 0L, zm4Var.j - 1);
    }

    @Override
    public final void e() {
        ((hy3) this.b).invalidate();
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
                r34 r34Var = (r34) obj3;
                cec cecVar = (cec) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f2 = (Float) serializable;
                Float f3 = (Float) serializable2;
                m34 m34Var = r34Var.c;
                r44 r44Var = r34Var.G;
                cn0 cn0Var = r44Var.b;
                Object obj4 = cecVar.H;
                if (obj4 instanceof TLRPC.StickerSetCovered) {
                    k34 k34Var = (k34) cecVar.I;
                    long j = r34Var.d;
                    TLRPC.StickerSet stickerSet3 = ((TLRPC.StickerSetCovered) obj4).set;
                    long j2 = stickerSet3.id;
                    if (j == j2) {
                        r34Var.d = 0L;
                        stickerSet3 = null;
                    } else {
                        r34Var.d = j2;
                        r34Var.f = k34Var.d;
                        r34Var.e = stickerSet3;
                    }
                    stickerSet = stickerSet3;
                } else {
                    if (obj4 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj4;
                        long j3 = r34Var.d;
                        TLRPC.StickerSet stickerSet4 = tL_messages_stickerSet.set;
                        long j4 = stickerSet4.id;
                        if (j3 == j4) {
                            r34Var.d = 0L;
                        } else {
                            r34Var.d = j4;
                            r34Var.f = tL_messages_stickerSet.documents;
                            r34Var.e = stickerSet4;
                            stickerSet = stickerSet4;
                        }
                    }
                    stickerSet = null;
                }
                int childCount = m34Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    tr4 tr4Var = (tr4) m34Var.getChildAt(i);
                    if (tr4Var != view) {
                        tr4Var.a(false, true);
                    }
                }
                if (r34Var.d != 0 && r34Var.f.size() < r34Var.e.count) {
                    hw6 d0 = hw6.d0(r44Var.d1);
                    TLRPC.StickerSet stickerSet5 = r34Var.e;
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID.id = stickerSet5.id;
                    tL_inputStickerSetID.access_hash = stickerSet5.access_hash;
                    TLRPC.TL_messages_stickerSet n0 = d0.n0(tL_inputStickerSetID, false);
                    if (n0 != null) {
                        r34Var.f = n0.documents;
                    }
                }
                TLObject tLObject = (TLObject) cecVar.H;
                sr4 sr4Var = r44Var.M;
                ArrayList arrayList = r34Var.f;
                if (arrayList != null && !arrayList.isEmpty()) {
                    document = (TLRPC.Document) r34Var.f.get(0);
                } else {
                    document = null;
                }
                if (cn0Var.e > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                r44Var.J(sr4Var, tLObject, stickerSet, document, true, z);
                tr4 tr4Var2 = (tr4) view;
                if (r34Var.d != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                tr4Var2.a(z2, true);
                if (r34Var.d != 0) {
                    z5 = true;
                }
                cn0Var.a(z5, true);
                r34Var.f();
                r44Var.W.a();
                if (r34Var.d != 0) {
                    m34Var.S1(view);
                    return;
                }
                return;
            case 5:
            default:
                k54 k54Var = (k54) obj3;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f4 = (Float) serializable;
                Float f5 = (Float) serializable2;
                if (((cec) obj).d == 1 && k54Var.b != null) {
                    boolean z6 = !k54Var.c;
                    k54Var.c = z6;
                    np0 np0Var = k54Var.h;
                    if (np0Var != null) {
                        np0Var.a(Boolean.valueOf(z6), Boolean.valueOf(k54Var.d), Boolean.valueOf(k54Var.e));
                    }
                    ((uqb) view2).setChecked(k54Var.c);
                    k54Var.f.g3.O(true);
                    return;
                }
                return;
            case 6:
                m44 m44Var = (m44) obj3;
                cec cecVar2 = (cec) obj;
                View view3 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f6 = (Float) serializable;
                Float f7 = (Float) serializable2;
                m34 m34Var2 = m44Var.c;
                r44 r44Var2 = m44Var.R;
                cn0 cn0Var2 = r44Var2.a;
                Object obj5 = cecVar2.H;
                if (obj5 instanceof TLRPC.StickerSetCovered) {
                    k34 k34Var2 = (k34) cecVar2.I;
                    long j5 = m44Var.d;
                    TLRPC.StickerSet stickerSet6 = ((TLRPC.StickerSetCovered) obj5).set;
                    f = 0.0f;
                    long j6 = stickerSet6.id;
                    if (j5 == j6) {
                        m44Var.d = 0L;
                        stickerSet6 = null;
                    } else {
                        m44Var.d = j6;
                        m44Var.f = k34Var2.d;
                        m44Var.e = stickerSet6;
                    }
                    stickerSet2 = stickerSet6;
                } else {
                    f = 0.0f;
                    if (obj5 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj5;
                        long j7 = m44Var.d;
                        stickerSet2 = tL_messages_stickerSet2.set;
                        long j8 = stickerSet2.id;
                        if (j7 == j8) {
                            m44Var.d = 0L;
                        } else {
                            m44Var.d = j8;
                            m44Var.f = tL_messages_stickerSet2.documents;
                            m44Var.e = stickerSet2;
                        }
                    }
                    stickerSet2 = null;
                }
                int childCount2 = m34Var2.getChildCount();
                for (int i2 = 0; i2 < childCount2; i2++) {
                    tr4 tr4Var3 = (tr4) m34Var2.getChildAt(i2);
                    if (tr4Var3 != view3) {
                        tr4Var3.a(false, true);
                    }
                }
                if (m44Var.d != 0 && m44Var.f.size() < m44Var.e.count) {
                    hw6 d02 = hw6.d0(r44Var2.d1);
                    TLRPC.StickerSet stickerSet7 = m44Var.e;
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID2.id = stickerSet7.id;
                    tL_inputStickerSetID2.access_hash = stickerSet7.access_hash;
                    TLRPC.TL_messages_stickerSet n02 = d02.n0(tL_inputStickerSetID2, false);
                    if (n02 != null) {
                        m44Var.f = n02.documents;
                    }
                }
                TLObject tLObject2 = (TLObject) cecVar2.H;
                sr4 sr4Var2 = r44Var2.O;
                ArrayList arrayList2 = m44Var.f;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    document2 = (TLRPC.Document) m44Var.f.get(0);
                } else {
                    document2 = null;
                }
                if (cn0Var2.e > f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                r44Var2.J(sr4Var2, tLObject2, stickerSet2, document2, false, z3);
                tr4 tr4Var4 = (tr4) view3;
                if (m44Var.d != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                tr4Var4.a(z4, true);
                if (m44Var.d != 0) {
                    z5 = true;
                }
                cn0Var2.a(z5, true);
                m44Var.f();
                r44Var2.H0.a();
                if (m44Var.d != 0) {
                    m34Var2.S1(view3);
                    return;
                }
                return;
        }
    }

    @Override
    public final int g() {
        return xtb.v0(xtb.a7, ((k05) this.b).H0);
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                ((hl8) obj).B((kx6) obj2);
                return;
            case 9:
                ((hl8) obj).l((n00) obj2);
                return;
            case 10:
                ((hl8) obj).m((a8c) obj2);
                return;
            case 11:
                ((hl8) obj).x((m63) obj2);
                return;
            case 12:
                ((hl8) obj).B(((o84) obj2).a.Q);
                return;
            case 13:
                ((hl8) obj).L((ak7) obj2);
                return;
            default:
                ((hl8) obj).G((te9) obj2);
                return;
        }
    }

    @Override
    public final void j(KeyEvent keyEvent) {
        bh4 bh4Var = (bh4) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && bh4Var.y.isShowing()) {
            bh4Var.y.d(true);
        }
    }

    @Override
    public final void k(int i) {
        ArrayList arrayList;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        String str;
        Context context;
        o04 o04Var = (o04) this.b;
        Pattern pattern = o04.L1;
        e eVar = o04Var.i1;
        a04 a04Var = o04Var.k1;
        if (a04Var != null && (arrayList = a04Var.b) != null && !arrayList.isEmpty()) {
            TLRPC.StickerSet stickerSet = ((TLRPC.TL_messages_stickerSet) a04Var.b.get(0)).set;
            if (stickerSet != null && stickerSet.emojis) {
                str = "https://" + zg7.s1(o04Var.a).N2 + "/addemoji/" + tL_messages_stickerSet.set.short_name;
            } else {
                str = "https://" + zg7.s1(o04Var.a).N2 + "/addstickers/" + tL_messages_stickerSet.set.short_name;
            }
            String str2 = str;
            if (i == 1) {
                if (eVar != null) {
                    context = eVar.getParentActivity();
                } else {
                    context = null;
                }
                if (context == null) {
                    context = o04Var.getContext();
                }
                d04 d04Var = new d04(o04Var, context, str2, str2, o04Var.H0);
                if (eVar != null) {
                    eVar.showDialog(d04Var);
                } else {
                    d04Var.show();
                }
            } else if (i == 2) {
                try {
                    ol.g(str2);
                    new b41((FrameLayout) o04Var.b, o04Var.H0).k(false).j();
                } catch (Exception e) {
                    ve4.g(e, true);
                }
            }
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((kw3) obj).a.d.p();
                return;
            case 5:
                hw6 d0 = hw6.d0(((j44) obj).w.d1);
                d0.getConnectionsManager().sendRequest(new TLRPC.TL_messages_clearRecentStickers(), new dt6(d0, (byte) 2));
                return;
            case 23:
                ((fj7) obj).run();
                return;
            default:
                ((k15) obj).z0();
                return;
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
        ((j33) this.b).invoke(obj);
    }

    @Override
    public final e9d p0(View view, e9d e9dVar) {
        ((qz4) this.b).m1.j(e9dVar);
        return e9d.b;
    }

    @Override
    public final void q(long j, d38 d38Var) {
        g2e.a(j, d38Var, ((zt4) this.b).K);
    }

    @Override
    public final void run() {
        Utilities.d.c(new cg4((gg4) this.b, (byte) 3));
    }

    @Override
    public final int run() {
        return ((FiltersSetupActivity) this.b).x;
    }
}
