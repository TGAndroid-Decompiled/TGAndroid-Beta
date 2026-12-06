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
public final class ow3 implements td, fd9, o7, kkc, pc6, t58, xb3, WriteToSocketDelegate, m8, nd9, OnTokenCanceledListener, qj0, th9, sd9, OnSuccessListener, by7, q25 {
    public final byte a;
    public final Object b;

    public ow3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(yb3 yb3Var) {
        ((FfmpegAudioDecoder) this.b).o((SimpleDecoderOutputBuffer) yb3Var);
    }

    @Override
    public final long c(long j) {
        kn4 kn4Var = (kn4) this.b;
        return dkc.j((j * kn4Var.e) / 1000000, 0L, kn4Var.j - 1);
    }

    @Override
    public final boolean d(int i, View view) {
        hx4 hx4Var = (hx4) this.b;
        ArrayList arrayList = hx4Var.c0;
        ArrayList arrayList2 = hx4Var.k0;
        if (i >= 2 && hx4Var.a0 != null && (view instanceof dx4)) {
            int i2 = i - 2;
            if (hx4Var.d0) {
                if (i2 != 0) {
                    i2 = i - 3;
                } else {
                    return false;
                }
            } else if (hx4Var.e0) {
                if (i2 < 0 || i2 >= arrayList.size()) {
                    i2 -= arrayList.size();
                } else {
                    return false;
                }
            }
            if (i2 >= 0 && i2 < hx4Var.g0.size()) {
                ct6 ct6Var = (ct6) hx4Var.g0.get(i2);
                if (arrayList2.isEmpty() && !hx4Var.R) {
                    if (arrayList2.contains(ct6Var)) {
                        arrayList2.remove(ct6Var);
                    } else if (arrayList2.size() + 1 > hx4Var.S) {
                        int i3 = -hx4Var.O;
                        hx4Var.O = i3;
                        ul.C3(i3, view, null);
                        by0.APP_ERROR.a();
                        return true;
                    } else {
                        arrayList2.add(ct6Var);
                    }
                    ul.X3(hx4Var.d);
                    hx4Var.k();
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e() {
        ((ny3) this.b).invalidate();
    }

    @Override
    public final void g(int i) {
        ArrayList arrayList;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        String str;
        Context context;
        t04 t04Var = (t04) this.b;
        Pattern pattern = t04.L1;
        e eVar = t04Var.i1;
        f04 f04Var = t04Var.k1;
        if (f04Var != null && (arrayList = f04Var.b) != null && !arrayList.isEmpty()) {
            TLRPC.StickerSet stickerSet = ((TLRPC.TL_messages_stickerSet) f04Var.b.get(0)).set;
            if (stickerSet != null && stickerSet.emojis) {
                str = "https://" + qh7.s1(t04Var.a).P2 + "/addemoji/" + tL_messages_stickerSet.set.short_name;
            } else {
                str = "https://" + qh7.s1(t04Var.a).P2 + "/addstickers/" + tL_messages_stickerSet.set.short_name;
            }
            String str2 = str;
            if (i == 1) {
                if (eVar != null) {
                    context = eVar.getParentActivity();
                } else {
                    context = null;
                }
                if (context == null) {
                    context = t04Var.getContext();
                }
                i04 i04Var = new i04(t04Var, context, str2, str2, t04Var.H0);
                if (eVar != null) {
                    eVar.showDialog(i04Var);
                } else {
                    i04Var.show();
                }
            } else if (i == 2) {
                try {
                    ul.g(str2);
                    new h41((FrameLayout) t04Var.b, t04Var.H0).k(false).j();
                } catch (Exception e) {
                    if4.g(e, true);
                }
            }
        }
    }

    @Override
    public final void h(v58 v58Var) {
        ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
        ArrayList arrayList = ExternalActionActivity.y;
        fma.B = false;
        Intent intent = externalActionActivity.h;
        if (intent != null) {
            externalActionActivity.d(intent, externalActionActivity.n, externalActionActivity.w, true, externalActionActivity.r, externalActionActivity.s ? 1 : 0);
            externalActionActivity.h = null;
        }
        externalActionActivity.c.e0();
        if (ul.Q1()) {
            externalActionActivity.d.e0();
        }
        yt7.e().k(yt7.q0, v58Var);
    }

    @Override
    public final int i() {
        return svb.w0(svb.a7, ((z05) this.b).H0);
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                ((vm8) obj).B((by6) obj2);
                return;
            case 9:
                ((vm8) obj).l((t00) obj2);
                return;
            case 10:
                ((vm8) obj).m((u9c) obj2);
                return;
            case 11:
                ((vm8) obj).x((q63) obj2);
                return;
            case 12:
                ((vm8) obj).B(((s84) obj2).a.Q);
                return;
            case 13:
                ((vm8) obj).L((rk7) obj2);
                return;
            default:
                ((vm8) obj).G((ig9) obj2);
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
                w34 w34Var = (w34) obj3;
                yfc yfcVar = (yfc) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f2 = (Float) serializable;
                Float f3 = (Float) serializable2;
                r34 r34Var = w34Var.c;
                w44 w44Var = w34Var.G;
                in0 in0Var = w44Var.b;
                Object obj4 = yfcVar.H;
                if (obj4 instanceof TLRPC.StickerSetCovered) {
                    p34 p34Var = (p34) yfcVar.I;
                    long j = w34Var.d;
                    TLRPC.StickerSet stickerSet3 = ((TLRPC.StickerSetCovered) obj4).set;
                    long j2 = stickerSet3.id;
                    if (j == j2) {
                        w34Var.d = 0L;
                        stickerSet3 = null;
                    } else {
                        w34Var.d = j2;
                        w34Var.f = p34Var.d;
                        w34Var.e = stickerSet3;
                    }
                    stickerSet = stickerSet3;
                } else {
                    if (obj4 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj4;
                        long j3 = w34Var.d;
                        TLRPC.StickerSet stickerSet4 = tL_messages_stickerSet.set;
                        long j4 = stickerSet4.id;
                        if (j3 == j4) {
                            w34Var.d = 0L;
                        } else {
                            w34Var.d = j4;
                            w34Var.f = tL_messages_stickerSet.documents;
                            w34Var.e = stickerSet4;
                            stickerSet = stickerSet4;
                        }
                    }
                    stickerSet = null;
                }
                int childCount = r34Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    es4 es4Var = (es4) r34Var.getChildAt(i);
                    if (es4Var != view) {
                        es4Var.a(false, true);
                    }
                }
                if (w34Var.d != 0 && w34Var.f.size() < w34Var.e.count) {
                    yw6 d0 = yw6.d0(w44Var.d1);
                    TLRPC.StickerSet stickerSet5 = w34Var.e;
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID.id = stickerSet5.id;
                    tL_inputStickerSetID.access_hash = stickerSet5.access_hash;
                    TLRPC.TL_messages_stickerSet n0 = d0.n0(tL_inputStickerSetID, false);
                    if (n0 != null) {
                        w34Var.f = n0.documents;
                    }
                }
                TLObject tLObject = (TLObject) yfcVar.H;
                ds4 ds4Var = w44Var.M;
                ArrayList arrayList = w34Var.f;
                if (arrayList != null && !arrayList.isEmpty()) {
                    document = (TLRPC.Document) w34Var.f.get(0);
                } else {
                    document = null;
                }
                if (in0Var.e > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                w44Var.I(ds4Var, tLObject, stickerSet, document, true, z);
                es4 es4Var2 = (es4) view;
                if (w34Var.d != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                es4Var2.a(z2, true);
                if (w34Var.d != 0) {
                    z5 = true;
                }
                in0Var.a(z5, true);
                w34Var.f();
                w44Var.W.a();
                if (w34Var.d != 0) {
                    r34Var.S1(view);
                    return;
                }
                return;
            case 5:
            default:
                p54 p54Var = (p54) obj3;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f4 = (Float) serializable;
                Float f5 = (Float) serializable2;
                if (((yfc) obj).d == 1 && p54Var.b != null) {
                    boolean z6 = !p54Var.c;
                    p54Var.c = z6;
                    tp0 tp0Var = p54Var.h;
                    if (tp0Var != null) {
                        tp0Var.a(Boolean.valueOf(z6), Boolean.valueOf(p54Var.d), Boolean.valueOf(p54Var.e));
                    }
                    ((osb) view2).setChecked(p54Var.c);
                    p54Var.f.h3.O(true);
                    return;
                }
                return;
            case 6:
                r44 r44Var = (r44) obj3;
                yfc yfcVar2 = (yfc) obj;
                View view3 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f6 = (Float) serializable;
                Float f7 = (Float) serializable2;
                r34 r34Var2 = r44Var.c;
                w44 w44Var2 = r44Var.R;
                in0 in0Var2 = w44Var2.a;
                Object obj5 = yfcVar2.H;
                if (obj5 instanceof TLRPC.StickerSetCovered) {
                    p34 p34Var2 = (p34) yfcVar2.I;
                    long j5 = r44Var.d;
                    TLRPC.StickerSet stickerSet6 = ((TLRPC.StickerSetCovered) obj5).set;
                    f = 0.0f;
                    long j6 = stickerSet6.id;
                    if (j5 == j6) {
                        r44Var.d = 0L;
                        stickerSet6 = null;
                    } else {
                        r44Var.d = j6;
                        r44Var.f = p34Var2.d;
                        r44Var.e = stickerSet6;
                    }
                    stickerSet2 = stickerSet6;
                } else {
                    f = 0.0f;
                    if (obj5 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj5;
                        long j7 = r44Var.d;
                        stickerSet2 = tL_messages_stickerSet2.set;
                        long j8 = stickerSet2.id;
                        if (j7 == j8) {
                            r44Var.d = 0L;
                        } else {
                            r44Var.d = j8;
                            r44Var.f = tL_messages_stickerSet2.documents;
                            r44Var.e = stickerSet2;
                        }
                    }
                    stickerSet2 = null;
                }
                int childCount2 = r34Var2.getChildCount();
                for (int i2 = 0; i2 < childCount2; i2++) {
                    es4 es4Var3 = (es4) r34Var2.getChildAt(i2);
                    if (es4Var3 != view3) {
                        es4Var3.a(false, true);
                    }
                }
                if (r44Var.d != 0 && r44Var.f.size() < r44Var.e.count) {
                    yw6 d02 = yw6.d0(w44Var2.d1);
                    TLRPC.StickerSet stickerSet7 = r44Var.e;
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID2.id = stickerSet7.id;
                    tL_inputStickerSetID2.access_hash = stickerSet7.access_hash;
                    TLRPC.TL_messages_stickerSet n02 = d02.n0(tL_inputStickerSetID2, false);
                    if (n02 != null) {
                        r44Var.f = n02.documents;
                    }
                }
                TLObject tLObject2 = (TLObject) yfcVar2.H;
                ds4 ds4Var2 = w44Var2.O;
                ArrayList arrayList2 = r44Var.f;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    document2 = (TLRPC.Document) r44Var.f.get(0);
                } else {
                    document2 = null;
                }
                if (in0Var2.e > f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                w44Var2.I(ds4Var2, tLObject2, stickerSet2, document2, false, z3);
                es4 es4Var4 = (es4) view3;
                if (r44Var.d != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                es4Var4.a(z4, true);
                if (r44Var.d != 0) {
                    z5 = true;
                }
                in0Var2.a(z5, true);
                r44Var.f();
                w44Var2.H0.a();
                if (r44Var.d != 0) {
                    r34Var2.S1(view3);
                    return;
                }
                return;
        }
    }

    @Override
    public final void l(KeyEvent keyEvent) {
        ph4 ph4Var = (ph4) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && ph4Var.y.isShowing()) {
            ph4Var.y.d(true);
        }
    }

    @Override
    public final void m(long j, r48 r48Var) {
        a4e.a(j, r48Var, ((mu4) this.b).K);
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
        ((o33) this.b).invoke(obj);
    }

    @Override
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((qw3) obj).a.d.p();
                return;
            case 5:
                yw6 d0 = yw6.d0(((o44) obj).w.d1);
                d0.getConnectionsManager().sendRequest(new TLRPC.TL_messages_clearRecentStickers(), new ut6(d0, (byte) 2));
                return;
            case 23:
                ((wj7) obj).run();
                return;
            default:
                ((z15) obj).z0();
                return;
        }
    }

    @Override
    public final void run() {
        Utilities.d.b(new qg4((ug4) this.b, (byte) 3));
    }

    @Override
    public final zad w0(View view, zad zadVar) {
        ((f05) this.b).m1.j(zadVar);
        return zad.b;
    }

    @Override
    public final int run() {
        return ((FiltersSetupActivity) this.b).x;
    }
}
