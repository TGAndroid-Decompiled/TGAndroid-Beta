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
public final class b04 implements em9, o7, wvc, wd, yj6, ke8, yd3, WriteToSocketDelegate, m8, mm9, OnTokenCanceledListener, hk0, sq9, rm9, OnSuccessListener, i68, y85 {
    public final byte a;
    public final Object b;

    public b04(pp2 pp2Var, qlc qlcVar) {
        this.a = (byte) 16;
        this.b = pp2Var;
    }

    @Override
    public final cod J0(View view, cod codVar) {
        ((e65) this.b).p1.j(codVar);
        return cod.b;
    }

    @Override
    public final void a(zd3 zd3Var) {
        ((FfmpegAudioDecoder) this.b).o((SimpleDecoderOutputBuffer) zd3Var);
    }

    @Override
    public final void b(me8 me8Var) {
        ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
        ArrayList arrayList = ExternalActionActivity.y;
        hwa.B = false;
        Intent intent = externalActionActivity.h;
        if (intent != null) {
            externalActionActivity.d(intent, externalActionActivity.n, externalActionActivity.w, true, externalActionActivity.r, externalActionActivity.s ? 1 : 0);
            externalActionActivity.h = null;
        }
        externalActionActivity.c.d0();
        if (cm.R1()) {
            externalActionActivity.d.d0();
        }
        v18.e().k(v18.q0, me8Var);
    }

    @Override
    public final long c(long j) {
        wr4 wr4Var = (wr4) this.b;
        return ovc.k((j * wr4Var.e) / 1000000, 0L, wr4Var.j - 1);
    }

