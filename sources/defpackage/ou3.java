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
public final class ou3 implements ed, p89, m7, efc, e96, c18, ca3, WriteToSocketDelegate, k8, w89, OnTokenCanceledListener, mi0, bd9, b99, OnSuccessListener, it7, pz4 {
    public final byte a;
    public final Object b;

    public ou3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final i5d S(View view, i5d i5dVar) {
        ((ex4) this.b).q1.j(i5dVar);
        return i5d.b;
    }

    @Override
    public final void a(e18 e18Var) {
        ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
        ArrayList arrayList = ExternalActionActivity.y;
        kha.B = false;
        Intent intent = externalActionActivity.h;
        if (intent != null) {
            externalActionActivity.d(intent, externalActionActivity.n, externalActionActivity.w, true, externalActionActivity.r, externalActionActivity.s ? 1 : 0);
            externalActionActivity.h = null;
        }
        externalActionActivity.c.e0();
        if (gl.P1()) {
            externalActionActivity.d.e0();
        }
        ep7.e().k(ep7.o0, e18Var);
    }

    @Override
    public final void b(da3 da3Var) {
        ((FfmpegAudioDecoder) this.b).o((SimpleDecoderOutputBuffer) da3Var);
    }

    @Override
    public final long c(long j) {
        cl4 cl4Var = (cl4) this.b;
        return xec.j((j * cl4Var.e) / 1000000, 0L, cl4Var.j - 1);
    }

