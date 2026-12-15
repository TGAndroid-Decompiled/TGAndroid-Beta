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
public final class gx3 implements vd, gf9, o7, vmc, re6, r78, oc3, WriteToSocketDelegate, m8, of9, OnTokenCanceledListener, wj0, sj9, tf9, OnSuccessListener, vz7, i45 {
    public final byte a;
    public final Object b;

    public gx3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(pc3 pc3Var) {
        ((FfmpegAudioDecoder) this.b).o((SimpleDecoderOutputBuffer) pc3Var);
    }

    @Override
    public final void b(t78 t78Var) {
        ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
        ArrayList arrayList = ExternalActionActivity.y;
        goa.B = false;
        Intent intent = externalActionActivity.h;
        if (intent != null) {
            externalActionActivity.d(intent, externalActionActivity.n, externalActionActivity.w, true, externalActionActivity.r, externalActionActivity.s ? 1 : 0);
            externalActionActivity.h = null;
        }
        externalActionActivity.c.d0();
        if (bm.R1()) {
            externalActionActivity.d.d0();
        }
        rv7.e().k(rv7.q0, t78Var);
    }

    @Override
    public final boolean c(int i, View view) {
        ay4 ay4Var = (ay4) this.b;
        ArrayList arrayList = ay4Var.c0;
        ArrayList arrayList2 = ay4Var.k0;
        if (i >= 2 && ay4Var.a0 != null && (view instanceof wx4)) {
            int i2 = i - 2;
            if (ay4Var.d0) {
                if (i2 != 0) {
                    i2 = i - 3;
                } else {
                    return false;
                }
            } else if (ay4Var.e0) {
                if (i2 < 0 || i2 >= arrayList.size()) {
                    i2 -= arrayList.size();
                } else {
                    return false;
                }
            }
            if (i2 >= 0 && i2 < ay4Var.g0.size()) {
                tu6 tu6Var = (tu6) ay4Var.g0.get(i2);
                if (arrayList2.isEmpty() && !ay4Var.R) {
                    if (arrayList2.contains(tu6Var)) {
                        arrayList2.remove(tu6Var);
                    } else if (arrayList2.size() + 1 > ay4Var.S) {
                        int i3 = -ay4Var.O;
                        ay4Var.O = i3;
                        bm.D3(i3, view, null);
                        gy0.APP_ERROR.a();
                        return true;
                    } else {
                        arrayList2.add(tu6Var);
                    }
                    bm.Y3(ay4Var.d);
                    ay4Var.k();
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
        do4 do4Var = (do4) this.b;
        return nmc.j((j * do4Var.e) / 1000000, 0L, do4Var.j - 1);
    }

    @Override
    public final void e() {
        ((fz3) this.b).invalidate();
    }

    @Override
    public final int h() {
        return cyb.u0(cyb.U6, ((t25) this.b).H0);
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                ((vo8) obj).B((sz6) obj2);
                return;
            case 9:
                ((vo8) obj).l((y00) obj2);
                return;
            case 10:
                ((vo8) obj).m((icc) obj2);
                return;
            case 11:
                ((vo8) obj).x((i73) obj2);
                return;
            case 12:
                ((vo8) obj).B(((l94) obj2).a.Q);
                return;
            case 13:
                ((vo8) obj).L((km7) obj2);
                return;
            default:
                ((vo8) obj).G((ii9) obj2);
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
                o44 o44Var = (o44) obj3;
                gic gicVar = (gic) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f2 = (Float) serializable;
                Float f3 = (Float) serializable2;
                j44 j44Var = o44Var.c;
                o54 o54Var = o44Var.G;
                on0 on0Var = o54Var.b;
                Object obj4 = gicVar.H;
                if (obj4 instanceof TLRPC.StickerSetCovered) {
                    h44 h44Var = (h44) gicVar.I;
                    long j = o44Var.d;
                    TLRPC.StickerSet stickerSet3 = ((TLRPC.StickerSetCovered) obj4).set;
                    long j2 = stickerSet3.id;
                    if (j == j2) {
                        o44Var.d = 0L;
                        stickerSet3 = null;
                    } else {
                        o44Var.d = j2;
                        o44Var.f = h44Var.d;
                        o44Var.e = stickerSet3;
                    }
                    stickerSet = stickerSet3;
                } else {
                    if (obj4 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj4;
                        long j3 = o44Var.d;
                        TLRPC.StickerSet stickerSet4 = tL_messages_stickerSet.set;
                        long j4 = stickerSet4.id;
                        if (j3 == j4) {
                            o44Var.d = 0L;
                        } else {
                            o44Var.d = j4;
                            o44Var.f = tL_messages_stickerSet.documents;
                            o44Var.e = stickerSet4;
                            stickerSet = stickerSet4;
                        }
                    }
                    stickerSet = null;
                }
                int childCount = j44Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    xs4 xs4Var = (xs4) j44Var.getChildAt(i);
                    if (xs4Var != view) {
                        xs4Var.a(false, true);
                    }
                }
                if (o44Var.d != 0 && o44Var.f.size() < o44Var.e.count) {
                    py6 d0 = py6.d0(o54Var.d1);
                    TLRPC.StickerSet stickerSet5 = o44Var.e;
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID.id = stickerSet5.id;
                    tL_inputStickerSetID.access_hash = stickerSet5.access_hash;
                    TLRPC.TL_messages_stickerSet n0 = d0.n0(tL_inputStickerSetID, false);
                    if (n0 != null) {
                        o44Var.f = n0.documents;
                    }
                }
                TLObject tLObject = (TLObject) gicVar.H;
                ws4 ws4Var = o54Var.M;
                ArrayList arrayList = o44Var.f;
                if (arrayList != null && !arrayList.isEmpty()) {
                    document = (TLRPC.Document) o44Var.f.get(0);
                } else {
                    document = null;
                }
                if (on0Var.e > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                o54Var.J(ws4Var, tLObject, stickerSet, document, true, z);
                xs4 xs4Var2 = (xs4) view;
                if (o44Var.d != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                xs4Var2.a(z2, true);
                if (o44Var.d != 0) {
                    z5 = true;
                }
                on0Var.a(z5, true);
                o44Var.f();
                o54Var.W.a();
                if (o44Var.d != 0) {
                    j44Var.S1(view);
                    return;
                }
                return;
            case 5:
            default:
                h64 h64Var = (h64) obj3;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f4 = (Float) serializable;
                Float f5 = (Float) serializable2;
                if (((gic) obj).d == 1 && h64Var.b != null) {
                    boolean z6 = !h64Var.c;
                    h64Var.c = z6;
                    zp0 zp0Var = h64Var.h;
                    if (zp0Var != null) {
                        zp0Var.a(Boolean.valueOf(z6), Boolean.valueOf(h64Var.d), Boolean.valueOf(h64Var.e));
                    }
                    ((avb) view2).setChecked(h64Var.c);
                    h64Var.f.h3.O(true);
                    return;
                }
                return;
            case 6:
                j54 j54Var = (j54) obj3;
                gic gicVar2 = (gic) obj;
                View view3 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f6 = (Float) serializable;
                Float f7 = (Float) serializable2;
                j44 j44Var2 = j54Var.c;
                o54 o54Var2 = j54Var.R;
                on0 on0Var2 = o54Var2.a;
                Object obj5 = gicVar2.H;
                if (obj5 instanceof TLRPC.StickerSetCovered) {
                    h44 h44Var2 = (h44) gicVar2.I;
                    long j5 = j54Var.d;
                    TLRPC.StickerSet stickerSet6 = ((TLRPC.StickerSetCovered) obj5).set;
                    f = 0.0f;
                    long j6 = stickerSet6.id;
                    if (j5 == j6) {
                        j54Var.d = 0L;
                        stickerSet6 = null;
                    } else {
                        j54Var.d = j6;
                        j54Var.f = h44Var2.d;
                        j54Var.e = stickerSet6;
                    }
                    stickerSet2 = stickerSet6;
                } else {
                    f = 0.0f;
                    if (obj5 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj5;
                        long j7 = j54Var.d;
                        stickerSet2 = tL_messages_stickerSet2.set;
                        long j8 = stickerSet2.id;
                        if (j7 == j8) {
                            j54Var.d = 0L;
                        } else {
                            j54Var.d = j8;
                            j54Var.f = tL_messages_stickerSet2.documents;
                            j54Var.e = stickerSet2;
                        }
                    }
                    stickerSet2 = null;
                }
                int childCount2 = j44Var2.getChildCount();
                for (int i2 = 0; i2 < childCount2; i2++) {
                    xs4 xs4Var3 = (xs4) j44Var2.getChildAt(i2);
                    if (xs4Var3 != view3) {
                        xs4Var3.a(false, true);
                    }
                }
                if (j54Var.d != 0 && j54Var.f.size() < j54Var.e.count) {
                    py6 d02 = py6.d0(o54Var2.d1);
                    TLRPC.StickerSet stickerSet7 = j54Var.e;
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID2.id = stickerSet7.id;
                    tL_inputStickerSetID2.access_hash = stickerSet7.access_hash;
                    TLRPC.TL_messages_stickerSet n02 = d02.n0(tL_inputStickerSetID2, false);
                    if (n02 != null) {
                        j54Var.f = n02.documents;
                    }
                }
                TLObject tLObject2 = (TLObject) gicVar2.H;
                ws4 ws4Var2 = o54Var2.O;
                ArrayList arrayList2 = j54Var.f;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    document2 = (TLRPC.Document) j54Var.f.get(0);
                } else {
                    document2 = null;
                }
                if (on0Var2.e > f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                o54Var2.J(ws4Var2, tLObject2, stickerSet2, document2, false, z3);
                xs4 xs4Var4 = (xs4) view3;
                if (j54Var.d != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                xs4Var4.a(z4, true);
                if (j54Var.d != 0) {
                    z5 = true;
                }
                on0Var2.a(z5, true);
                j54Var.f();
                o54Var2.H0.a();
                if (j54Var.d != 0) {
                    j44Var2.S1(view3);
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
        l14 l14Var = (l14) this.b;
        Pattern pattern = l14.L1;
        e eVar = l14Var.i1;
        x04 x04Var = l14Var.k1;
        if (x04Var != null && (arrayList = x04Var.b) != null && !arrayList.isEmpty()) {
            TLRPC.StickerSet stickerSet = ((TLRPC.TL_messages_stickerSet) x04Var.b.get(0)).set;
            if (stickerSet != null && stickerSet.emojis) {
                str = "https://" + lj7.s1(l14Var.a).P2 + "/addemoji/" + tL_messages_stickerSet.set.short_name;
            } else {
                str = "https://" + lj7.s1(l14Var.a).P2 + "/addstickers/" + tL_messages_stickerSet.set.short_name;
            }
            String str2 = str;
            if (i == 1) {
                if (eVar != null) {
                    context = eVar.getParentActivity();
                } else {
                    context = null;
                }
                if (context == null) {
                    context = l14Var.getContext();
                }
                a14 a14Var = new a14(l14Var, context, str2, str2, l14Var.H0);
                if (eVar != null) {
                    eVar.showDialog(a14Var);
                } else {
                    a14Var.show();
                }
            } else if (i == 2) {
                try {
                    bm.g(str2);
                    new m41((FrameLayout) l14Var.b, l14Var.H0).k(false).j();
                } catch (Exception e) {
                    bg4.g(e, true);
                }
            }
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        hi4 hi4Var = (hi4) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && hi4Var.y.isShowing()) {
            hi4Var.y.d(true);
        }
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ix3) obj).a.d.p();
                return;
            case 5:
                py6 d0 = py6.d0(((g54) obj).w.d1);
                d0.getConnectionsManager().sendRequest(new TLRPC.TL_messages_clearRecentStickers(), new lv6(d0, (byte) 2));
                return;
            case 23:
                ((pl7) obj).run();
                return;
            default:
                ((s35) obj).z0();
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
    public final ndd r1(View view, ndd nddVar) {
        ((a25) this.b).m1.j(nddVar);
        return ndd.b;
    }

    @Override
    public final void run() {
        Utilities.d.b(new jh4((nh4) this.b, (byte) 3));
    }

    @Override
    public final void u(long j, s68 s68Var) {
        o6e.a(j, s68Var, ((fv4) this.b).K);
    }

    @Override
    public final int run() {
        return ((FiltersSetupActivity) this.b).x;
    }
}
