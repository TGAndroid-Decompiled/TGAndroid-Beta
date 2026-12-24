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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.FiltersSetupActivity;
public final class dx3 implements h1b, vd, eh9, o7, aqc, gf6, l98, jc3, WriteToSocketDelegate, m8, mh9, OnTokenCanceledListener, vj0, ql9, rh9, OnSuccessListener, l18, u45 {
    public final byte a;
    public final Object b;

    public dx3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final bhd N1(View view, bhd bhdVar) {
        ((k25) this.b).m1.j(bhdVar);
        return bhd.b;
    }

    @Override
    public final void a(n98 n98Var) {
        ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
        ArrayList arrayList = ExternalActionActivity.y;
        hqa.A = false;
        Intent intent = externalActionActivity.h;
        if (intent != null) {
            externalActionActivity.d(intent, externalActionActivity.n, externalActionActivity.w, true, externalActionActivity.r, externalActionActivity.s ? 1 : 0);
            externalActionActivity.h = null;
        }
        externalActionActivity.c.d0();
        if (bm.S1()) {
            externalActionActivity.d.d0();
        }
        xw7.e().k(xw7.q0, n98Var);
    }

    @Override
    public final void b(kc3 kc3Var) {
        ((FfmpegAudioDecoder) this.b).o((SimpleDecoderOutputBuffer) kc3Var);
    }

    @Override
    public final long c(long j) {
        bo4 bo4Var = (bo4) this.b;
        return spc.j((j * bo4Var.e) / 1000000, 0L, bo4Var.j - 1);
    }

    @Override
    public final void d() {
        ((fz3) this.b).invalidate();
    }

