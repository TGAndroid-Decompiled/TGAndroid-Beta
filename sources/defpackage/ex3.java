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
public final class ex3 implements vd, df9, o7, omc, pe6, o78, oc3, WriteToSocketDelegate, m8, lf9, OnTokenCanceledListener, wj0, pj9, qf9, OnSuccessListener, sz7, g45 {
    public final byte a;
    public final Object b;

    public ex3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(pc3 pc3Var) {
        ((FfmpegAudioDecoder) this.b).o((SimpleDecoderOutputBuffer) pc3Var);
    }

    @Override
    public final void b(q78 q78Var) {
        ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
        ArrayList arrayList = ExternalActionActivity.y;
        doa.B = false;
        Intent intent = externalActionActivity.h;
        if (intent != null) {
            externalActionActivity.d(intent, externalActionActivity.n, externalActionActivity.w, true, externalActionActivity.r, externalActionActivity.s ? 1 : 0);
            externalActionActivity.h = null;
        }
        externalActionActivity.c.d0();
        if (bm.R1()) {
            externalActionActivity.d.d0();
        }
        ov7.e().k(ov7.q0, q78Var);
    }

    @Override
    public final boolean c(int i, View view) {
        yx4 yx4Var = (yx4) this.b;
        ArrayList arrayList = yx4Var.c0;
        ArrayList arrayList2 = yx4Var.k0;
        if (i >= 2 && yx4Var.a0 != null && (view instanceof ux4)) {
            int i2 = i - 2;
            if (yx4Var.d0) {
                if (i2 != 0) {
                    i2 = i - 3;
                } else {
                    return false;
                }
            } else if (yx4Var.e0) {
                if (i2 < 0 || i2 >= arrayList.size()) {
                    i2 -= arrayList.size();
                } else {
                    return false;
                }
            }
            if (i2 >= 0 && i2 < yx4Var.g0.size()) {
                qu6 qu6Var = (qu6) yx4Var.g0.get(i2);
                if (arrayList2.isEmpty() && !yx4Var.R) {
                    if (arrayList2.contains(qu6Var)) {
                        arrayList2.remove(qu6Var);
                    } else if (arrayList2.size() + 1 > yx4Var.S) {
                        int i3 = -yx4Var.O;
                        yx4Var.O = i3;
                        bm.D3(i3, view, null);
                        gy0.APP_ERROR.a();
                        return true;
                    } else {
                        arrayList2.add(qu6Var);
                    }
                    bm.Y3(yx4Var.d);
                    yx4Var.k();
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
        bo4 bo4Var = (bo4) this.b;
        return gmc.j((j * bo4Var.e) / 1000000, 0L, bo4Var.j - 1);
    }

    @Override
    public final void e() {
        ((dz3) this.b).invalidate();
    }

    @Override
    public final int h() {
        return vxb.u0(vxb.U6, ((r25) this.b).H0);
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                ((so8) obj).B((pz6) obj2);
                return;
            case 9:
                ((so8) obj).l((y00) obj2);
                return;
            case 10:
                ((so8) obj).m((bcc) obj2);
                return;
            case 11:
                ((so8) obj).x((i73) obj2);
                return;
            case 12:
                ((so8) obj).B(((j94) obj2).a.Q);
                return;
            case 13:
                ((so8) obj).L((hm7) obj2);
                return;
            default:
                ((so8) obj).G((fi9) obj2);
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
                m44 m44Var = (m44) obj3;
                zhc zhcVar = (zhc) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f2 = (Float) serializable;
                Float f3 = (Float) serializable2;
                h44 h44Var = m44Var.c;
                m54 m54Var = m44Var.G;
                on0 on0Var = m54Var.b;
                Object obj4 = zhcVar.H;
                if (obj4 instanceof TLRPC.StickerSetCovered) {
                    f44 f44Var = (f44) zhcVar.I;
                    long j = m44Var.d;
                    TLRPC.StickerSet stickerSet3 = ((TLRPC.StickerSetCovered) obj4).set;
                    long j2 = stickerSet3.id;
                    if (j == j2) {
                        m44Var.d = 0L;
                        stickerSet3 = null;
                    } else {
                        m44Var.d = j2;
                        m44Var.f = f44Var.d;
                        m44Var.e = stickerSet3;
                    }
                    stickerSet = stickerSet3;
                } else {
                    if (obj4 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj4;
                        long j3 = m44Var.d;
                        TLRPC.StickerSet stickerSet4 = tL_messages_stickerSet.set;
                        long j4 = stickerSet4.id;
                        if (j3 == j4) {
                            m44Var.d = 0L;
                        } else {
                            m44Var.d = j4;
                            m44Var.f = tL_messages_stickerSet.documents;
                            m44Var.e = stickerSet4;
                            stickerSet = stickerSet4;
                        }
                    }
                    stickerSet = null;
                }
                int childCount = h44Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    vs4 vs4Var = (vs4) h44Var.getChildAt(i);
                    if (vs4Var != view) {
                        vs4Var.a(false, true);
                    }
                }
                if (m44Var.d != 0 && m44Var.f.size() < m44Var.e.count) {
                    my6 d0 = my6.d0(m54Var.d1);
                    TLRPC.StickerSet stickerSet5 = m44Var.e;
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID.id = stickerSet5.id;
                    tL_inputStickerSetID.access_hash = stickerSet5.access_hash;
                    TLRPC.TL_messages_stickerSet n0 = d0.n0(tL_inputStickerSetID, false);
                    if (n0 != null) {
                        m44Var.f = n0.documents;
                    }
                }
                TLObject tLObject = (TLObject) zhcVar.H;
                us4 us4Var = m54Var.M;
                ArrayList arrayList = m44Var.f;
                if (arrayList != null && !arrayList.isEmpty()) {
                    document = (TLRPC.Document) m44Var.f.get(0);
                } else {
                    document = null;
                }
                if (on0Var.e > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                m54Var.J(us4Var, tLObject, stickerSet, document, true, z);
                vs4 vs4Var2 = (vs4) view;
                if (m44Var.d != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                vs4Var2.a(z2, true);
                if (m44Var.d != 0) {
                    z5 = true;
                }
                on0Var.a(z5, true);
                m44Var.f();
                m54Var.W.a();
                if (m44Var.d != 0) {
                    h44Var.S1(view);
                    return;
                }
                return;
            case 5:
            default:
                f64 f64Var = (f64) obj3;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f4 = (Float) serializable;
                Float f5 = (Float) serializable2;
                if (((zhc) obj).d == 1 && f64Var.b != null) {
                    boolean z6 = !f64Var.c;
                    f64Var.c = z6;
                    zp0 zp0Var = f64Var.h;
                    if (zp0Var != null) {
                        zp0Var.a(Boolean.valueOf(z6), Boolean.valueOf(f64Var.d), Boolean.valueOf(f64Var.e));
                    }
                    ((tub) view2).setChecked(f64Var.c);
                    f64Var.f.h3.O(true);
                    return;
                }
                return;
            case 6:
                h54 h54Var = (h54) obj3;
                zhc zhcVar2 = (zhc) obj;
                View view3 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f6 = (Float) serializable;
                Float f7 = (Float) serializable2;
                h44 h44Var2 = h54Var.c;
                m54 m54Var2 = h54Var.R;
                on0 on0Var2 = m54Var2.a;
                Object obj5 = zhcVar2.H;
                if (obj5 instanceof TLRPC.StickerSetCovered) {
                    f44 f44Var2 = (f44) zhcVar2.I;
                    long j5 = h54Var.d;
                    TLRPC.StickerSet stickerSet6 = ((TLRPC.StickerSetCovered) obj5).set;
                    f = 0.0f;
                    long j6 = stickerSet6.id;
                    if (j5 == j6) {
                        h54Var.d = 0L;
                        stickerSet6 = null;
                    } else {
                        h54Var.d = j6;
                        h54Var.f = f44Var2.d;
                        h54Var.e = stickerSet6;
                    }
                    stickerSet2 = stickerSet6;
                } else {
                    f = 0.0f;
                    if (obj5 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj5;
                        long j7 = h54Var.d;
                        stickerSet2 = tL_messages_stickerSet2.set;
                        long j8 = stickerSet2.id;
                        if (j7 == j8) {
                            h54Var.d = 0L;
                        } else {
                            h54Var.d = j8;
                            h54Var.f = tL_messages_stickerSet2.documents;
                            h54Var.e = stickerSet2;
                        }
                    }
                    stickerSet2 = null;
                }
                int childCount2 = h44Var2.getChildCount();
                for (int i2 = 0; i2 < childCount2; i2++) {
                    vs4 vs4Var3 = (vs4) h44Var2.getChildAt(i2);
                    if (vs4Var3 != view3) {
                        vs4Var3.a(false, true);
                    }
                }
                if (h54Var.d != 0 && h54Var.f.size() < h54Var.e.count) {
                    my6 d02 = my6.d0(m54Var2.d1);
                    TLRPC.StickerSet stickerSet7 = h54Var.e;
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID2.id = stickerSet7.id;
                    tL_inputStickerSetID2.access_hash = stickerSet7.access_hash;
                    TLRPC.TL_messages_stickerSet n02 = d02.n0(tL_inputStickerSetID2, false);
                    if (n02 != null) {
                        h54Var.f = n02.documents;
                    }
                }
                TLObject tLObject2 = (TLObject) zhcVar2.H;
                us4 us4Var2 = m54Var2.O;
                ArrayList arrayList2 = h54Var.f;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    document2 = (TLRPC.Document) h54Var.f.get(0);
                } else {
                    document2 = null;
                }
                if (on0Var2.e > f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                m54Var2.J(us4Var2, tLObject2, stickerSet2, document2, false, z3);
                vs4 vs4Var4 = (vs4) view3;
                if (h54Var.d != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                vs4Var4.a(z4, true);
                if (h54Var.d != 0) {
                    z5 = true;
                }
                on0Var2.a(z5, true);
                h54Var.f();
                m54Var2.H0.a();
                if (h54Var.d != 0) {
                    h44Var2.S1(view3);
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
        j14 j14Var = (j14) this.b;
        Pattern pattern = j14.L1;
        e eVar = j14Var.i1;
        v04 v04Var = j14Var.k1;
        if (v04Var != null && (arrayList = v04Var.b) != null && !arrayList.isEmpty()) {
            TLRPC.StickerSet stickerSet = ((TLRPC.TL_messages_stickerSet) v04Var.b.get(0)).set;
            if (stickerSet != null && stickerSet.emojis) {
                str = "https://" + ij7.s1(j14Var.a).P2 + "/addemoji/" + tL_messages_stickerSet.set.short_name;
            } else {
                str = "https://" + ij7.s1(j14Var.a).P2 + "/addstickers/" + tL_messages_stickerSet.set.short_name;
            }
            String str2 = str;
            if (i == 1) {
                if (eVar != null) {
                    context = eVar.getParentActivity();
                } else {
                    context = null;
                }
                if (context == null) {
                    context = j14Var.getContext();
                }
                y04 y04Var = new y04(j14Var, context, str2, str2, j14Var.H0);
                if (eVar != null) {
                    eVar.showDialog(y04Var);
                } else {
                    y04Var.show();
                }
            } else if (i == 2) {
                try {
                    bm.g(str2);
                    new m41((FrameLayout) j14Var.b, j14Var.H0).k(false).j();
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            }
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        fi4 fi4Var = (fi4) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && fi4Var.y.isShowing()) {
            fi4Var.y.d(true);
        }
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((gx3) obj).a.d.p();
                return;
            case 5:
                my6 d0 = my6.d0(((e54) obj).w.d1);
                d0.getConnectionsManager().sendRequest(new TLRPC.TL_messages_clearRecentStickers(), new iv6(d0, (byte) 2));
                return;
            case 23:
                ((ml7) obj).run();
                return;
            default:
                ((q35) obj).z0();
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
    public final edd r1(View view, edd eddVar) {
        ((y15) this.b).m1.j(eddVar);
        return edd.b;
    }

    @Override
    public final void run() {
        Utilities.d.b(new hh4((lh4) this.b, (byte) 3));
    }

    @Override
    public final void v(long j, p68 p68Var) {
        e6e.a(j, p68Var, ((dv4) this.b).K);
    }

    @Override
    public final int run() {
        return ((FiltersSetupActivity) this.b).x;
    }
}
