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
public final class uu3 implements t18, oza, re, gg9, m7, sbf, af6, p98, yb3, WriteToSocketDelegate, k8, ng9, OnTokenCanceledListener, kk0, rk9, sg9, OnSuccessListener {
    public final byte a;
    public final Object b;

    public uu3(vn2 vn2Var, d1f d1fVar) {
        this.a = (byte) 19;
        this.b = vn2Var;
    }

    @Override
    public final void a(zb3 zb3Var) {
        ((FfmpegAudioDecoder) this.b).o((SimpleDecoderOutputBuffer) zb3Var);
    }

    @Override
    public final void b(r98 r98Var) {
        ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
        ArrayList arrayList = ExternalActionActivity.y;
        apa.A = false;
        Intent intent = externalActionActivity.h;
        if (intent != null) {
            externalActionActivity.d(intent, externalActionActivity.n, externalActionActivity.w, true, externalActionActivity.r, externalActionActivity.s ? 1 : 0);
            externalActionActivity.h = null;
        }
        externalActionActivity.c.e0();
        if (nm.S1()) {
            externalActionActivity.d.e0();
        }
        ex7.e().k(ex7.q0, r98Var);
    }

    @Override
    public final void c() {
        ((b04) this.b).invalidate();
    }

    @Override
    public final boolean f(int i, View view) {
        dz4 dz4Var = (dz4) this.b;
        ArrayList arrayList = dz4Var.f0;
        ArrayList arrayList2 = dz4Var.n0;
        if (i >= 2 && dz4Var.d0 != null && (view instanceof zy4)) {
            int i2 = i - 2;
            if (dz4Var.g0) {
                if (i2 != 0) {
                    i2 = i - 3;
                } else {
                    return false;
                }
            } else if (dz4Var.h0) {
                if (i2 < 0 || i2 >= arrayList.size()) {
                    i2 -= arrayList.size();
                } else {
                    return false;
                }
            }
            if (i2 >= 0 && i2 < dz4Var.j0.size()) {
                bw6 bw6Var = (bw6) dz4Var.j0.get(i2);
                if (arrayList2.isEmpty() && !dz4Var.U) {
                    if (arrayList2.contains(bw6Var)) {
                        arrayList2.remove(bw6Var);
                    } else if (arrayList2.size() + 1 > dz4Var.V) {
                        int i3 = -dz4Var.R;
                        dz4Var.R = i3;
                        nm.F3(i3, view, null);
                        oy0.APP_ERROR.a();
                        return true;
                    } else {
                        arrayList2.add(bw6Var);
                    }
                    nm.a4(dz4Var.d);
                    dz4Var.k();
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final long g(long j) {
        zo4 zo4Var = (zo4) this.b;
        return lbf.k((j * zo4Var.e) / 1000000, 0L, zo4Var.j - 1);
    }

    @Override
    public final void h(int i) {
        ArrayList arrayList;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        String str;
        Context context;
        f24 f24Var = (f24) this.b;
        Pattern pattern = f24.O1;
        e eVar = f24Var.l1;
        t14 t14Var = f24Var.n1;
        if (t14Var != null && (arrayList = t14Var.b) != null && !arrayList.isEmpty()) {
            TLRPC.StickerSet stickerSet = ((TLRPC.TL_messages_stickerSet) t14Var.b.get(0)).set;
            if (stickerSet != null && stickerSet.emojis) {
                str = "https://" + mk7.w1(f24Var.a).S2 + "/addemoji/" + tL_messages_stickerSet.set.short_name;
            } else {
                str = "https://" + mk7.w1(f24Var.a).S2 + "/addstickers/" + tL_messages_stickerSet.set.short_name;
            }
            String str2 = str;
            if (i == 1) {
                if (eVar != null) {
                    context = eVar.getParentActivity();
                } else {
                    context = null;
                }
                if (context == null) {
                    context = f24Var.getContext();
                }
                v14 v14Var = new v14(f24Var, context, str2, str2, f24Var.K0);
                if (eVar != null) {
                    eVar.showDialog(v14Var);
                } else {
                    v14Var.show();
                }
            } else if (i == 2) {
                try {
                    nm.g(str2);
                    new v41((FrameLayout) f24Var.b, f24Var.K0).k(false).j();
                } catch (Exception e) {
                    ug4.g(e, true);
                }
            }
        }
    }

    @Override
    public final void i(kza kzaVar, float f, float f2) {
        ((sx3) this.b).i(kzaVar, f, f2);
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 10:
                ((fq8) obj).C((c17) obj2);
                return;
            case 11:
                ((fq8) obj).l((n10) obj2);
                return;
            case 12:
                ((fq8) obj).m((j0f) obj2);
                return;
            case 13:
                ((fq8) obj).y((l63) obj2);
                return;
            case 14:
                ((fq8) obj).C(((z94) obj2).a.Q);
                return;
            case 15:
                ((fq8) obj).M((on7) obj2);
                return;
            case 16:
                ((fq8) obj).H((gj9) obj2);
                return;
            default:
                ((vn2) obj2).getClass();
                ((rx9) obj).getClass();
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
                v44 v44Var = (v44) obj3;
                v6f v6fVar = (v6f) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f2 = (Float) serializable;
                Float f3 = (Float) serializable2;
                q44 q44Var = v44Var.c;
                u54 u54Var = v44Var.J;
                fo0 fo0Var = u54Var.b;
                Object obj4 = v6fVar.H;
                if (obj4 instanceof juc) {
                    o44 o44Var = (o44) v6fVar.I;
                    long j = v44Var.d;
                    TLRPC.StickerSet stickerSet3 = ((juc) obj4).set;
                    long j2 = stickerSet3.id;
                    if (j == j2) {
                        v44Var.d = 0L;
                        stickerSet3 = null;
                    } else {
                        v44Var.d = j2;
                        v44Var.f = o44Var.d;
                        v44Var.e = stickerSet3;
                    }
                    stickerSet = stickerSet3;
                } else {
                    if (obj4 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj4;
                        long j3 = v44Var.d;
                        TLRPC.StickerSet stickerSet4 = tL_messages_stickerSet.set;
                        long j4 = stickerSet4.id;
                        if (j3 == j4) {
                            v44Var.d = 0L;
                        } else {
                            v44Var.d = j4;
                            v44Var.f = tL_messages_stickerSet.documents;
                            v44Var.e = stickerSet4;
                            stickerSet = stickerSet4;
                        }
                    }
                    stickerSet = null;
                }
                int childCount = q44Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    ut4 ut4Var = (ut4) q44Var.getChildAt(i);
                    if (ut4Var != view) {
                        ut4Var.a(false, true);
                    }
                }
                if (v44Var.d != 0 && v44Var.f.size() < v44Var.e.count) {
                    zz6 e0 = zz6.e0(u54Var.g1);
                    TLRPC.StickerSet stickerSet5 = v44Var.e;
                    ?? tLObject = new TLObject();
                    tLObject.id = stickerSet5.id;
                    tLObject.access_hash = stickerSet5.access_hash;
                    TLRPC.TL_messages_stickerSet o0 = e0.o0(tLObject, false);
                    if (o0 != null) {
                        v44Var.f = o0.documents;
                    }
                }
                TLObject tLObject2 = (TLObject) v6fVar.H;
                tt4 tt4Var = u54Var.P;
                ArrayList arrayList = v44Var.f;
                if (arrayList != null && !arrayList.isEmpty()) {
                    document = (TLRPC.Document) v44Var.f.get(0);
                } else {
                    document = null;
                }
                if (fo0Var.e > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                u54Var.I(tt4Var, tLObject2, stickerSet, document, true, z);
                ut4 ut4Var2 = (ut4) view;
                if (v44Var.d != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ut4Var2.a(z2, true);
                if (v44Var.d != 0) {
                    z5 = true;
                }
                fo0Var.a(z5, true);
                v44Var.f();
                u54Var.c0.a();
                if (v44Var.d != 0) {
                    q44Var.U1(view);
                    return;
                }
                return;
            case 7:
            default:
                n64 n64Var = (n64) obj3;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f4 = (Float) serializable;
                Float f5 = (Float) serializable2;
                if (((v6f) obj).d == 1 && n64Var.b != null) {
                    boolean z6 = !n64Var.c;
                    n64Var.c = z6;
                    mq0 mq0Var = n64Var.h;
                    if (mq0Var != null) {
                        mq0Var.a(Boolean.valueOf(z6), Boolean.valueOf(n64Var.d), Boolean.valueOf(n64Var.e));
                    }
                    ((tie) view2).setChecked(n64Var.c);
                    n64Var.f.j3.O(true);
                    return;
                }
                return;
            case 8:
                p54 p54Var = (p54) obj3;
                v6f v6fVar2 = (v6f) obj;
                View view3 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f6 = (Float) serializable;
                Float f7 = (Float) serializable2;
                q44 q44Var2 = p54Var.c;
                u54 u54Var2 = p54Var.U;
                fo0 fo0Var2 = u54Var2.a;
                Object obj5 = v6fVar2.H;
                if (obj5 instanceof juc) {
                    o44 o44Var2 = (o44) v6fVar2.I;
                    long j5 = p54Var.d;
                    TLRPC.StickerSet stickerSet6 = ((juc) obj5).set;
                    f = 0.0f;
                    long j6 = stickerSet6.id;
                    if (j5 == j6) {
                        p54Var.d = 0L;
                        stickerSet6 = null;
                    } else {
                        p54Var.d = j6;
                        p54Var.f = o44Var2.d;
                        p54Var.e = stickerSet6;
                    }
                    stickerSet2 = stickerSet6;
                } else {
                    f = 0.0f;
                    if (obj5 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj5;
                        long j7 = p54Var.d;
                        stickerSet2 = tL_messages_stickerSet2.set;
                        long j8 = stickerSet2.id;
                        if (j7 == j8) {
                            p54Var.d = 0L;
                        } else {
                            p54Var.d = j8;
                            p54Var.f = tL_messages_stickerSet2.documents;
                            p54Var.e = stickerSet2;
                        }
                    }
                    stickerSet2 = null;
                }
                int childCount2 = q44Var2.getChildCount();
                for (int i2 = 0; i2 < childCount2; i2++) {
                    ut4 ut4Var3 = (ut4) q44Var2.getChildAt(i2);
                    if (ut4Var3 != view3) {
                        ut4Var3.a(false, true);
                    }
                }
                if (p54Var.d != 0 && p54Var.f.size() < p54Var.e.count) {
                    zz6 e02 = zz6.e0(u54Var2.g1);
                    TLRPC.StickerSet stickerSet7 = p54Var.e;
                    ?? tLObject3 = new TLObject();
                    tLObject3.id = stickerSet7.id;
                    tLObject3.access_hash = stickerSet7.access_hash;
                    TLRPC.TL_messages_stickerSet o02 = e02.o0(tLObject3, false);
                    if (o02 != null) {
                        p54Var.f = o02.documents;
                    }
                }
                TLObject tLObject4 = (TLObject) v6fVar2.H;
                tt4 tt4Var2 = u54Var2.R;
                ArrayList arrayList2 = p54Var.f;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    document2 = (TLRPC.Document) p54Var.f.get(0);
                } else {
                    document2 = null;
                }
                if (fo0Var2.e > f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                u54Var2.I(tt4Var2, tLObject4, stickerSet2, document2, false, z3);
                ut4 ut4Var4 = (ut4) view3;
                if (p54Var.d != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                ut4Var4.a(z4, true);
                if (p54Var.d != 0) {
                    z5 = true;
                }
                fo0Var2.a(z5, true);
                p54Var.f();
                u54Var2.K0.a();
                if (p54Var.d != 0) {
                    q44Var2.U1(view3);
                    return;
                }
                return;
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        dj4 dj4Var = (dj4) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && dj4Var.y.isShowing()) {
            dj4Var.y.d(true);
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
        ((i33) this.b).invoke(obj);
    }

    @Override
    public final void run() {
        Utilities.d.b(new ei4((ii4) this.b, (byte) 3));
    }

    @Override
    public final void s(long j, r88 r88Var) {
        cyg.a(j, r88Var, ((iw4) this.b).K);
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ((xx3) obj).a.d.p();
                return;
            case 7:
                zz6 e0 = zz6.e0(((m54) obj).w.g1);
                e0.getConnectionsManager().sendRequest(new TLMethod<>(), new vw6(e0, (byte) 2));
                return;
            default:
                ((qm7) obj).run();
                return;
        }
    }

    @Override
    public final b4g w1(View view, b4g b4gVar) {
        vu3 vu3Var = (vu3) this.b;
        vu3Var.e = b4gVar;
        ex5 J0 = nm.J0(b4gVar, false);
        ex5 J02 = nm.J0(b4gVar, true);
        if (!vu3Var.f.equals(J0) || !vu3Var.h.equals(J02)) {
            nm.m = J0.b;
            nm.n = J0.d;
            vu3Var.f = J0;
            vu3Var.h = J02;
            vu3Var.requestLayout();
        }
        int childCount = vu3Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = vu3Var.getChildAt(i);
            if ((childAt instanceof ActionBarLayout) || childAt.getTag() == null) {
                cif.b(childAt, b4gVar);
            }
        }
        vu3Var.invalidate();
        return b4g.b;
    }

    public uu3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final int run() {
        return ((FiltersSetupActivity) this.b).x;
    }
}