    @Override
    public final boolean e(int i, View view) {
        tu4 tu4Var = (tu4) this.b;
        ArrayList arrayList = tu4Var.c0;
        ArrayList arrayList2 = tu4Var.i0;
        if (i >= 2 && tu4Var.a0 != null && (view instanceof pu4)) {
            int i2 = i - 2;
            if (tu4Var.d0) {
                if (i2 != 0) {
                    i2 = i - 3;
                } else {
                    return false;
                }
            } else if (tu4Var.e0) {
                if (i2 < 0 || i2 >= arrayList.size()) {
                    i2 -= arrayList.size();
                } else {
                    return false;
                }
            }
            if (i2 >= 0 && i2 < tu4Var.g0.size()) {
                rp6 rp6Var = (rp6) tu4Var.g0.get(i2);
                if (arrayList2.isEmpty() && !tu4Var.R) {
                    if (arrayList2.contains(rp6Var)) {
                        arrayList2.remove(rp6Var);
                    } else if (arrayList2.size() + 1 > tu4Var.S) {
                        int i3 = -tu4Var.O;
                        tu4Var.O = i3;
                        gl.B3(i3, view, null);
                        yw0.APP_ERROR.a();
                        return true;
                    } else {
                        arrayList2.add(rp6Var);
                    }
                    gl.W3(tu4Var.d);
                    tu4Var.j();
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void f() {
        ((mw3) this.b).invalidate();
    }

    @Override
    public final void g(int i) {
        ArrayList arrayList;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        String str;
        Context context;
        uy3 uy3Var = (uy3) this.b;
        Pattern pattern = uy3.P1;
        e eVar = uy3Var.m1;
        gy3 gy3Var = uy3Var.o1;
        if (gy3Var != null && (arrayList = gy3Var.b) != null && !arrayList.isEmpty()) {
            TLRPC.StickerSet stickerSet = ((TLRPC.TL_messages_stickerSet) gy3Var.b.get(0)).set;
            if (stickerSet != null && stickerSet.emojis) {
                str = "https://" + ce7.s1(uy3Var.a).N2 + "/addemoji/" + tL_messages_stickerSet.set.short_name;
            } else {
                str = "https://" + ce7.s1(uy3Var.a).N2 + "/addstickers/" + tL_messages_stickerSet.set.short_name;
            }
            String str2 = str;
            if (i == 1) {
                if (eVar != null) {
                    context = eVar.getParentActivity();
                } else {
                    context = null;
                }
                if (context == null) {
                    context = uy3Var.getContext();
                }
                jy3 jy3Var = new jy3(uy3Var, context, str2, str2, uy3Var.J0);
                if (eVar != null) {
                    eVar.showDialog(jy3Var);
                } else {
                    jy3Var.show();
                }
            } else if (i == 2) {
                try {
                    gl.g(str2);
                    new e31((FrameLayout) uy3Var.b, uy3Var.J0).k(false).j();
                } catch (Exception e) {
                    yc4.g(e, true);
                }
            }
        }
    }

    @Override
    public final int h() {
        return pqb.v0(pqb.a7, ((yx4) this.b).J0);
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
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
                x14 x14Var = (x14) obj3;
                tac tacVar = (tac) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f2 = (Float) serializable;
                Float f3 = (Float) serializable2;
                s14 s14Var = x14Var.c;
                x24 x24Var = x14Var.G;
                fm0 fm0Var = x24Var.b;
                Object obj4 = tacVar.H;
                if (obj4 instanceof TLRPC.StickerSetCovered) {
                    q14 q14Var = (q14) tacVar.I;
                    long j = x14Var.d;
                    TLRPC.StickerSet stickerSet3 = ((TLRPC.StickerSetCovered) obj4).set;
                    long j2 = stickerSet3.id;
                    if (j == j2) {
                        x14Var.d = 0L;
                        stickerSet3 = null;
                    } else {
                        x14Var.d = j2;
                        x14Var.f = q14Var.d;
                        x14Var.e = stickerSet3;
                    }
                    stickerSet = stickerSet3;
                } else {
                    if (obj4 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj4;
                        long j3 = x14Var.d;
                        TLRPC.StickerSet stickerSet4 = tL_messages_stickerSet.set;
                        long j4 = stickerSet4.id;
                        if (j3 == j4) {
                            x14Var.d = 0L;
                        } else {
                            x14Var.d = j4;
                            x14Var.f = tL_messages_stickerSet.documents;
                            x14Var.e = stickerSet4;
                            stickerSet = stickerSet4;
                        }
                    }
                    stickerSet = null;
                }
                int childCount = s14Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    yp4 yp4Var = (yp4) s14Var.getChildAt(i);
                    if (yp4Var != view) {
                        yp4Var.a(false, true);
                    }
                }
                if (x14Var.d != 0 && x14Var.f.size() < x14Var.e.count) {
                    ot6 d0 = ot6.d0(x24Var.d1);
                    TLRPC.StickerSet stickerSet5 = x14Var.e;
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID.id = stickerSet5.id;
                    tL_inputStickerSetID.access_hash = stickerSet5.access_hash;
                    TLRPC.TL_messages_stickerSet n0 = d0.n0(tL_inputStickerSetID, false);
                    if (n0 != null) {
                        x14Var.f = n0.documents;
                    }
                }
                TLObject tLObject = (TLObject) tacVar.H;
                xp4 xp4Var = x24Var.M;
                ArrayList arrayList = x14Var.f;
                if (arrayList != null && !arrayList.isEmpty()) {
                    document = (TLRPC.Document) x14Var.f.get(0);
                } else {
                    document = null;
                }
                if (fm0Var.e > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                x24Var.I(xp4Var, tLObject, stickerSet, document, true, z);
                yp4 yp4Var2 = (yp4) view;
                if (x14Var.d != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                yp4Var2.a(z2, true);
                if (x14Var.d != 0) {
                    z5 = true;
                }
                fm0Var.a(z5, true);
                x14Var.f();
                x24Var.W.a();
                if (x14Var.d != 0) {
                    s14Var.O1(view);
                    return;
                }
                return;
            case 5:
            default:
                q34 q34Var = (q34) obj3;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f4 = (Float) serializable;
                Float f5 = (Float) serializable2;
                if (((tac) obj).d == 1 && q34Var.b != null) {
                    boolean z6 = !q34Var.c;
                    q34Var.c = z6;
                    qo0 qo0Var = q34Var.h;
                    if (qo0Var != null) {
                        qo0Var.a(Boolean.valueOf(z6), Boolean.valueOf(q34Var.d), Boolean.valueOf(q34Var.e));
                    }
                    ((lnb) view2).setChecked(q34Var.c);
                    q34Var.f.g3.O(true);
                    return;
                }
                return;
            case 6:
                s24 s24Var = (s24) obj3;
                tac tacVar2 = (tac) obj;
                View view3 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f6 = (Float) serializable;
                Float f7 = (Float) serializable2;
                s14 s14Var2 = s24Var.c;
                x24 x24Var2 = s24Var.R;
                fm0 fm0Var2 = x24Var2.a;
                Object obj5 = tacVar2.H;
                if (obj5 instanceof TLRPC.StickerSetCovered) {
                    q14 q14Var2 = (q14) tacVar2.I;
                    long j5 = s24Var.d;
                    TLRPC.StickerSet stickerSet6 = ((TLRPC.StickerSetCovered) obj5).set;
                    f = 0.0f;
                    long j6 = stickerSet6.id;
                    if (j5 == j6) {
                        s24Var.d = 0L;
                        stickerSet6 = null;
                    } else {
                        s24Var.d = j6;
                        s24Var.f = q14Var2.d;
                        s24Var.e = stickerSet6;
                    }
                    stickerSet2 = stickerSet6;
                } else {
                    f = 0.0f;
                    if (obj5 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj5;
                        long j7 = s24Var.d;
                        stickerSet2 = tL_messages_stickerSet2.set;
                        long j8 = stickerSet2.id;
                        if (j7 == j8) {
                            s24Var.d = 0L;
                        } else {
                            s24Var.d = j8;
                            s24Var.f = tL_messages_stickerSet2.documents;
                            s24Var.e = stickerSet2;
                        }
                    }
                    stickerSet2 = null;
                }
                int childCount2 = s14Var2.getChildCount();
                for (int i2 = 0; i2 < childCount2; i2++) {
                    yp4 yp4Var3 = (yp4) s14Var2.getChildAt(i2);
                    if (yp4Var3 != view3) {
                        yp4Var3.a(false, true);
                    }
                }
                if (s24Var.d != 0 && s24Var.f.size() < s24Var.e.count) {
                    ot6 d02 = ot6.d0(x24Var2.d1);
                    TLRPC.StickerSet stickerSet7 = s24Var.e;
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID2.id = stickerSet7.id;
                    tL_inputStickerSetID2.access_hash = stickerSet7.access_hash;
                    TLRPC.TL_messages_stickerSet n02 = d02.n0(tL_inputStickerSetID2, false);
                    if (n02 != null) {
                        s24Var.f = n02.documents;
                    }
                }
                TLObject tLObject2 = (TLObject) tacVar2.H;
                xp4 xp4Var2 = x24Var2.O;
                ArrayList arrayList2 = s24Var.f;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    document2 = (TLRPC.Document) s24Var.f.get(0);
                } else {
                    document2 = null;
                }
                if (fm0Var2.e > f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                x24Var2.I(xp4Var2, tLObject2, stickerSet2, document2, false, z3);
                yp4 yp4Var4 = (yp4) view3;
                if (s24Var.d != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                yp4Var4.a(z4, true);
                if (s24Var.d != 0) {
                    z5 = true;
                }
                fm0Var2.a(z5, true);
                s24Var.f();
                x24Var2.H0.a();
                if (s24Var.d != 0) {
                    s14Var2.O1(view3);
                    return;
                }
                return;
        }
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                ((di8) obj).B((ru6) obj2);
                return;
            case 9:
                ((di8) obj).l((nz) obj2);
                return;
            case 10:
                ((di8) obj).m((t4c) obj2);
                return;
            case 11:
                ((di8) obj).x((w43) obj2);
                return;
            case 12:
                ((di8) obj).B(((w64) obj2).a.Q);
                return;
            case 13:
                ((di8) obj).L((ch7) obj2);
                return;
            default:
                ((di8) obj).G((rb9) obj2);
                return;
        }
    }

    @Override
    public final void m(long j, b08 b08Var) {
        fyd.a(j, b08Var, ((es4) this.b).K);
    }

    @Override
    public final void o(KeyEvent keyEvent) {
        ef4 ef4Var = (ef4) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && ef4Var.y.isShowing()) {
            ef4Var.y.d(true);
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
        ((v13) this.b).invoke(obj);
    }

    @Override
    public final void run() {
        Utilities.d.c(new fe4((je4) this.b, (byte) 3));
    }

    @Override
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((qu3) obj).a.d.p();
                return;
            case 5:
                ot6 d0 = ot6.d0(((p24) obj).w.d1);
                d0.getConnectionsManager().sendRequest(new TLRPC.TL_messages_clearRecentStickers(), new jq6(d0, (byte) 2));
                return;
            case 23:
                ((ig7) obj).run();
                return;
            default:
                ((yy4) obj).F0();
                return;
        }
    }

    @Override
    public final int run() {
        return ((FiltersSetupActivity) this.b).x;
    }
}