    @Override
    public final boolean d(int i, View view) {
        e25 e25Var = (e25) this.b;
        ArrayList arrayList = e25Var.f0;
        ArrayList arrayList2 = e25Var.n0;
        if (i >= 2 && e25Var.d0 != null && (view instanceof a25)) {
            int i2 = i - 2;
            if (e25Var.g0) {
                if (i2 != 0) {
                    i2 = i - 3;
                } else {
                    return false;
                }
            } else if (e25Var.h0) {
                if (i2 < 0 || i2 >= arrayList.size()) {
                    i2 -= arrayList.size();
                } else {
                    return false;
                }
            }
            if (i2 >= 0 && i2 < e25Var.j0.size()) {
                p07 p07Var = (p07) e25Var.j0.get(i2);
                if (arrayList2.isEmpty() && !e25Var.U) {
                    if (arrayList2.contains(p07Var)) {
                        arrayList2.remove(p07Var);
                    } else if (arrayList2.size() + 1 > e25Var.V) {
                        int i3 = -e25Var.R;
                        e25Var.R = i3;
                        cm.D3(i3, view, null);
                        uy0.APP_ERROR.a();
                        return true;
                    } else {
                        arrayList2.add(p07Var);
                    }
                    cm.Y3(e25Var.d);
                    e25Var.k();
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
        ((z14) this.b).invalidate();
    }

    @Override
    public final void g(int i) {
        ArrayList arrayList;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        String str;
        Context context;
        h44 h44Var = (h44) this.b;
        Pattern pattern = h44.O1;
        e eVar = h44Var.l1;
        u34 u34Var = h44Var.n1;
        if (u34Var != null && (arrayList = u34Var.b) != null && !arrayList.isEmpty()) {
            TLRPC.StickerSet stickerSet = ((TLRPC.TL_messages_stickerSet) u34Var.b.get(0)).set;
            if (stickerSet != null && stickerSet.emojis) {
                str = "https://" + ep7.s1(h44Var.a).S2 + "/addemoji/" + tL_messages_stickerSet.set.short_name;
            } else {
                str = "https://" + ep7.s1(h44Var.a).S2 + "/addstickers/" + tL_messages_stickerSet.set.short_name;
            }
            String str2 = str;
            if (i == 1) {
                if (eVar != null) {
                    context = eVar.getParentActivity();
                } else {
                    context = null;
                }
                if (context == null) {
                    context = h44Var.getContext();
                }
                x34 x34Var = new x34(h44Var, context, str2, str2, h44Var.K0);
                if (eVar != null) {
                    eVar.showDialog(x34Var);
                } else {
                    x34Var.show();
                }
            } else if (i == 2) {
                try {
                    cm.g(str2);
                    new d51((FrameLayout) h44Var.b, h44Var.K0).k(false).j();
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            }
        }
    }

    @Override
    public final int h() {
        return j6c.u0(j6c.U6, ((y65) this.b).K0);
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                ((pv8) obj).C((o57) obj2);
                return;
            case 8:
                ((pv8) obj).l((e10) obj2);
                return;
            case 9:
                ((pv8) obj).n((wkc) obj2);
                return;
            case 10:
                ((pv8) obj).y((l83) obj2);
                return;
            case 11:
                ((pv8) obj).C(((pc4) obj2).a.Q);
                return;
            case 12:
                ((pv8) obj).M((es7) obj2);
                return;
            case 13:
                ((pv8) obj).H((hp9) obj2);
                return;
            default:
                ((pp2) obj2).getClass();
                ((y3a) obj).getClass();
                return;
        }
    }

    @Override
    public final void j(long j, jd8 jd8Var) {
        khe.a(j, jd8Var, ((iz4) this.b).K);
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
            case 3:
                i74 i74Var = (i74) obj3;
                zqc zqcVar = (zqc) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f2 = (Float) serializable;
                Float f3 = (Float) serializable2;
                d74 d74Var = i74Var.c;
                i84 i84Var = i74Var.J;
                fo0 fo0Var = i84Var.b;
                Object obj4 = zqcVar.H;
                if (obj4 instanceof TLRPC.StickerSetCovered) {
                    b74 b74Var = (b74) zqcVar.I;
                    long j = i74Var.d;
                    TLRPC.StickerSet stickerSet3 = ((TLRPC.StickerSetCovered) obj4).set;
                    long j2 = stickerSet3.id;
                    if (j == j2) {
                        i74Var.d = 0L;
                        stickerSet3 = null;
                    } else {
                        i74Var.d = j2;
                        i74Var.f = b74Var.d;
                        i74Var.e = stickerSet3;
                    }
                    stickerSet = stickerSet3;
                } else {
                    if (obj4 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj4;
                        long j3 = i74Var.d;
                        TLRPC.StickerSet stickerSet4 = tL_messages_stickerSet.set;
                        long j4 = stickerSet4.id;
                        if (j3 == j4) {
                            i74Var.d = 0L;
                        } else {
                            i74Var.d = j4;
                            i74Var.f = tL_messages_stickerSet.documents;
                            i74Var.e = stickerSet4;
                            stickerSet = stickerSet4;
                        }
                    }
                    stickerSet = null;
                }
                int childCount = d74Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    uw4 uw4Var = (uw4) d74Var.getChildAt(i);
                    if (uw4Var != view) {
                        uw4Var.a(false, true);
                    }
                }
                if (i74Var.d != 0 && i74Var.f.size() < i74Var.e.count) {
                    l47 d0 = l47.d0(i84Var.g1);
                    TLRPC.StickerSet stickerSet5 = i74Var.e;
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID.id = stickerSet5.id;
                    tL_inputStickerSetID.access_hash = stickerSet5.access_hash;
                    TLRPC.TL_messages_stickerSet n0 = d0.n0(tL_inputStickerSetID, false);
                    if (n0 != null) {
                        i74Var.f = n0.documents;
                    }
                }
                TLObject tLObject = (TLObject) zqcVar.H;
                tw4 tw4Var = i84Var.P;
                ArrayList arrayList = i74Var.f;
                if (arrayList != null && !arrayList.isEmpty()) {
                    document = (TLRPC.Document) i74Var.f.get(0);
                } else {
                    document = null;
                }
                if (fo0Var.e > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                i84Var.H(tw4Var, tLObject, stickerSet, document, true, z);
                uw4 uw4Var2 = (uw4) view;
                if (i74Var.d != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                uw4Var2.a(z2, true);
                if (i74Var.d != 0) {
                    z5 = true;
                }
                fo0Var.a(z5, true);
                i74Var.f();
                i84Var.c0.a();
                if (i74Var.d != 0) {
                    d74Var.S1(view);
                    return;
                }
                return;
            case 4:
            default:
                b94 b94Var = (b94) obj3;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f4 = (Float) serializable;
                Float f5 = (Float) serializable2;
                if (((zqc) obj).d == 1 && b94Var.b != null) {
                    boolean z6 = !b94Var.c;
                    b94Var.c = z6;
                    pq0 pq0Var = b94Var.h;
                    if (pq0Var != null) {
                        pq0Var.a(Boolean.valueOf(z6), Boolean.valueOf(b94Var.d), Boolean.valueOf(b94Var.e));
                    }
                    ((f3c) view2).setChecked(b94Var.c);
                    b94Var.f.k3.O(true);
                    return;
                }
                return;
            case 5:
                d84 d84Var = (d84) obj3;
                zqc zqcVar2 = (zqc) obj;
                View view3 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f6 = (Float) serializable;
                Float f7 = (Float) serializable2;
                d74 d74Var2 = d84Var.c;
                i84 i84Var2 = d84Var.U;
                fo0 fo0Var2 = i84Var2.a;
                Object obj5 = zqcVar2.H;
                if (obj5 instanceof TLRPC.StickerSetCovered) {
                    b74 b74Var2 = (b74) zqcVar2.I;
                    long j5 = d84Var.d;
                    TLRPC.StickerSet stickerSet6 = ((TLRPC.StickerSetCovered) obj5).set;
                    f = 0.0f;
                    long j6 = stickerSet6.id;
                    if (j5 == j6) {
                        d84Var.d = 0L;
                        stickerSet6 = null;
                    } else {
                        d84Var.d = j6;
                        d84Var.f = b74Var2.d;
                        d84Var.e = stickerSet6;
                    }
                    stickerSet2 = stickerSet6;
                } else {
                    f = 0.0f;
                    if (obj5 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj5;
                        long j7 = d84Var.d;
                        stickerSet2 = tL_messages_stickerSet2.set;
                        long j8 = stickerSet2.id;
                        if (j7 == j8) {
                            d84Var.d = 0L;
                        } else {
                            d84Var.d = j8;
                            d84Var.f = tL_messages_stickerSet2.documents;
                            d84Var.e = stickerSet2;
                        }
                    }
                    stickerSet2 = null;
                }
                int childCount2 = d74Var2.getChildCount();
                for (int i2 = 0; i2 < childCount2; i2++) {
                    uw4 uw4Var3 = (uw4) d74Var2.getChildAt(i2);
                    if (uw4Var3 != view3) {
                        uw4Var3.a(false, true);
                    }
                }
                if (d84Var.d != 0 && d84Var.f.size() < d84Var.e.count) {
                    l47 d02 = l47.d0(i84Var2.g1);
                    TLRPC.StickerSet stickerSet7 = d84Var.e;
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID2.id = stickerSet7.id;
                    tL_inputStickerSetID2.access_hash = stickerSet7.access_hash;
                    TLRPC.TL_messages_stickerSet n02 = d02.n0(tL_inputStickerSetID2, false);
                    if (n02 != null) {
                        d84Var.f = n02.documents;
                    }
                }
                TLObject tLObject2 = (TLObject) zqcVar2.H;
                tw4 tw4Var2 = i84Var2.R;
                ArrayList arrayList2 = d84Var.f;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    document2 = (TLRPC.Document) d84Var.f.get(0);
                } else {
                    document2 = null;
                }
                if (fo0Var2.e > f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                i84Var2.H(tw4Var2, tLObject2, stickerSet2, document2, false, z3);
                uw4 uw4Var4 = (uw4) view3;
                if (d84Var.d != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                uw4Var4.a(z4, true);
                if (d84Var.d != 0) {
                    z5 = true;
                }
                fo0Var2.a(z5, true);
                d84Var.f();
                i84Var2.K0.a();
                if (d84Var.d != 0) {
                    d74Var2.S1(view3);
                    return;
                }
                return;
        }
    }

    @Override
    public final void o(KeyEvent keyEvent) {
        xl4 xl4Var = (xl4) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && xl4Var.y.isShowing()) {
            xl4Var.y.d(true);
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
        ((j53) this.b).invoke(obj);
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                l47 d0 = l47.d0(((a84) obj).w.g1);
                d0.getConnectionsManager().sendRequest(new TLRPC.TL_messages_clearRecentStickers(), new h17(d0, (byte) 2));
                return;
            case 23:
                ((ir7) obj).run();
                return;
            default:
                ((x75) obj).y0();
                return;
        }
    }

    @Override
    public final void run() {
        Utilities.d.b(new zk4((dl4) this.b, (byte) 3));
    }

    public b04(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final int run() {
        return ((FiltersSetupActivity) this.b).x;
    }
}
