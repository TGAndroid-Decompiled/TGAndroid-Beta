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
public final class jw3 implements nd, pb9, m7, oic, ac6, c48, tb3, WriteToSocketDelegate, k8, xb9, OnTokenCanceledListener, lj0, dg9, cc9, OnSuccessListener, lw7, c25 {
    public final byte a;
    public final Object b;

    public jw3(Object obj, byte b) {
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
        if (pl.Q1()) {
            externalActionActivity.d.e0();
        }
        es7.e().k(es7.o0, e48Var);
    }

    @Override
    public final void b(ub3 ub3Var) {
        ((FfmpegAudioDecoder) this.b).o((SimpleDecoderOutputBuffer) ub3Var);
    }

    @Override
    public final boolean c(int i, View view) {
        tw4 tw4Var = (tw4) this.b;
        ArrayList arrayList = tw4Var.c0;
        ArrayList arrayList2 = tw4Var.k0;
        if (i >= 2 && tw4Var.a0 != null && (view instanceof pw4)) {
            int i2 = i - 2;
            if (tw4Var.d0) {
                if (i2 != 0) {
                    i2 = i - 3;
                } else {
                    return false;
                }
            } else if (tw4Var.e0) {
                if (i2 < 0 || i2 >= arrayList.size()) {
                    i2 -= arrayList.size();
                } else {
                    return false;
                }
            }
            if (i2 >= 0 && i2 < tw4Var.g0.size()) {
                ms6 ms6Var = (ms6) tw4Var.g0.get(i2);
                if (arrayList2.isEmpty() && !tw4Var.R) {
                    if (arrayList2.contains(ms6Var)) {
                        arrayList2.remove(ms6Var);
                    } else if (arrayList2.size() + 1 > tw4Var.S) {
                        int i3 = -tw4Var.O;
                        tw4Var.O = i3;
                        pl.C3(i3, view, null);
                        wx0.APP_ERROR.a();
                        return true;
                    } else {
                        arrayList2.add(ms6Var);
                    }
                    pl.X3(tw4Var.d);
                    tw4Var.k();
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
        ((iy3) this.b).invalidate();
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
                s34 s34Var = (s34) obj3;
                cec cecVar = (cec) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f2 = (Float) serializable;
                Float f3 = (Float) serializable2;
                n34 n34Var = s34Var.c;
                s44 s44Var = s34Var.G;
                dn0 dn0Var = s44Var.b;
                Object obj4 = cecVar.H;
                if (obj4 instanceof TLRPC.StickerSetCovered) {
                    l34 l34Var = (l34) cecVar.I;
                    long j = s34Var.d;
                    TLRPC.StickerSet stickerSet3 = ((TLRPC.StickerSetCovered) obj4).set;
                    long j2 = stickerSet3.id;
                    if (j == j2) {
                        s34Var.d = 0L;
                        stickerSet3 = null;
                    } else {
                        s34Var.d = j2;
                        s34Var.f = l34Var.d;
                        s34Var.e = stickerSet3;
                    }
                    stickerSet = stickerSet3;
                } else {
                    if (obj4 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj4;
                        long j3 = s34Var.d;
                        TLRPC.StickerSet stickerSet4 = tL_messages_stickerSet.set;
                        long j4 = stickerSet4.id;
                        if (j3 == j4) {
                            s34Var.d = 0L;
                        } else {
                            s34Var.d = j4;
                            s34Var.f = tL_messages_stickerSet.documents;
                            s34Var.e = stickerSet4;
                            stickerSet = stickerSet4;
                        }
                    }
                    stickerSet = null;
                }
                int childCount = n34Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    ur4 ur4Var = (ur4) n34Var.getChildAt(i);
                    if (ur4Var != view) {
                        ur4Var.a(false, true);
                    }
                }
                if (s34Var.d != 0 && s34Var.f.size() < s34Var.e.count) {
                    iw6 d0 = iw6.d0(s44Var.d1);
                    TLRPC.StickerSet stickerSet5 = s34Var.e;
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID.id = stickerSet5.id;
                    tL_inputStickerSetID.access_hash = stickerSet5.access_hash;
                    TLRPC.TL_messages_stickerSet n0 = d0.n0(tL_inputStickerSetID, false);
                    if (n0 != null) {
                        s34Var.f = n0.documents;
                    }
                }
                TLObject tLObject = (TLObject) cecVar.H;
                tr4 tr4Var = s44Var.M;
                ArrayList arrayList = s34Var.f;
                if (arrayList != null && !arrayList.isEmpty()) {
                    document = (TLRPC.Document) s34Var.f.get(0);
                } else {
                    document = null;
                }
                if (dn0Var.e > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                s44Var.J(tr4Var, tLObject, stickerSet, document, true, z);
                ur4 ur4Var2 = (ur4) view;
                if (s34Var.d != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ur4Var2.a(z2, true);
                if (s34Var.d != 0) {
                    z5 = true;
                }
                dn0Var.a(z5, true);
                s34Var.f();
                s44Var.W.a();
                if (s34Var.d != 0) {
                    n34Var.S1(view);
                    return;
                }
                return;
            case 5:
            default:
                l54 l54Var = (l54) obj3;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f4 = (Float) serializable;
                Float f5 = (Float) serializable2;
                if (((cec) obj).d == 1 && l54Var.b != null) {
                    boolean z6 = !l54Var.c;
                    l54Var.c = z6;
                    op0 op0Var = l54Var.h;
                    if (op0Var != null) {
                        op0Var.a(Boolean.valueOf(z6), Boolean.valueOf(l54Var.d), Boolean.valueOf(l54Var.e));
                    }
                    ((uqb) view2).setChecked(l54Var.c);
                    l54Var.f.g3.O(true);
                    return;
                }
                return;
            case 6:
                n44 n44Var = (n44) obj3;
                cec cecVar2 = (cec) obj;
                View view3 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f6 = (Float) serializable;
                Float f7 = (Float) serializable2;
                n34 n34Var2 = n44Var.c;
                s44 s44Var2 = n44Var.R;
                dn0 dn0Var2 = s44Var2.a;
                Object obj5 = cecVar2.H;
                if (obj5 instanceof TLRPC.StickerSetCovered) {
                    l34 l34Var2 = (l34) cecVar2.I;
                    long j5 = n44Var.d;
                    TLRPC.StickerSet stickerSet6 = ((TLRPC.StickerSetCovered) obj5).set;
                    f = 0.0f;
                    long j6 = stickerSet6.id;
                    if (j5 == j6) {
                        n44Var.d = 0L;
                        stickerSet6 = null;
                    } else {
                        n44Var.d = j6;
                        n44Var.f = l34Var2.d;
                        n44Var.e = stickerSet6;
                    }
                    stickerSet2 = stickerSet6;
                } else {
                    f = 0.0f;
                    if (obj5 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj5;
                        long j7 = n44Var.d;
                        stickerSet2 = tL_messages_stickerSet2.set;
                        long j8 = stickerSet2.id;
                        if (j7 == j8) {
                            n44Var.d = 0L;
                        } else {
                            n44Var.d = j8;
                            n44Var.f = tL_messages_stickerSet2.documents;
                            n44Var.e = stickerSet2;
                        }
                    }
                    stickerSet2 = null;
                }
                int childCount2 = n34Var2.getChildCount();
                for (int i2 = 0; i2 < childCount2; i2++) {
                    ur4 ur4Var3 = (ur4) n34Var2.getChildAt(i2);
                    if (ur4Var3 != view3) {
                        ur4Var3.a(false, true);
                    }
                }
                if (n44Var.d != 0 && n44Var.f.size() < n44Var.e.count) {
                    iw6 d02 = iw6.d0(s44Var2.d1);
                    TLRPC.StickerSet stickerSet7 = n44Var.e;
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID2.id = stickerSet7.id;
                    tL_inputStickerSetID2.access_hash = stickerSet7.access_hash;
                    TLRPC.TL_messages_stickerSet n02 = d02.n0(tL_inputStickerSetID2, false);
                    if (n02 != null) {
                        n44Var.f = n02.documents;
                    }
                }
                TLObject tLObject2 = (TLObject) cecVar2.H;
                tr4 tr4Var2 = s44Var2.O;
                ArrayList arrayList2 = n44Var.f;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    document2 = (TLRPC.Document) n44Var.f.get(0);
                } else {
                    document2 = null;
                }
                if (dn0Var2.e > f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                s44Var2.J(tr4Var2, tLObject2, stickerSet2, document2, false, z3);
                ur4 ur4Var4 = (ur4) view3;
                if (n44Var.d != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                ur4Var4.a(z4, true);
                if (n44Var.d != 0) {
                    z5 = true;
                }
                dn0Var2.a(z5, true);
                n44Var.f();
                s44Var2.H0.a();
                if (n44Var.d != 0) {
                    n34Var2.S1(view3);
                    return;
                }
                return;
        }
    }

    @Override
    public final int g() {
        return wtb.v0(wtb.a7, ((l05) this.b).H0);
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                ((hl8) obj).B((lx6) obj2);
                return;
            case 9:
                ((hl8) obj).l((o00) obj2);
                return;
            case 10:
                ((hl8) obj).m((a8c) obj2);
                return;
            case 11:
                ((hl8) obj).x((n63) obj2);
                return;
            case 12:
                ((hl8) obj).B(((p84) obj2).a.Q);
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
        p04 p04Var = (p04) this.b;
        Pattern pattern = p04.L1;
        e eVar = p04Var.i1;
        b04 b04Var = p04Var.k1;
        if (b04Var != null && (arrayList = b04Var.b) != null && !arrayList.isEmpty()) {
            TLRPC.StickerSet stickerSet = ((TLRPC.TL_messages_stickerSet) b04Var.b.get(0)).set;
            if (stickerSet != null && stickerSet.emojis) {
                str = "https://" + ah7.s1(p04Var.a).P2 + "/addemoji/" + tL_messages_stickerSet.set.short_name;
            } else {
                str = "https://" + ah7.s1(p04Var.a).P2 + "/addstickers/" + tL_messages_stickerSet.set.short_name;
            }
            String str2 = str;
            if (i == 1) {
                if (eVar != null) {
                    context = eVar.getParentActivity();
                } else {
                    context = null;
                }
                if (context == null) {
                    context = p04Var.getContext();
                }
                e04 e04Var = new e04(p04Var, context, str2, str2, p04Var.H0);
                if (eVar != null) {
                    eVar.showDialog(e04Var);
                } else {
                    e04Var.show();
                }
            } else if (i == 2) {
                try {
                    pl.g(str2);
                    new c41((FrameLayout) p04Var.b, p04Var.H0).k(false).j();
                } catch (Exception e) {
                    ve4.g(e, true);
                }
            }
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((lw3) obj).a.d.p();
                return;
            case 5:
                iw6 d0 = iw6.d0(((k44) obj).w.d1);
                d0.getConnectionsManager().sendRequest(new TLRPC.TL_messages_clearRecentStickers(), new et6(d0, (byte) 2));
                return;
            case 23:
                ((fj7) obj).run();
                return;
            default:
                ((l15) obj).z0();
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
        ((k33) this.b).invoke(obj);
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        ((rz4) this.b).m1.j(d9dVar);
        return d9d.b;
    }

    @Override
    public final void q(long j, d38 d38Var) {
        f2e.a(j, d38Var, ((au4) this.b).K);
    }

    @Override
    public final void run() {
        Utilities.d.b(new dg4((hg4) this.b, (byte) 3));
    }

    @Override
    public final int run() {
        return ((FiltersSetupActivity) this.b).x;
    }
}
