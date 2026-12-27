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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.WriteToSocketDelegate;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.FiltersSetupActivity;
public final class ux3 implements s78, v8b, ve, sn9, o7, ohe, bl6, tf8, ue3, WriteToSocketDelegate, m8, zn9, OnTokenCanceledListener, el0, es9, eo9, OnSuccessListener {
    public final byte a;
    public final Object b;

    public ux3(jq2 jq2Var, y6e y6eVar) {
        this.a = (byte) 19;
        this.b = jq2Var;
    }

    @Override
    public final w9f D1(View view, w9f w9fVar) {
        vx3 vx3Var = (vx3) this.b;
        vx3Var.e = w9fVar;
        t26 J0 = an.J0(w9fVar, false);
        t26 J02 = an.J0(w9fVar, true);
        if (!vx3Var.f.equals(J0) || !vx3Var.h.equals(J02)) {
            an.m = J0.b;
            an.n = J0.d;
            vx3Var.f = J0;
            vx3Var.h = J02;
            vx3Var.requestLayout();
        }
        int childCount = vx3Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = vx3Var.getChildAt(i);
            if ((childAt instanceof ActionBarLayout) || childAt.getTag() == null) {
                sne.b(childAt, w9fVar);
            }
        }
        vx3Var.invalidate();
        return w9f.b;
    }

    @Override
    public final void a(ve3 ve3Var) {
        ((FfmpegAudioDecoder) this.b).o((SimpleDecoderOutputBuffer) ve3Var);
    }

    @Override
    public final void b(vf8 vf8Var) {
        ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
        ArrayList arrayList = ExternalActionActivity.y;
        pxa.A = false;
        Intent intent = externalActionActivity.h;
        if (intent != null) {
            externalActionActivity.d(intent, externalActionActivity.n, externalActionActivity.w, true, externalActionActivity.r, externalActionActivity.s ? 1 : 0);
            externalActionActivity.h = null;
        }
        externalActionActivity.c.e0();
        if (an.S1()) {
            externalActionActivity.d.e0();
        }
        e38.e().k(e38.q0, vf8Var);
    }

    @Override
    public final long c(long j) {
        vs4 vs4Var = (vs4) this.b;
        return ghe.k((j * vs4Var.e) / 1000000, 0L, vs4Var.j - 1);
    }

    @Override
    public final boolean e(int i, View view) {
        c35 c35Var = (c35) this.b;
        ArrayList arrayList = c35Var.f0;
        ArrayList arrayList2 = c35Var.n0;
        if (i >= 2 && c35Var.d0 != null && (view instanceof y25)) {
            int i2 = i - 2;
            if (c35Var.g0) {
                if (i2 != 0) {
                    i2 = i - 3;
                } else {
                    return false;
                }
            } else if (c35Var.h0) {
                if (i2 < 0 || i2 >= arrayList.size()) {
                    i2 -= arrayList.size();
                } else {
                    return false;
                }
            }
            if (i2 >= 0 && i2 < c35Var.j0.size()) {
                t17 t17Var = (t17) c35Var.j0.get(i2);
                if (arrayList2.isEmpty() && !c35Var.U) {
                    if (arrayList2.contains(t17Var)) {
                        arrayList2.remove(t17Var);
                    } else if (arrayList2.size() + 1 > c35Var.V) {
                        int i3 = -c35Var.R;
                        c35Var.R = i3;
                        an.F3(i3, view, null);
                        oz0.APP_ERROR.a();
                        return true;
                    } else {
                        arrayList2.add(t17Var);
                    }
                    an.a4(c35Var.d);
                    c35Var.k();
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void f() {
        ((c34) this.b).invalidate();
    }

    @Override
    public final void i(r8b r8bVar, float f, float f2) {
        ((s04) this.b).i(r8bVar, f, f2);
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 10:
                ((xw8) obj).C((t67) obj2);
                return;
            case 11:
                ((xw8) obj).l((c20) obj2);
                return;
            case 12:
                ((xw8) obj).n((e6e) obj2);
                return;
            case 13:
                ((xw8) obj).y((g93) obj2);
                return;
            case 14:
                ((xw8) obj).C(((nd4) obj2).a.Q);
                return;
            case 15:
                ((xw8) obj).M((mt7) obj2);
                return;
            case 16:
                ((xw8) obj).H((tq9) obj2);
                return;
            default:
                ((jq2) obj2).getClass();
                ((f5a) obj).getClass();
                return;
        }
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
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
            case 6:
                j84 j84Var = (j84) obj3;
                lce lceVar = (lce) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f2 = (Float) serializable;
                Float f3 = (Float) serializable2;
                e84 e84Var = j84Var.c;
                j94 j94Var = j84Var.J;
                bp0 bp0Var = j94Var.b;
                Object obj4 = lceVar.H;
                if (obj4 instanceof TLRPC.StickerSetCovered) {
                    c84 c84Var = (c84) lceVar.I;
                    long j = j84Var.d;
                    TLRPC.StickerSet stickerSet3 = ((TLRPC.StickerSetCovered) obj4).set;
                    long j2 = stickerSet3.id;
                    if (j == j2) {
                        j84Var.d = 0L;
                        stickerSet3 = null;
                    } else {
                        j84Var.d = j2;
                        j84Var.f = c84Var.d;
                        j84Var.e = stickerSet3;
                    }
                    stickerSet = stickerSet3;
                } else {
                    if (obj4 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj4;
                        long j3 = j84Var.d;
                        TLRPC.StickerSet stickerSet4 = tL_messages_stickerSet.set;
                        long j4 = stickerSet4.id;
                        if (j3 == j4) {
                            j84Var.d = 0L;
                        } else {
                            j84Var.d = j4;
                            j84Var.f = tL_messages_stickerSet.documents;
                            j84Var.e = stickerSet4;
                            stickerSet = stickerSet4;
                        }
                    }
                    stickerSet = null;
                }
                int childCount = e84Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    sx4 sx4Var = (sx4) e84Var.getChildAt(i);
                    if (sx4Var != view) {
                        sx4Var.a(false, true);
                    }
                }
                if (j84Var.d != 0 && j84Var.f.size() < j84Var.e.count) {
                    q57 e0 = q57.e0(j94Var.g1);
                    TLRPC.StickerSet stickerSet5 = j84Var.e;
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID.id = stickerSet5.id;
                    tL_inputStickerSetID.access_hash = stickerSet5.access_hash;
                    TLRPC.TL_messages_stickerSet o0 = e0.o0(tL_inputStickerSetID, false);
                    if (o0 != null) {
                        j84Var.f = o0.documents;
                    }
                }
                TLObject tLObject = (TLObject) lceVar.H;
                rx4 rx4Var = j94Var.P;
                ArrayList arrayList = j84Var.f;
                if (arrayList != null && !arrayList.isEmpty()) {
                    document = (TLRPC.Document) j84Var.f.get(0);
                } else {
                    document = null;
                }
                if (bp0Var.e > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                j94Var.H(rx4Var, tLObject, stickerSet, document, true, z);
                sx4 sx4Var2 = (sx4) view;
                if (j84Var.d != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sx4Var2.a(z2, true);
                if (j84Var.d != 0) {
                    z5 = true;
                }
                bp0Var.a(z5, true);
                j84Var.f();
                j94Var.c0.a();
                if (j84Var.d != 0) {
                    e84Var.U1(view);
                    return;
                }
                return;
            case 7:
            default:
                ca4 ca4Var = (ca4) obj3;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f4 = (Float) serializable;
                Float f5 = (Float) serializable2;
                if (((lce) obj).d == 1 && ca4Var.b != null) {
                    boolean z6 = !ca4Var.c;
                    ca4Var.c = z6;
                    kr0 kr0Var = ca4Var.h;
                    if (kr0Var != null) {
                        kr0Var.a(Boolean.valueOf(z6), Boolean.valueOf(ca4Var.d), Boolean.valueOf(ca4Var.e));
                    }
                    ((lod) view2).setChecked(ca4Var.c);
                    ca4Var.f.j3.O(true);
                    return;
                }
                return;
            case 8:
                e94 e94Var = (e94) obj3;
                lce lceVar2 = (lce) obj;
                View view3 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f6 = (Float) serializable;
                Float f7 = (Float) serializable2;
                e84 e84Var2 = e94Var.c;
                j94 j94Var2 = e94Var.U;
                bp0 bp0Var2 = j94Var2.a;
                Object obj5 = lceVar2.H;
                if (obj5 instanceof TLRPC.StickerSetCovered) {
                    c84 c84Var2 = (c84) lceVar2.I;
                    long j5 = e94Var.d;
                    TLRPC.StickerSet stickerSet6 = ((TLRPC.StickerSetCovered) obj5).set;
                    f = 0.0f;
                    long j6 = stickerSet6.id;
                    if (j5 == j6) {
                        e94Var.d = 0L;
                        stickerSet6 = null;
                    } else {
                        e94Var.d = j6;
                        e94Var.f = c84Var2.d;
                        e94Var.e = stickerSet6;
                    }
                    stickerSet2 = stickerSet6;
                } else {
                    f = 0.0f;
                    if (obj5 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj5;
                        long j7 = e94Var.d;
                        stickerSet2 = tL_messages_stickerSet2.set;
                        long j8 = stickerSet2.id;
                        if (j7 == j8) {
                            e94Var.d = 0L;
                        } else {
                            e94Var.d = j8;
                            e94Var.f = tL_messages_stickerSet2.documents;
                            e94Var.e = stickerSet2;
                        }
                    }
                    stickerSet2 = null;
                }
                int childCount2 = e84Var2.getChildCount();
                for (int i2 = 0; i2 < childCount2; i2++) {
                    sx4 sx4Var3 = (sx4) e84Var2.getChildAt(i2);
                    if (sx4Var3 != view3) {
                        sx4Var3.a(false, true);
                    }
                }
                if (e94Var.d != 0 && e94Var.f.size() < e94Var.e.count) {
                    q57 e02 = q57.e0(j94Var2.g1);
                    TLRPC.StickerSet stickerSet7 = e94Var.e;
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID2.id = stickerSet7.id;
                    tL_inputStickerSetID2.access_hash = stickerSet7.access_hash;
                    TLRPC.TL_messages_stickerSet o02 = e02.o0(tL_inputStickerSetID2, false);
                    if (o02 != null) {
                        e94Var.f = o02.documents;
                    }
                }
                TLObject tLObject2 = (TLObject) lceVar2.H;
                rx4 rx4Var2 = j94Var2.R;
                ArrayList arrayList2 = e94Var.f;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    document2 = (TLRPC.Document) e94Var.f.get(0);
                } else {
                    document2 = null;
                }
                if (bp0Var2.e > f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                j94Var2.H(rx4Var2, tLObject2, stickerSet2, document2, false, z3);
                sx4 sx4Var4 = (sx4) view3;
                if (e94Var.d != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                sx4Var4.a(z4, true);
                if (e94Var.d != 0) {
                    z5 = true;
                }
                bp0Var2.a(z5, true);
                e94Var.f();
                j94Var2.K0.a();
                if (e94Var.d != 0) {
                    e84Var2.U1(view3);
                    return;
                }
                return;
        }
    }

    @Override
    public final void l(int i) {
        ArrayList arrayList;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        String str;
        Context context;
        i54 i54Var = (i54) this.b;
        Pattern pattern = i54.O1;
        e eVar = i54Var.l1;
        v44 v44Var = i54Var.n1;
        if (v44Var != null && (arrayList = v44Var.b) != null && !arrayList.isEmpty()) {
            TLRPC.StickerSet stickerSet = ((TLRPC.TL_messages_stickerSet) v44Var.b.get(0)).set;
            if (stickerSet != null && stickerSet.emojis) {
                str = "https://" + kq7.w1(i54Var.a).S2 + "/addemoji/" + tL_messages_stickerSet.set.short_name;
            } else {
                str = "https://" + kq7.w1(i54Var.a).S2 + "/addstickers/" + tL_messages_stickerSet.set.short_name;
            }
            String str2 = str;
            if (i == 1) {
                if (eVar != null) {
                    context = eVar.getParentActivity();
                } else {
                    context = null;
                }
                if (context == null) {
                    context = i54Var.getContext();
                }
                y44 y44Var = new y44(i54Var, context, str2, str2, i54Var.K0);
                if (eVar != null) {
                    eVar.showDialog(y44Var);
                } else {
                    y44Var.show();
                }
            } else if (i == 2) {
                try {
                    an.g(str2);
                    new x51((FrameLayout) i54Var.b, i54Var.K0).k(false).j();
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            }
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        um4 um4Var = (um4) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && um4Var.y.isShowing()) {
            um4Var.y.d(true);
        }
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ((y04) obj).a.d.p();
                return;
            case 7:
                q57 e0 = q57.e0(((b94) obj).w.g1);
                e0.getConnectionsManager().sendRequest(new TLMethod<>(), new m27(e0, (byte) 2));
                return;
            default:
                ((ps7) obj).run();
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
        ((e63) this.b).invoke(obj);
    }

    @Override
    public final void r(long j, te8 te8Var) {
        m3g.a(j, te8Var, ((h05) this.b).K);
    }

    @Override
    public final void run() {
        Utilities.d.b(new wl4((am4) this.b, (byte) 3));
    }

    public ux3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final int run() {
        return ((FiltersSetupActivity) this.b).x;
    }
}
