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
public final class tu3 implements c08, txa, re, oe9, m7, b8f, we6, y78, xb3, WriteToSocketDelegate, k8, ve9, OnTokenCanceledListener, kk0, zi9, af9, OnSuccessListener {
    public final byte a;
    public final Object b;

    public tu3(un2 un2Var, aye ayeVar) {
        this.a = (byte) 19;
        this.b = un2Var;
    }

    @Override
    public final void a(yb3 yb3Var) {
        ((FfmpegAudioDecoder) this.b).o((SimpleDecoderOutputBuffer) yb3Var);
    }

    @Override
    public final void b(a88 a88Var) {
        ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
        ArrayList arrayList = ExternalActionActivity.y;
        fna.A = false;
        Intent intent = externalActionActivity.h;
        if (intent != null) {
            externalActionActivity.d(intent, externalActionActivity.n, externalActionActivity.w, true, externalActionActivity.r, externalActionActivity.s ? 1 : 0);
            externalActionActivity.h = null;
        }
        externalActionActivity.c.e0();
        if (nm.S1()) {
            externalActionActivity.d.e0();
        }
        yv7.e().k(yv7.q0, a88Var);
    }

    @Override
    public final void c() {
        ((a04) this.b).invalidate();
    }

    @Override
    public final boolean f(int i, View view) {
        cz4 cz4Var = (cz4) this.b;
        ArrayList arrayList = cz4Var.f0;
        ArrayList arrayList2 = cz4Var.n0;
        if (i >= 2 && cz4Var.d0 != null && (view instanceof yy4)) {
            int i2 = i - 2;
            if (cz4Var.g0) {
                if (i2 != 0) {
                    i2 = i - 3;
                } else {
                    return false;
                }
            } else if (cz4Var.h0) {
                if (i2 < 0 || i2 >= arrayList.size()) {
                    i2 -= arrayList.size();
                } else {
                    return false;
                }
            }
            if (i2 >= 0 && i2 < cz4Var.j0.size()) {
                uu6 uu6Var = (uu6) cz4Var.j0.get(i2);
                if (arrayList2.isEmpty() && !cz4Var.U) {
                    if (arrayList2.contains(uu6Var)) {
                        arrayList2.remove(uu6Var);
                    } else if (arrayList2.size() + 1 > cz4Var.V) {
                        int i3 = -cz4Var.R;
                        cz4Var.R = i3;
                        nm.F3(i3, view, null);
                        oy0.APP_ERROR.a();
                        return true;
                    } else {
                        arrayList2.add(uu6Var);
                    }
                    nm.a4(cz4Var.d);
                    cz4Var.k();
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
        yo4 yo4Var = (yo4) this.b;
        return t7f.k((j * yo4Var.e) / 1000000, 0L, yo4Var.j - 1);
    }

    @Override
    public final void h(int i) {
        ArrayList arrayList;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        String str;
        Context context;
        e24 e24Var = (e24) this.b;
        Pattern pattern = e24.O1;
        e eVar = e24Var.l1;
        s14 s14Var = e24Var.n1;
        if (s14Var != null && (arrayList = s14Var.b) != null && !arrayList.isEmpty()) {
            TLRPC.StickerSet stickerSet = ((TLRPC.TL_messages_stickerSet) s14Var.b.get(0)).set;
            if (stickerSet != null && stickerSet.emojis) {
                str = "https://" + gj7.w1(e24Var.a).S2 + "/addemoji/" + tL_messages_stickerSet.set.short_name;
            } else {
                str = "https://" + gj7.w1(e24Var.a).S2 + "/addstickers/" + tL_messages_stickerSet.set.short_name;
            }
            String str2 = str;
            if (i == 1) {
                if (eVar != null) {
                    context = eVar.getParentActivity();
                } else {
                    context = null;
                }
                if (context == null) {
                    context = e24Var.getContext();
                }
                u14 u14Var = new u14(e24Var, context, str2, str2, e24Var.K0);
                if (eVar != null) {
                    eVar.showDialog(u14Var);
                } else {
                    u14Var.show();
                }
            } else if (i == 2) {
                try {
                    nm.g(str2);
                    new u41((FrameLayout) e24Var.b, e24Var.K0).k(false).j();
                } catch (Exception e) {
                    tg4.g(e, true);
                }
            }
        }
    }

    @Override
    public final void i(pxa pxaVar, float f, float f2) {
        ((rx3) this.b).i(pxaVar, f, f2);
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 10:
                ((no8) obj).C((vz6) obj2);
                return;
            case 11:
                ((no8) obj).l((n10) obj2);
                return;
            case 12:
                ((no8) obj).m((fxe) obj2);
                return;
            case 13:
                ((no8) obj).y((k63) obj2);
                return;
            case 14:
                ((no8) obj).C(((y94) obj2).a.Q);
                return;
            case 15:
                ((no8) obj).M((jm7) obj2);
                return;
            case 16:
                ((no8) obj).H((oh9) obj2);
                return;
            default:
                ((un2) obj2).getClass();
                ((xv9) obj).getClass();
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
                u44 u44Var = (u44) obj3;
                d3f d3fVar = (d3f) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f2 = (Float) serializable;
                Float f3 = (Float) serializable2;
                p44 p44Var = u44Var.c;
                t54 t54Var = u44Var.J;
                fo0 fo0Var = t54Var.b;
                Object obj4 = d3fVar.H;
                if (obj4 instanceof rrc) {
                    n44 n44Var = (n44) d3fVar.I;
                    long j = u44Var.d;
                    TLRPC.StickerSet stickerSet3 = ((rrc) obj4).set;
                    long j2 = stickerSet3.id;
                    if (j == j2) {
                        u44Var.d = 0L;
                        stickerSet3 = null;
                    } else {
                        u44Var.d = j2;
                        u44Var.f = n44Var.d;
                        u44Var.e = stickerSet3;
                    }
                    stickerSet = stickerSet3;
                } else {
                    if (obj4 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj4;
                        long j3 = u44Var.d;
                        TLRPC.StickerSet stickerSet4 = tL_messages_stickerSet.set;
                        long j4 = stickerSet4.id;
                        if (j3 == j4) {
                            u44Var.d = 0L;
                        } else {
                            u44Var.d = j4;
                            u44Var.f = tL_messages_stickerSet.documents;
                            u44Var.e = stickerSet4;
                            stickerSet = stickerSet4;
                        }
                    }
                    stickerSet = null;
                }
                int childCount = p44Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    tt4 tt4Var = (tt4) p44Var.getChildAt(i);
                    if (tt4Var != view) {
                        tt4Var.a(false, true);
                    }
                }
                if (u44Var.d != 0 && u44Var.f.size() < u44Var.e.count) {
                    sy6 e0 = sy6.e0(t54Var.g1);
                    TLRPC.StickerSet stickerSet5 = u44Var.e;
                    ?? tLObject = new TLObject();
                    tLObject.id = stickerSet5.id;
                    tLObject.access_hash = stickerSet5.access_hash;
                    TLRPC.TL_messages_stickerSet o0 = e0.o0(tLObject, false);
                    if (o0 != null) {
                        u44Var.f = o0.documents;
                    }
                }
                TLObject tLObject2 = (TLObject) d3fVar.H;
                st4 st4Var = t54Var.P;
                ArrayList arrayList = u44Var.f;
                if (arrayList != null && !arrayList.isEmpty()) {
                    document = (TLRPC.Document) u44Var.f.get(0);
                } else {
                    document = null;
                }
                if (fo0Var.e > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                t54Var.I(st4Var, tLObject2, stickerSet, document, true, z);
                tt4 tt4Var2 = (tt4) view;
                if (u44Var.d != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                tt4Var2.a(z2, true);
                if (u44Var.d != 0) {
                    z5 = true;
                }
                fo0Var.a(z5, true);
                u44Var.f();
                t54Var.c0.a();
                if (u44Var.d != 0) {
                    p44Var.U1(view);
                    return;
                }
                return;
            case 7:
            default:
                m64 m64Var = (m64) obj3;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f4 = (Float) serializable;
                Float f5 = (Float) serializable2;
                if (((d3f) obj).d == 1 && m64Var.b != null) {
                    boolean z6 = !m64Var.c;
                    m64Var.c = z6;
                    mq0 mq0Var = m64Var.h;
                    if (mq0Var != null) {
                        mq0Var.a(Boolean.valueOf(z6), Boolean.valueOf(m64Var.d), Boolean.valueOf(m64Var.e));
                    }
                    ((xfe) view2).setChecked(m64Var.c);
                    m64Var.f.j3.O(true);
                    return;
                }
                return;
            case 8:
                o54 o54Var = (o54) obj3;
                d3f d3fVar2 = (d3f) obj;
                View view3 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f6 = (Float) serializable;
                Float f7 = (Float) serializable2;
                p44 p44Var2 = o54Var.c;
                t54 t54Var2 = o54Var.U;
                fo0 fo0Var2 = t54Var2.a;
                Object obj5 = d3fVar2.H;
                if (obj5 instanceof rrc) {
                    n44 n44Var2 = (n44) d3fVar2.I;
                    long j5 = o54Var.d;
                    TLRPC.StickerSet stickerSet6 = ((rrc) obj5).set;
                    f = 0.0f;
                    long j6 = stickerSet6.id;
                    if (j5 == j6) {
                        o54Var.d = 0L;
                        stickerSet6 = null;
                    } else {
                        o54Var.d = j6;
                        o54Var.f = n44Var2.d;
                        o54Var.e = stickerSet6;
                    }
                    stickerSet2 = stickerSet6;
                } else {
                    f = 0.0f;
                    if (obj5 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj5;
                        long j7 = o54Var.d;
                        stickerSet2 = tL_messages_stickerSet2.set;
                        long j8 = stickerSet2.id;
                        if (j7 == j8) {
                            o54Var.d = 0L;
                        } else {
                            o54Var.d = j8;
                            o54Var.f = tL_messages_stickerSet2.documents;
                            o54Var.e = stickerSet2;
                        }
                    }
                    stickerSet2 = null;
                }
                int childCount2 = p44Var2.getChildCount();
                for (int i2 = 0; i2 < childCount2; i2++) {
                    tt4 tt4Var3 = (tt4) p44Var2.getChildAt(i2);
                    if (tt4Var3 != view3) {
                        tt4Var3.a(false, true);
                    }
                }
                if (o54Var.d != 0 && o54Var.f.size() < o54Var.e.count) {
                    sy6 e02 = sy6.e0(t54Var2.g1);
                    TLRPC.StickerSet stickerSet7 = o54Var.e;
                    ?? tLObject3 = new TLObject();
                    tLObject3.id = stickerSet7.id;
                    tLObject3.access_hash = stickerSet7.access_hash;
                    TLRPC.TL_messages_stickerSet o02 = e02.o0(tLObject3, false);
                    if (o02 != null) {
                        o54Var.f = o02.documents;
                    }
                }
                TLObject tLObject4 = (TLObject) d3fVar2.H;
                st4 st4Var2 = t54Var2.R;
                ArrayList arrayList2 = o54Var.f;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    document2 = (TLRPC.Document) o54Var.f.get(0);
                } else {
                    document2 = null;
                }
                if (fo0Var2.e > f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                t54Var2.I(st4Var2, tLObject4, stickerSet2, document2, false, z3);
                tt4 tt4Var4 = (tt4) view3;
                if (o54Var.d != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                tt4Var4.a(z4, true);
                if (o54Var.d != 0) {
                    z5 = true;
                }
                fo0Var2.a(z5, true);
                o54Var.f();
                t54Var2.K0.a();
                if (o54Var.d != 0) {
                    p44Var2.U1(view3);
                    return;
                }
                return;
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        cj4 cj4Var = (cj4) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && cj4Var.y.isShowing()) {
            cj4Var.y.d(true);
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
        ((h33) this.b).invoke(obj);
    }

    @Override
    public final g0g q1(View view, g0g g0gVar) {
        uu3 uu3Var = (uu3) this.b;
        uu3Var.e = g0gVar;
        dx5 J0 = nm.J0(g0gVar, false);
        dx5 J02 = nm.J0(g0gVar, true);
        if (!uu3Var.f.equals(J0) || !uu3Var.h.equals(J02)) {
            nm.m = J0.b;
            nm.n = J0.d;
            uu3Var.f = J0;
            uu3Var.h = J02;
            uu3Var.requestLayout();
        }
        int childCount = uu3Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = uu3Var.getChildAt(i);
            if ((childAt instanceof ActionBarLayout) || childAt.getTag() == null) {
                fef.b(childAt, g0gVar);
            }
        }
        uu3Var.invalidate();
        return g0g.b;
    }

    @Override
    public final void run() {
        Utilities.d.b(new di4((hi4) this.b, (byte) 3));
    }

    @Override
    public final void s(long j, z68 z68Var) {
        lug.a(j, z68Var, ((hw4) this.b).K);
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ((wx3) obj).a.d.p();
                return;
            case 7:
                sy6 e0 = sy6.e0(((l54) obj).w.g1);
                e0.getConnectionsManager().sendRequest(new TLMethod<>(), new pv6(e0, (byte) 2));
                return;
            default:
                ((ll7) obj).run();
                return;
        }
    }

    public tu3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final int run() {
        return ((FiltersSetupActivity) this.b).x;
    }
}
