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
public final class hx3 implements vd, hf9, o7, xmc, se6, s78, oc3, WriteToSocketDelegate, m8, pf9, OnTokenCanceledListener, wj0, tj9, uf9, OnSuccessListener, wz7, j45 {
    public final byte a;
    public final Object b;

    public hx3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(pc3 pc3Var) {
        ((FfmpegAudioDecoder) this.b).o((SimpleDecoderOutputBuffer) pc3Var);
    }

    @Override
    public final void b(u78 u78Var) {
        ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
        ArrayList arrayList = ExternalActionActivity.y;
        hoa.B = false;
        Intent intent = externalActionActivity.h;
        if (intent != null) {
            externalActionActivity.d(intent, externalActionActivity.n, externalActionActivity.w, true, externalActionActivity.r, externalActionActivity.s ? 1 : 0);
            externalActionActivity.h = null;
        }
        externalActionActivity.c.d0();
        if (bm.R1()) {
            externalActionActivity.d.d0();
        }
        sv7.e().k(sv7.q0, u78Var);
    }

    @Override
    public final boolean c(int i, View view) {
        by4 by4Var = (by4) this.b;
        ArrayList arrayList = by4Var.c0;
        ArrayList arrayList2 = by4Var.k0;
        if (i >= 2 && by4Var.a0 != null && (view instanceof xx4)) {
            int i2 = i - 2;
            if (by4Var.d0) {
                if (i2 != 0) {
                    i2 = i - 3;
                } else {
                    return false;
                }
            } else if (by4Var.e0) {
                if (i2 < 0 || i2 >= arrayList.size()) {
                    i2 -= arrayList.size();
                } else {
                    return false;
                }
            }
            if (i2 >= 0 && i2 < by4Var.g0.size()) {
                uu6 uu6Var = (uu6) by4Var.g0.get(i2);
                if (arrayList2.isEmpty() && !by4Var.R) {
                    if (arrayList2.contains(uu6Var)) {
                        arrayList2.remove(uu6Var);
                    } else if (arrayList2.size() + 1 > by4Var.S) {
                        int i3 = -by4Var.O;
                        by4Var.O = i3;
                        bm.D3(i3, view, null);
                        gy0.APP_ERROR.a();
                        return true;
                    } else {
                        arrayList2.add(uu6Var);
                    }
                    bm.Y3(by4Var.d);
                    by4Var.k();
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
        eo4 eo4Var = (eo4) this.b;
        return pmc.j((j * eo4Var.e) / 1000000, 0L, eo4Var.j - 1);
    }

    @Override
    public final void e() {
        ((gz3) this.b).invalidate();
    }

    @Override
    public final int h() {
        return eyb.u0(eyb.U6, ((u25) this.b).H0);
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                ((wo8) obj).B((tz6) obj2);
                return;
            case 9:
                ((wo8) obj).l((y00) obj2);
                return;
            case 10:
                ((wo8) obj).m((kcc) obj2);
                return;
            case 11:
                ((wo8) obj).x((i73) obj2);
                return;
            case 12:
                ((wo8) obj).B(((m94) obj2).a.Q);
                return;
            case 13:
                ((wo8) obj).L((lm7) obj2);
                return;
            default:
                ((wo8) obj).G((ji9) obj2);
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
            case 4:
                p44 p44Var = (p44) obj3;
                iic iicVar = (iic) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f2 = (Float) serializable;
                Float f3 = (Float) serializable2;
                k44 k44Var = p44Var.c;
                p54 p54Var = p44Var.G;
                on0 on0Var = p54Var.b;
                Object obj4 = iicVar.H;
                if (obj4 instanceof TLRPC.StickerSetCovered) {
                    i44 i44Var = (i44) iicVar.I;
                    long j = p44Var.d;
                    TLRPC.StickerSet stickerSet3 = ((TLRPC.StickerSetCovered) obj4).set;
                    long j2 = stickerSet3.id;
                    if (j == j2) {
                        p44Var.d = 0L;
                        stickerSet3 = null;
                    } else {
                        p44Var.d = j2;
                        p44Var.f = i44Var.d;
                        p44Var.e = stickerSet3;
                    }
                    stickerSet = stickerSet3;
                } else {
                    if (obj4 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj4;
                        long j3 = p44Var.d;
                        TLRPC.StickerSet stickerSet4 = tL_messages_stickerSet.set;
                        long j4 = stickerSet4.id;
                        if (j3 == j4) {
                            p44Var.d = 0L;
                        } else {
                            p44Var.d = j4;
                            p44Var.f = tL_messages_stickerSet.documents;
                            p44Var.e = stickerSet4;
                            stickerSet = stickerSet4;
                        }
                    }
                    stickerSet = null;
                }
                int childCount = k44Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    ys4 ys4Var = (ys4) k44Var.getChildAt(i);
                    if (ys4Var != view) {
                        ys4Var.a(false, true);
                    }
                }
                if (p44Var.d != 0 && p44Var.f.size() < p44Var.e.count) {
                    qy6 d0 = qy6.d0(p54Var.d1);
                    TLRPC.StickerSet stickerSet5 = p44Var.e;
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID.id = stickerSet5.id;
                    tL_inputStickerSetID.access_hash = stickerSet5.access_hash;
                    TLRPC.TL_messages_stickerSet n0 = d0.n0(tL_inputStickerSetID, false);
                    if (n0 != null) {
                        p44Var.f = n0.documents;
                    }
                }
                TLObject tLObject = (TLObject) iicVar.H;
                xs4 xs4Var = p54Var.M;
                ArrayList arrayList = p44Var.f;
                if (arrayList != null && !arrayList.isEmpty()) {
                    document = (TLRPC.Document) p44Var.f.get(0);
                } else {
                    document = null;
                }
                if (on0Var.e > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                p54Var.J(xs4Var, tLObject, stickerSet, document, true, z);
                ys4 ys4Var2 = (ys4) view;
                if (p44Var.d != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ys4Var2.a(z2, true);
                if (p44Var.d != 0) {
                    z5 = true;
                }
                on0Var.a(z5, true);
                p44Var.f();
                p54Var.W.a();
                if (p44Var.d != 0) {
                    k44Var.S1(view);
                    return;
                }
                return;
            case 5:
            default:
                i64 i64Var = (i64) obj3;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f4 = (Float) serializable;
                Float f5 = (Float) serializable2;
                if (((iic) obj).d == 1 && i64Var.b != null) {
                    boolean z6 = !i64Var.c;
                    i64Var.c = z6;
                    zp0 zp0Var = i64Var.h;
                    if (zp0Var != null) {
                        zp0Var.a(Boolean.valueOf(z6), Boolean.valueOf(i64Var.d), Boolean.valueOf(i64Var.e));
                    }
                    ((cvb) view2).setChecked(i64Var.c);
                    i64Var.f.h3.O(true);
                    return;
                }
                return;
            case 6:
                k54 k54Var = (k54) obj3;
                iic iicVar2 = (iic) obj;
                View view3 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f6 = (Float) serializable;
                Float f7 = (Float) serializable2;
                k44 k44Var2 = k54Var.c;
                p54 p54Var2 = k54Var.R;
                on0 on0Var2 = p54Var2.a;
                Object obj5 = iicVar2.H;
                if (obj5 instanceof TLRPC.StickerSetCovered) {
                    i44 i44Var2 = (i44) iicVar2.I;
                    long j5 = k54Var.d;
                    TLRPC.StickerSet stickerSet6 = ((TLRPC.StickerSetCovered) obj5).set;
                    f = 0.0f;
                    long j6 = stickerSet6.id;
                    if (j5 == j6) {
                        k54Var.d = 0L;
                        stickerSet6 = null;
                    } else {
                        k54Var.d = j6;
                        k54Var.f = i44Var2.d;
                        k54Var.e = stickerSet6;
                    }
                    stickerSet2 = stickerSet6;
                } else {
                    f = 0.0f;
                    if (obj5 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj5;
                        long j7 = k54Var.d;
                        stickerSet2 = tL_messages_stickerSet2.set;
                        long j8 = stickerSet2.id;
                        if (j7 == j8) {
                            k54Var.d = 0L;
                        } else {
                            k54Var.d = j8;
                            k54Var.f = tL_messages_stickerSet2.documents;
                            k54Var.e = stickerSet2;
                        }
                    }
                    stickerSet2 = null;
                }
                int childCount2 = k44Var2.getChildCount();
                for (int i2 = 0; i2 < childCount2; i2++) {
                    ys4 ys4Var3 = (ys4) k44Var2.getChildAt(i2);
                    if (ys4Var3 != view3) {
                        ys4Var3.a(false, true);
                    }
                }
                if (k54Var.d != 0 && k54Var.f.size() < k54Var.e.count) {
                    qy6 d02 = qy6.d0(p54Var2.d1);
                    TLRPC.StickerSet stickerSet7 = k54Var.e;
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID2.id = stickerSet7.id;
                    tL_inputStickerSetID2.access_hash = stickerSet7.access_hash;
                    TLRPC.TL_messages_stickerSet n02 = d02.n0(tL_inputStickerSetID2, false);
                    if (n02 != null) {
                        k54Var.f = n02.documents;
                    }
                }
                TLObject tLObject2 = (TLObject) iicVar2.H;
                xs4 xs4Var2 = p54Var2.O;
                ArrayList arrayList2 = k54Var.f;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    document2 = (TLRPC.Document) k54Var.f.get(0);
                } else {
                    document2 = null;
                }
                if (on0Var2.e > f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                p54Var2.J(xs4Var2, tLObject2, stickerSet2, document2, false, z3);
                ys4 ys4Var4 = (ys4) view3;
                if (k54Var.d != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                ys4Var4.a(z4, true);
                if (k54Var.d != 0) {
                    z5 = true;
                }
                on0Var2.a(z5, true);
                k54Var.f();
                p54Var2.H0.a();
                if (k54Var.d != 0) {
                    k44Var2.S1(view3);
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
        m14 m14Var = (m14) this.b;
        Pattern pattern = m14.L1;
        e eVar = m14Var.i1;
        y04 y04Var = m14Var.k1;
        if (y04Var != null && (arrayList = y04Var.b) != null && !arrayList.isEmpty()) {
            TLRPC.StickerSet stickerSet = ((TLRPC.TL_messages_stickerSet) y04Var.b.get(0)).set;
            if (stickerSet != null && stickerSet.emojis) {
                str = "https://" + mj7.s1(m14Var.a).P2 + "/addemoji/" + tL_messages_stickerSet.set.short_name;
            } else {
                str = "https://" + mj7.s1(m14Var.a).P2 + "/addstickers/" + tL_messages_stickerSet.set.short_name;
            }
            String str2 = str;
            if (i == 1) {
                if (eVar != null) {
                    context = eVar.getParentActivity();
                } else {
                    context = null;
                }
                if (context == null) {
                    context = m14Var.getContext();
                }
                b14 b14Var = new b14(m14Var, context, str2, str2, m14Var.H0);
                if (eVar != null) {
                    eVar.showDialog(b14Var);
                } else {
                    b14Var.show();
                }
            } else if (i == 2) {
                try {
                    bm.g(str2);
                    new m41((FrameLayout) m14Var.b, m14Var.H0).k(false).j();
                } catch (Exception e) {
                    cg4.g(e, true);
                }
            }
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        ii4 ii4Var = (ii4) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && ii4Var.y.isShowing()) {
            ii4Var.y.d(true);
        }
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((jx3) obj).a.d.p();
                return;
            case 5:
                qy6 d0 = qy6.d0(((h54) obj).w.d1);
                d0.getConnectionsManager().sendRequest(new TLRPC.TL_messages_clearRecentStickers(), new mv6(d0, (byte) 2));
                return;
            case 23:
                ((ql7) obj).run();
                return;
            default:
                ((t35) obj).z0();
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
        ((f43) this.b).invoke(obj);
    }

    @Override
    public final pdd r1(View view, pdd pddVar) {
        ((b25) this.b).m1.j(pddVar);
        return pdd.b;
    }

    @Override
    public final void run() {
        Utilities.d.b(new kh4((oh4) this.b, (byte) 3));
    }

    @Override
    public final void u(long j, t68 t68Var) {
        q6e.a(j, t68Var, ((gv4) this.b).K);
    }

    @Override
    public final int run() {
        return ((FiltersSetupActivity) this.b).x;
    }
}