    @Override
    public final boolean e(int i, View view) {
        hy4 hy4Var = (hy4) this.b;
        ArrayList arrayList = hy4Var.c0;
        ArrayList arrayList2 = hy4Var.k0;
        if (i >= 2 && hy4Var.a0 != null && (view instanceof dy4)) {
            int i2 = i - 2;
            if (hy4Var.d0) {
                if (i2 != 0) {
                    i2 = i - 3;
                } else {
                    return false;
                }
            } else if (hy4Var.e0) {
                if (i2 < 0 || i2 >= arrayList.size()) {
                    i2 -= arrayList.size();
                } else {
                    return false;
                }
            }
            if (i2 >= 0 && i2 < hy4Var.g0.size()) {
                xv6 xv6Var = (xv6) hy4Var.g0.get(i2);
                if (arrayList2.isEmpty() && !hy4Var.R) {
                    if (arrayList2.contains(xv6Var)) {
                        arrayList2.remove(xv6Var);
                    } else if (arrayList2.size() + 1 > hy4Var.S) {
                        int i3 = -hy4Var.O;
                        hy4Var.O = i3;
                        bm.E3(i3, view, null);
                        cy0.APP_ERROR.a();
                        return true;
                    } else {
                        arrayList2.add(xv6Var);
                    }
                    bm.Z3(hy4Var.d);
                    hy4Var.k();
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void f(d1b d1bVar, float f, float f2) {
        ((ex3) this.b).i(d1bVar, f, f2);
    }

    @Override
    public final int i() {
        return p0c.u0(p0c.U6, ((e35) this.b).H0);
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 9:
                ((oq8) obj).B((x07) obj2);
                return;
            case 10:
                ((oq8) obj).l((z00) obj2);
                return;
            case 11:
                ((oq8) obj).m((bfc) obj2);
                return;
            case 12:
                ((oq8) obj).x((d73) obj2);
                return;
            case 13:
                ((oq8) obj).B(((j94) obj2).a.Q);
                return;
            case 14:
                ((oq8) obj).L((pn7) obj2);
                return;
            default:
                ((oq8) obj).G((gk9) obj2);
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
            case 5:
                n44 n44Var = (n44) obj3;
                ykc ykcVar = (ykc) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f2 = (Float) serializable;
                Float f3 = (Float) serializable2;
                i44 i44Var = n44Var.c;
                n54 n54Var = n44Var.G;
                mn0 mn0Var = n54Var.b;
                Object obj4 = ykcVar.H;
                if (obj4 instanceof TLRPC.StickerSetCovered) {
                    g44 g44Var = (g44) ykcVar.I;
                    long j = n44Var.d;
                    TLRPC.StickerSet stickerSet3 = ((TLRPC.StickerSetCovered) obj4).set;
                    long j2 = stickerSet3.id;
                    if (j == j2) {
                        n44Var.d = 0L;
                        stickerSet3 = null;
                    } else {
                        n44Var.d = j2;
                        n44Var.f = g44Var.d;
                        n44Var.e = stickerSet3;
                    }
                    stickerSet = stickerSet3;
                } else {
                    if (obj4 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj4;
                        long j3 = n44Var.d;
                        TLRPC.StickerSet stickerSet4 = tL_messages_stickerSet.set;
                        long j4 = stickerSet4.id;
                        if (j3 == j4) {
                            n44Var.d = 0L;
                        } else {
                            n44Var.d = j4;
                            n44Var.f = tL_messages_stickerSet.documents;
                            n44Var.e = stickerSet4;
                            stickerSet = stickerSet4;
                        }
                    }
                    stickerSet = null;
                }
                int childCount = i44Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    ys4 ys4Var = (ys4) i44Var.getChildAt(i);
                    if (ys4Var != view) {
                        ys4Var.a(false, true);
                    }
                }
                if (n44Var.d != 0 && n44Var.f.size() < n44Var.e.count) {
                    uz6 e0 = uz6.e0(n54Var.d1);
                    TLRPC.StickerSet stickerSet5 = n44Var.e;
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID.id = stickerSet5.id;
                    tL_inputStickerSetID.access_hash = stickerSet5.access_hash;
                    TLRPC.TL_messages_stickerSet o0 = e0.o0(tL_inputStickerSetID, false);
                    if (o0 != null) {
                        n44Var.f = o0.documents;
                    }
                }
                TLObject tLObject = (TLObject) ykcVar.H;
                xs4 xs4Var = n54Var.M;
                ArrayList arrayList = n44Var.f;
                if (arrayList != null && !arrayList.isEmpty()) {
                    document = (TLRPC.Document) n44Var.f.get(0);
                } else {
                    document = null;
                }
                if (mn0Var.e > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                n54Var.I(xs4Var, tLObject, stickerSet, document, true, z);
                ys4 ys4Var2 = (ys4) view;
                if (n44Var.d != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ys4Var2.a(z2, true);
                if (n44Var.d != 0) {
                    z5 = true;
                }
                mn0Var.a(z5, true);
                n44Var.f();
                n54Var.W.a();
                if (n44Var.d != 0) {
                    i44Var.T1(view);
                    return;
                }
                return;
            case 6:
            default:
                g64 g64Var = (g64) obj3;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f4 = (Float) serializable;
                Float f5 = (Float) serializable2;
                if (((ykc) obj).d == 1 && g64Var.b != null) {
                    boolean z6 = !g64Var.c;
                    g64Var.c = z6;
                    xp0 xp0Var = g64Var.h;
                    if (xp0Var != null) {
                        xp0Var.a(Boolean.valueOf(z6), Boolean.valueOf(g64Var.d), Boolean.valueOf(g64Var.e));
                    }
                    ((kxb) view2).setChecked(g64Var.c);
                    g64Var.f.g3.O(true);
                    return;
                }
                return;
            case 7:
                i54 i54Var = (i54) obj3;
                ykc ykcVar2 = (ykc) obj;
                View view3 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f6 = (Float) serializable;
                Float f7 = (Float) serializable2;
                i44 i44Var2 = i54Var.c;
                n54 n54Var2 = i54Var.R;
                mn0 mn0Var2 = n54Var2.a;
                Object obj5 = ykcVar2.H;
                if (obj5 instanceof TLRPC.StickerSetCovered) {
                    g44 g44Var2 = (g44) ykcVar2.I;
                    long j5 = i54Var.d;
                    TLRPC.StickerSet stickerSet6 = ((TLRPC.StickerSetCovered) obj5).set;
                    f = 0.0f;
                    long j6 = stickerSet6.id;
                    if (j5 == j6) {
                        i54Var.d = 0L;
                        stickerSet6 = null;
                    } else {
                        i54Var.d = j6;
                        i54Var.f = g44Var2.d;
                        i54Var.e = stickerSet6;
                    }
                    stickerSet2 = stickerSet6;
                } else {
                    f = 0.0f;
                    if (obj5 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj5;
                        long j7 = i54Var.d;
                        stickerSet2 = tL_messages_stickerSet2.set;
                        long j8 = stickerSet2.id;
                        if (j7 == j8) {
                            i54Var.d = 0L;
                        } else {
                            i54Var.d = j8;
                            i54Var.f = tL_messages_stickerSet2.documents;
                            i54Var.e = stickerSet2;
                        }
                    }
                    stickerSet2 = null;
                }
                int childCount2 = i44Var2.getChildCount();
                for (int i2 = 0; i2 < childCount2; i2++) {
                    ys4 ys4Var3 = (ys4) i44Var2.getChildAt(i2);
                    if (ys4Var3 != view3) {
                        ys4Var3.a(false, true);
                    }
                }
                if (i54Var.d != 0 && i54Var.f.size() < i54Var.e.count) {
                    uz6 e02 = uz6.e0(n54Var2.d1);
                    TLRPC.StickerSet stickerSet7 = i54Var.e;
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID2.id = stickerSet7.id;
                    tL_inputStickerSetID2.access_hash = stickerSet7.access_hash;
                    TLRPC.TL_messages_stickerSet o02 = e02.o0(tL_inputStickerSetID2, false);
                    if (o02 != null) {
                        i54Var.f = o02.documents;
                    }
                }
                TLObject tLObject2 = (TLObject) ykcVar2.H;
                xs4 xs4Var2 = n54Var2.O;
                ArrayList arrayList2 = i54Var.f;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    document2 = (TLRPC.Document) i54Var.f.get(0);
                } else {
                    document2 = null;
                }
                if (mn0Var2.e > f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                n54Var2.I(xs4Var2, tLObject2, stickerSet2, document2, false, z3);
                ys4 ys4Var4 = (ys4) view3;
                if (i54Var.d != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                ys4Var4.a(z4, true);
                if (i54Var.d != 0) {
                    z5 = true;
                }
                mn0Var2.a(z5, true);
                i54Var.f();
                n54Var2.H0.a();
                if (i54Var.d != 0) {
                    i44Var2.T1(view3);
                    return;
                }
                return;
        }
    }

    @Override
    public final void k(int i) {
        ArrayList arrayList;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        String str;
        Context context;
        l14 l14Var = (l14) this.b;
        Pattern pattern = l14.L1;
        e eVar = l14Var.i1;
        y04 y04Var = l14Var.k1;
        if (y04Var != null && (arrayList = y04Var.b) != null && !arrayList.isEmpty()) {
            TLRPC.StickerSet stickerSet = ((TLRPC.TL_messages_stickerSet) y04Var.b.get(0)).set;
            if (stickerSet != null && stickerSet.emojis) {
                str = "https://" + pk7.u1(l14Var.a).P2 + "/addemoji/" + tL_messages_stickerSet.set.short_name;
            } else {
                str = "https://" + pk7.u1(l14Var.a).P2 + "/addstickers/" + tL_messages_stickerSet.set.short_name;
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
                b14 b14Var = new b14(l14Var, context, str2, str2, l14Var.H0);
                if (eVar != null) {
                    eVar.showDialog(b14Var);
                } else {
                    b14Var.show();
                }
            } else if (i == 2) {
                try {
                    bm.g(str2);
                    new j41((FrameLayout) l14Var.b, l14Var.H0).k(false).j();
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            }
        }
    }

    @Override
    public final void m(KeyEvent keyEvent) {
        fi4 fi4Var = (fi4) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && fi4Var.y.isShowing()) {
            fi4Var.y.d(true);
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
        ((b43) this.b).invoke(obj);
    }

    @Override
    public final void run() {
        Utilities.d.b(new hh4((lh4) this.b, (byte) 3));
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ((kx3) obj).a.d.p();
                return;
            case 6:
                uz6 e0 = uz6.e0(((f54) obj).w.d1);
                e0.getConnectionsManager().sendRequest(new TLMethod_messages_clearRecentStickers(), new qw6(e0, (byte) 2));
                return;
            default:
                ((um7) obj).run();
                return;
        }
    }

    @Override
    public final void x(long j, m88 m88Var) {
        w9e.a(j, m88Var, ((nv4) this.b).K);
    }

    @Override
    public final int run() {
        return ((FiltersSetupActivity) this.b).x;
    }
}
