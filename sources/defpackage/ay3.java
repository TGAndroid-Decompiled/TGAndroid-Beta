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
import org.telegram.tlgen.TLMethod_messages_clearRecentStickers;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.FiltersSetupActivity;
public final class ay3 implements x78, c9b, we, yn9, o7, iyc, hl6, yf8, cf3, WriteToSocketDelegate, m8, fo9, OnTokenCanceledListener, hl0, ks9, ko9, OnSuccessListener {
    public final byte a;
    public final Object b;

    public ay3(rq2 rq2Var, unc uncVar) {
        this.a = (byte) 19;
        this.b = rq2Var;
    }

    @Override
    public final rqd A1(View view, rqd rqdVar) {
        by3 by3Var = (by3) this.b;
        by3Var.e = rqdVar;
        b36 J0 = cn.J0(rqdVar, false);
        b36 J02 = cn.J0(rqdVar, true);
        if (!by3Var.f.equals(J0) || !by3Var.h.equals(J02)) {
            cn.m = J0.b;
            cn.n = J0.d;
            by3Var.f = J0;
            by3Var.h = J02;
            by3Var.requestLayout();
        }
        int childCount = by3Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = by3Var.getChildAt(i);
            if ((childAt instanceof ActionBarLayout) || childAt.getTag() == null) {
                m4d.b(childAt, rqdVar);
            }
        }
        by3Var.invalidate();
        return rqd.b;
    }

    @Override
    public final void a(df3 df3Var) {
        ((FfmpegAudioDecoder) this.b).o((SimpleDecoderOutputBuffer) df3Var);
    }

    @Override
    public final void b(ag8 ag8Var) {
        ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
        ArrayList arrayList = ExternalActionActivity.y;
        yxa.A = false;
        Intent intent = externalActionActivity.h;
        if (intent != null) {
            externalActionActivity.d(intent, externalActionActivity.n, externalActionActivity.w, true, externalActionActivity.r, externalActionActivity.s ? 1 : 0);
            externalActionActivity.h = null;
        }
        externalActionActivity.c.e0();
        if (cn.S1()) {
            externalActionActivity.d.e0();
        }
        j38.e().k(j38.q0, ag8Var);
    }

    @Override
    public final long c(long j) {
        dt4 dt4Var = (dt4) this.b;
        return ayc.k((j * dt4Var.e) / 1000000, 0L, dt4Var.j - 1);
    }

    @Override
    public final boolean d(int i, View view) {
        i35 i35Var = (i35) this.b;
        ArrayList arrayList = i35Var.f0;
        ArrayList arrayList2 = i35Var.n0;
        if (i >= 2 && i35Var.d0 != null && (view instanceof e35)) {
            int i2 = i - 2;
            if (i35Var.g0) {
                if (i2 != 0) {
                    i2 = i - 3;
                } else {
                    return false;
                }
            } else if (i35Var.h0) {
                if (i2 < 0 || i2 >= arrayList.size()) {
                    i2 -= arrayList.size();
                } else {
                    return false;
                }
            }
            if (i2 >= 0 && i2 < i35Var.j0.size()) {
                a27 a27Var = (a27) i35Var.j0.get(i2);
                if (arrayList2.isEmpty() && !i35Var.U) {
                    if (arrayList2.contains(a27Var)) {
                        arrayList2.remove(a27Var);
                    } else if (arrayList2.size() + 1 > i35Var.V) {
                        int i3 = -i35Var.R;
                        i35Var.R = i3;
                        cn.E3(i3, view, null);
                        tz0.APP_ERROR.a();
                        return true;
                    } else {
                        arrayList2.add(a27Var);
                    }
                    cn.Z3(i35Var.d);
                    i35Var.k();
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
        ((h34) this.b).invalidate();
    }

    @Override
    public final void g(y8b y8bVar, float f, float f2) {
        ((x04) this.b).i(y8bVar, f, f2);
    }

    @Override
    public final void h(int i) {
        ArrayList arrayList;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        String str;
        Context context;
        o54 o54Var = (o54) this.b;
        Pattern pattern = o54.O1;
        e eVar = o54Var.l1;
        b54 b54Var = o54Var.n1;
        if (b54Var != null && (arrayList = b54Var.b) != null && !arrayList.isEmpty()) {
            TLRPC.StickerSet stickerSet = ((TLRPC.TL_messages_stickerSet) b54Var.b.get(0)).set;
            if (stickerSet != null && stickerSet.emojis) {
                str = "https://" + pq7.v1(o54Var.a).S2 + "/addemoji/" + tL_messages_stickerSet.set.short_name;
            } else {
                str = "https://" + pq7.v1(o54Var.a).S2 + "/addstickers/" + tL_messages_stickerSet.set.short_name;
            }
            String str2 = str;
            if (i == 1) {
                if (eVar != null) {
                    context = eVar.getParentActivity();
                } else {
                    context = null;
                }
                if (context == null) {
                    context = o54Var.getContext();
                }
                e54 e54Var = new e54(o54Var, context, str2, str2, o54Var.K0);
                if (eVar != null) {
                    eVar.showDialog(e54Var);
                } else {
                    e54Var.show();
                }
            } else if (i == 2) {
                try {
                    cn.g(str2);
                    new d61((FrameLayout) o54Var.b, o54Var.K0).k(false).j();
                } catch (Exception e) {
                    tk4.g(e, true);
                }
            }
        }
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 10:
                ((cx8) obj).C((a77) obj2);
                return;
            case 11:
                ((cx8) obj).l((e20) obj2);
                return;
            case 12:
                ((cx8) obj).n((anc) obj2);
                return;
            case 13:
                ((cx8) obj).y((p93) obj2);
                return;
            case 14:
                ((cx8) obj).C(((ud4) obj2).a.Q);
                return;
            case 15:
                ((cx8) obj).M((qt7) obj2);
                return;
            case 16:
                ((cx8) obj).H((zq9) obj2);
                return;
            default:
                ((rq2) obj2).getClass();
                ((n5a) obj).getClass();
                return;
        }
    }

    @Override
    public final void k(long j, ye8 ye8Var) {
        ake.a(j, ye8Var, ((n05) this.b).K);
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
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
                p84 p84Var = (p84) obj3;
                htc htcVar = (htc) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f2 = (Float) serializable;
                Float f3 = (Float) serializable2;
                k84 k84Var = p84Var.c;
                p94 p94Var = p84Var.J;
                fp0 fp0Var = p94Var.b;
                Object obj4 = htcVar.H;
                if (obj4 instanceof TLRPC.StickerSetCovered) {
                    i84 i84Var = (i84) htcVar.I;
                    long j = p84Var.d;
                    TLRPC.StickerSet stickerSet3 = ((TLRPC.StickerSetCovered) obj4).set;
                    long j2 = stickerSet3.id;
                    if (j == j2) {
                        p84Var.d = 0L;
                        stickerSet3 = null;
                    } else {
                        p84Var.d = j2;
                        p84Var.f = i84Var.d;
                        p84Var.e = stickerSet3;
                    }
                    stickerSet = stickerSet3;
                } else {
                    if (obj4 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj4;
                        long j3 = p84Var.d;
                        TLRPC.StickerSet stickerSet4 = tL_messages_stickerSet.set;
                        long j4 = stickerSet4.id;
                        if (j3 == j4) {
                            p84Var.d = 0L;
                        } else {
                            p84Var.d = j4;
                            p84Var.f = tL_messages_stickerSet.documents;
                            p84Var.e = stickerSet4;
                            stickerSet = stickerSet4;
                        }
                    }
                    stickerSet = null;
                }
                int childCount = k84Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    yx4 yx4Var = (yx4) k84Var.getChildAt(i);
                    if (yx4Var != view) {
                        yx4Var.a(false, true);
                    }
                }
                if (p84Var.d != 0 && p84Var.f.size() < p84Var.e.count) {
                    x57 e0 = x57.e0(p94Var.g1);
                    TLRPC.StickerSet stickerSet5 = p84Var.e;
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID.id = stickerSet5.id;
                    tL_inputStickerSetID.access_hash = stickerSet5.access_hash;
                    TLRPC.TL_messages_stickerSet o0 = e0.o0(tL_inputStickerSetID, false);
                    if (o0 != null) {
                        p84Var.f = o0.documents;
                    }
                }
                TLObject tLObject = (TLObject) htcVar.H;
                xx4 xx4Var = p94Var.P;
                ArrayList arrayList = p84Var.f;
                if (arrayList != null && !arrayList.isEmpty()) {
                    document = (TLRPC.Document) p84Var.f.get(0);
                } else {
                    document = null;
                }
                if (fp0Var.e > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                p94Var.I(xx4Var, tLObject, stickerSet, document, true, z);
                yx4 yx4Var2 = (yx4) view;
                if (p84Var.d != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                yx4Var2.a(z2, true);
                if (p84Var.d != 0) {
                    z5 = true;
                }
                fp0Var.a(z5, true);
                p84Var.f();
                p94Var.c0.a();
                if (p84Var.d != 0) {
                    k84Var.T1(view);
                    return;
                }
                return;
            case 7:
            default:
                ia4 ia4Var = (ia4) obj3;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f4 = (Float) serializable;
                Float f5 = (Float) serializable2;
                if (((htc) obj).d == 1 && ia4Var.b != null) {
                    boolean z6 = !ia4Var.c;
                    ia4Var.c = z6;
                    pr0 pr0Var = ia4Var.h;
                    if (pr0Var != null) {
                        pr0Var.a(Boolean.valueOf(z6), Boolean.valueOf(ia4Var.d), Boolean.valueOf(ia4Var.e));
                    }
                    ((g5c) view2).setChecked(ia4Var.c);
                    ia4Var.f.j3.O(true);
                    return;
                }
                return;
            case 8:
                k94 k94Var = (k94) obj3;
                htc htcVar2 = (htc) obj;
                View view3 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f6 = (Float) serializable;
                Float f7 = (Float) serializable2;
                k84 k84Var2 = k94Var.c;
                p94 p94Var2 = k94Var.U;
                fp0 fp0Var2 = p94Var2.a;
                Object obj5 = htcVar2.H;
                if (obj5 instanceof TLRPC.StickerSetCovered) {
                    i84 i84Var2 = (i84) htcVar2.I;
                    long j5 = k94Var.d;
                    TLRPC.StickerSet stickerSet6 = ((TLRPC.StickerSetCovered) obj5).set;
                    f = 0.0f;
                    long j6 = stickerSet6.id;
                    if (j5 == j6) {
                        k94Var.d = 0L;
                        stickerSet6 = null;
                    } else {
                        k94Var.d = j6;
                        k94Var.f = i84Var2.d;
                        k94Var.e = stickerSet6;
                    }
                    stickerSet2 = stickerSet6;
                } else {
                    f = 0.0f;
                    if (obj5 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj5;
                        long j7 = k94Var.d;
                        stickerSet2 = tL_messages_stickerSet2.set;
                        long j8 = stickerSet2.id;
                        if (j7 == j8) {
                            k94Var.d = 0L;
                        } else {
                            k94Var.d = j8;
                            k94Var.f = tL_messages_stickerSet2.documents;
                            k94Var.e = stickerSet2;
                        }
                    }
                    stickerSet2 = null;
                }
                int childCount2 = k84Var2.getChildCount();
                for (int i2 = 0; i2 < childCount2; i2++) {
                    yx4 yx4Var3 = (yx4) k84Var2.getChildAt(i2);
                    if (yx4Var3 != view3) {
                        yx4Var3.a(false, true);
                    }
                }
                if (k94Var.d != 0 && k94Var.f.size() < k94Var.e.count) {
                    x57 e02 = x57.e0(p94Var2.g1);
                    TLRPC.StickerSet stickerSet7 = k94Var.e;
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID2.id = stickerSet7.id;
                    tL_inputStickerSetID2.access_hash = stickerSet7.access_hash;
                    TLRPC.TL_messages_stickerSet o02 = e02.o0(tL_inputStickerSetID2, false);
                    if (o02 != null) {
                        k94Var.f = o02.documents;
                    }
                }
                TLObject tLObject2 = (TLObject) htcVar2.H;
                xx4 xx4Var2 = p94Var2.R;
                ArrayList arrayList2 = k94Var.f;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    document2 = (TLRPC.Document) k94Var.f.get(0);
                } else {
                    document2 = null;
                }
                if (fp0Var2.e > f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                p94Var2.I(xx4Var2, tLObject2, stickerSet2, document2, false, z3);
                yx4 yx4Var4 = (yx4) view3;
                if (k94Var.d != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                yx4Var4.a(z4, true);
                if (k94Var.d != 0) {
                    z5 = true;
                }
                fp0Var2.a(z5, true);
                k94Var.f();
                p94Var2.K0.a();
                if (k94Var.d != 0) {
                    k84Var2.T1(view3);
                    return;
                }
                return;
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        bn4 bn4Var = (bn4) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && bn4Var.y.isShowing()) {
            bn4Var.y.d(true);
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
        ((m63) this.b).invoke(obj);
    }

    @Override
    public final void run() {
        Utilities.d.b(new dm4((hm4) this.b, (byte) 3));
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ((d14) obj).a.d.p();
                return;
            case 7:
                x57 e0 = x57.e0(((h94) obj).w.g1);
                e0.getConnectionsManager().sendRequest(new TLMethod_messages_clearRecentStickers(), new t27(e0, (byte) 2));
                return;
            default:
                ((us7) obj).run();
                return;
        }
    }

    public ay3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final int run() {
        return ((FiltersSetupActivity) this.b).x;
    }
}
