package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getAttachedStickers;
import org.telegram.tlgen.TLMethod_messages_getStickerSet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
public class iob extends i01 implements f38 {
    public ng9 A1;
    public final AnimatorSet[] B1;
    public final View[] C1;
    public if6 D1;
    public final e E1;
    public w52 F1;
    public final Activity G1;
    public int H1;
    public int I1;
    public boolean J1;
    public boolean K1;
    public TLRPC.TL_messages_stickerSet L1;
    public TLRPC.Document M1;
    public xpa N1;
    public TLRPC.InputStickerSet O1;
    public ArrayList P1;
    public final ArrayList Q1;
    public ArrayList R1;
    public HashMap S1;
    public final String T1;
    public final fob U1;
    public gob V1;
    public tp5 W1;
    public int X1;
    public int Y1;
    public boolean Z1;
    public boolean a2;
    public boolean b2;
    public boolean c2;
    public int d2;
    public final fr e2;
    public final xnb f2;
    public sta g2;
    public String h2;
    public int i2;
    public boolean j2;
    public Pattern k1;
    public String k2;
    public bea l1;
    public Runnable l2;
    public eob m1;
    public ArrayList m2;
    public m76 n1;
    public int n2;
    public TLRPC.Document o1;
    public int o2;
    public vj6 p1;
    public t7 q1;
    public c8 r1;
    public kp s1;
    public q19 t1;
    public FrameLayout u1;
    public FrameLayout v1;
    public TextView w1;
    public View x1;
    public yg0 y1;
    public TextView z1;

    public iob(Context context, Object obj, TLObject tLObject, h8c h8cVar) {
        super(1, h8cVar, context, false);
        this.B1 = new AnimatorSet[2];
        this.C1 = new View[2];
        this.c2 = true;
        this.e2 = new fr((byte) 9);
        this.f2 = new xnb(this);
        this.K0 = h8cVar;
        E();
        this.G1 = (Activity) context;
        TLMethod_messages_getAttachedStickers tLMethod_messages_getAttachedStickers = new TLMethod_messages_getAttachedStickers();
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.Photo photo = (TLRPC.Photo) tLObject;
            TLRPC.TL_inputStickeredMediaPhoto tL_inputStickeredMediaPhoto = new TLRPC.TL_inputStickeredMediaPhoto();
            TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
            tL_inputStickeredMediaPhoto.id = tL_inputPhoto;
            tL_inputPhoto.id = photo.id;
            tL_inputPhoto.access_hash = photo.access_hash;
            byte[] bArr = photo.file_reference;
            tL_inputPhoto.file_reference = bArr;
            if (bArr == null) {
                tL_inputPhoto.file_reference = new byte[0];
            }
            tLMethod_messages_getAttachedStickers.media = tL_inputStickeredMediaPhoto;
        } else if (tLObject instanceof TLRPC.Document) {
            TLRPC.Document document = (TLRPC.Document) tLObject;
            TLRPC.TL_inputStickeredMediaDocument tL_inputStickeredMediaDocument = new TLRPC.TL_inputStickeredMediaDocument();
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tL_inputStickeredMediaDocument.id = tL_inputDocument;
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            byte[] bArr2 = document.file_reference;
            tL_inputDocument.file_reference = bArr2;
            if (bArr2 == null) {
                tL_inputDocument.file_reference = new byte[0];
            }
            tLMethod_messages_getAttachedStickers.media = tL_inputStickeredMediaDocument;
        }
        cs8 cs8Var = (cs8) this;
        this.Y1 = ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_messages_getAttachedStickers, new ww0(cs8Var, obj, tLMethod_messages_getAttachedStickers, new f4b(cs8Var, tLMethod_messages_getAttachedStickers, (byte) 11), (byte) 26));
        F0(context);
    }

    public static void C0(e eVar, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, TLRPC.Document document) {
        yx1 yx1Var;
        boolean z;
        TLRPC.StickerSet stickerSet;
        if (eVar != null) {
            if (eVar instanceof yx1) {
                yx1Var = (yx1) eVar;
            } else {
                yx1Var = null;
            }
            if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null && stickerSet.creator) {
                z = true;
            } else {
                z = false;
            }
            if (document != null && document.mime_type.equals("image/webp")) {
                ArrayList arrayList = new ArrayList();
                ok4.I(hwc.w0);
                File M = ok4.M(document, null, true, true);
                if (M != null && M.exists()) {
                    cn.h3(new poa(M, arrayList, eVar, yx1Var, document, z, tL_messages_stickerSet), 300L);
                    return;
                }
                return;
            }
            cn.h3(new oo7(eVar, (Object) tL_messages_stickerSet, (Object) document, (Object) yx1Var, z, (byte) 22), 300L);
        }
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final void A0(TextView textView, String str, boolean z) {
        if (z) {
            textView.setText(xo6.M0(2131748874, null));
            n9c.X(textView, l8c.q6, this.K0);
            this.j2 = true;
            this.h2 = str;
            return;
        }
        sta staVar = this.g2;
        if (staVar != null) {
            cn.r(staVar);
            this.g2 = null;
            this.h2 = null;
            if (this.i2 != 0) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.i2, true);
            }
        }
        if (TextUtils.isEmpty(str)) {
            textView.setText(xo6.M0(2131748876, null));
            n9c.X(textView, l8c.k5, this.K0);
            return;
        }
        this.j2 = false;
        if (str != null) {
            if (!str.startsWith("_") && !str.endsWith("_")) {
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    char charAt = str.charAt(i);
                    if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        textView.setText(xo6.M0(2131748876, null));
                        n9c.X(textView, l8c.j7, this.K0);
                        return;
                    }
                }
            } else {
                textView.setText(xo6.M0(2131748872, null));
                n9c.X(textView, l8c.j7, this.K0);
                return;
            }
        }
        if (str != null && str.length() >= 5) {
            if (str.length() > 32) {
                textView.setText(xo6.M0(2131748871, null));
                n9c.X(textView, l8c.j7, this.K0);
                return;
            }
            textView.setText(xo6.M0(2131748873, null));
            n9c.X(textView, l8c.z6, this.K0);
            this.h2 = str;
            sta staVar2 = new sta(this, str, textView, (byte) 27);
            this.g2 = staVar2;
            cn.h3(staVar2, 300L);
            return;
        }
        textView.setText(xo6.M0(2131748870, null));
        n9c.X(textView, l8c.j7, this.K0);
    }

    public final void B0() {
        if (!this.K1) {
            return;
        }
        this.n1.h(null);
        this.K1 = false;
        this.e2.p(true);
        cn.e0(this.l1, new ap0((byte) 27));
        this.q1.postDelayed(new vnb(this, (byte) 0), 200L);
        this.s1.c(xo6.M0(2131751144, null), true, true);
    }

    public final void D0() {
        if (this.K1) {
            return;
        }
        this.n1.h(this.l1);
        this.K1 = true;
        fr frVar = this.e2;
        char c = 0;
        frVar.p(false);
        float f = 0.0f;
        Float valueOf = Float.valueOf(0.0f);
        ArrayList arrayList = (ArrayList) frVar.d;
        if (arrayList.isEmpty()) {
            for (int i = 0; i < 6; i++) {
                arrayList.add(valueOf);
                ((ArrayList) frVar.e).add(valueOf);
                ((ArrayList) frVar.f).add(valueOf);
            }
        }
        int i2 = 0;
        for (int i3 = 6; i2 < i3; i3 = 6) {
            long nextFloat = Utilities.b.nextFloat() * 300.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, -2.0f, 0.0f, 2.0f, 0.0f);
            ofFloat.addUpdateListener(new hob(frVar, i2, (byte) 3));
            ofFloat.setRepeatCount(-1);
            ofFloat.setRepeatMode(1);
            ofFloat.setInterpolator(new LinearInterpolator());
            ofFloat.setCurrentPlayTime(nextFloat);
            ofFloat.setDuration(300L);
            ofFloat.start();
            float M = cn.M(0.5f);
            char c2 = c;
            float f2 = f;
            float[] fArr = new float[5];
            fArr[c2] = f2;
            fArr[1] = M;
            fArr[2] = f2;
            fArr[3] = -M;
            fArr[4] = f2;
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(fArr);
            ofFloat2.addUpdateListener(new hob(frVar, i2, (byte) 4));
            ofFloat2.setRepeatCount(-1);
            ofFloat2.setRepeatMode(1);
            ofFloat2.setInterpolator(new LinearInterpolator());
            ofFloat2.setCurrentPlayTime(nextFloat);
            ofFloat2.setDuration(360L);
            ofFloat2.start();
            float[] fArr2 = new float[4];
            fArr2[c2] = f2;
            fArr2[1] = M;
            fArr2[2] = f2 - M;
            fArr2[3] = f2;
            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(fArr2);
            ofFloat3.addUpdateListener(new hob(frVar, i2, (byte) 5));
            ofFloat3.setRepeatCount(-1);
            ofFloat3.setRepeatMode(1);
            ofFloat3.setInterpolator(new LinearInterpolator());
            ofFloat3.setCurrentPlayTime(nextFloat);
            ofFloat3.setDuration(300L);
            ofFloat3.start();
            ((ArrayList) frVar.a).add(ofFloat);
            ((ArrayList) frVar.b).add(ofFloat2);
            ((ArrayList) frVar.c).add(ofFloat3);
            i2++;
            c = c2;
            f = f2;
        }
        cn.e0(this.l1, new ap0((byte) 28));
        this.q1.postDelayed(new vnb(this, (byte) 1), 200L);
        this.s1.c(xo6.M0(2131751277, null), true, true);
    }

    public final void E0() {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.v1, View.ALPHA, 0.0f));
        animatorSet.setDuration(200L);
        animatorSet.addListener(new qib(this, (byte) 3));
        animatorSet.start();
    }

    public final void F0(Context context) {
        int i;
        aob aobVar = new aob(this, context);
        this.b = aobVar;
        aobVar.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.setPadding(i2, 0, i2, 0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, cn.i1(), 51);
        layoutParams.topMargin = cn.M(48.0f);
        View view = new View(context);
        View[] viewArr = this.C1;
        viewArr[0] = view;
        int i3 = l8c.P5;
        n9c.h(i3, this.K0, view);
        viewArr[0].setAlpha(0.0f);
        viewArr[0].setVisibility(4);
        viewArr[0].setTag(1);
        this.b.addView(viewArr[0], layoutParams);
        bea beaVar = new bea((byte) 6, context, this);
        this.l1 = beaVar;
        beaVar.setTag(14);
        bea beaVar2 = this.l1;
        getContext();
        w52 w52Var = new w52(this);
        this.F1 = w52Var;
        beaVar2.setLayoutManager(w52Var);
        this.F1.O = new wt0(this, (byte) 19);
        this.n1 = new m76(new bob(this));
        bea beaVar3 = this.l1;
        eob eobVar = new eob(this, context);
        this.m1 = eobVar;
        beaVar3.setAdapter(eobVar);
        this.l1.setVerticalScrollBarEnabled(false);
        this.l1.i(new ym3((byte) 14));
        this.l1.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
        this.l1.setClipToPadding(false);
        this.l1.setEnabled(true);
        n9c.H(this.l1, l8c.u5, this.K0);
        this.l1.setOnTouchListener(new c7(this, (byte) 15));
        this.l1.setOnScrollListener(new ucb(this, (byte) 4));
        ng9 ng9Var = new ng9(this, (byte) 19);
        this.A1 = ng9Var;
        this.l1.setOnItemClickListener(ng9Var);
        this.b.addView(this.l1, mgf.d(-1, -1.0f, 51, 0.0f, 48.0f, 0.0f, 48.0f));
        if6 if6Var = new if6((byte) 29, context, this);
        this.D1 = if6Var;
        this.b.addView(if6Var, mgf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.l1.setEmptyView(this.D1);
        this.D1.setOnTouchListener(new x72((byte) 22));
        vj6 vj6Var = new vj6(context, null);
        this.p1 = vj6Var;
        vj6Var.setLines(1);
        this.p1.setSingleLine(true);
        n9c.X(this.p1, l8c.d5, this.K0);
        this.p1.setTextSize(1, 20.0f);
        n9c.G(this.p1, l8c.e5, this.K0);
        this.p1.setEllipsize(TextUtils.TruncateAt.END);
        this.p1.setPadding(cn.M(18.0f), cn.M(6.0f), cn.M(18.0f), cn.M(6.0f));
        this.p1.setGravity(16);
        this.p1.setTypeface(cn.o());
        this.b.addView(this.p1, mgf.d(-1, 50.0f, 51, 0.0f, 0.0f, 40.0f, 0.0f));
        t7 t7Var = new t7(context, null, 0, l8c.u0(l8c.sj, this.K0), false, this.K0);
        this.q1 = t7Var;
        t7Var.setLongClickEnabled(false);
        this.q1.setSubMenuOpenSide(2);
        this.q1.setIcon(2131231253);
        t7 t7Var2 = this.q1;
        int i4 = l8c.wj;
        n9c.R(t7Var2, l8c.d0(l8c.u0(i4, this.K0), 1, -1), null, n9c.M(i4), this.K0);
        this.b.addView(this.q1, mgf.d(40, 40.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
        this.q1.e(1, 2131232378, xo6.M0(2131744296, null));
        this.q1.e(2, 2131232218, xo6.M0(2131751685, null));
        this.q1.setOnClickListener(new tnb(this, (byte) 1));
        this.q1.setDelegate(new unb(this));
        this.q1.setContentDescription(xo6.M0(2131754834, null));
        t7 t7Var3 = this.q1;
        if (this.O1 != null) {
            i = 0;
        } else {
            i = 8;
        }
        t7Var3.setVisibility(i);
        this.D1.addView(new RadialProgressView(context, null), mgf.e(-2, -2, 17));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, cn.i1(), 83);
        layoutParams2.bottomMargin = cn.M(48.0f);
        View view2 = new View(context);
        viewArr[1] = view2;
        n9c.h(i3, this.K0, view2);
        this.b.addView(viewArr[1], layoutParams2);
        kp kpVar = new kp(context, false, false, false);
        this.s1 = kpVar;
        int i5 = l8c.b5;
        int u0 = l8c.u0(i5, this.K0);
        int i6 = l8c.c6;
        l4a e0 = l8c.e0(u0, l8c.u0(i6, this.K0));
        j9c M = n9c.M(i5);
        j9c M2 = n9c.M(i6);
        h8c h8cVar = this.K0;
        kpVar.setBackground(e0);
        n9c.j(kpVar, e0, M, M2, h8cVar);
        kp kpVar2 = this.s1;
        int i7 = l8c.h5;
        this.d2 = i7;
        n9c.U(kpVar2, i7, this.K0);
        this.s1.setTextSize(cn.M(14.0f));
        this.s1.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
        this.s1.setTypeface(cn.o());
        this.s1.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(context);
        this.u1 = frameLayout;
        frameLayout.addView(this.s1, mgf.c(48.0f, -1));
        this.b.addView(this.u1, mgf.e(-1, -2, 83));
        q19 q19Var = new q19(cn.M(24.0f), this.K0, context, false);
        this.t1 = q19Var;
        q19Var.setIcon(2131624327);
        this.t1.setVisibility(4);
        this.b.addView(this.t1, mgf.d(-1, 48.0f, 87, 8.0f, 0.0f, 8.0f, 8.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.v1 = frameLayout2;
        frameLayout2.setVisibility(8);
        this.v1.setSoundEffectsEnabled(false);
        this.b.addView(this.v1, mgf.c(-1.0f, -1));
        this.v1.setOnClickListener(new tnb(this, (byte) 2));
        yg0 yg0Var = new yg0(context);
        this.y1 = yg0Var;
        yg0Var.setAspectFit(true);
        this.y1.setLayerNum(7);
        this.v1.addView(this.y1);
        TextView textView = new TextView(context);
        this.z1 = textView;
        textView.setTextSize(1, 30.0f);
        this.z1.setGravity(85);
        this.v1.addView(this.z1);
        TextView textView2 = new TextView(context);
        this.w1 = textView2;
        textView2.setTextSize(1, 14.0f);
        n9c.X(this.w1, i7, this.K0);
        n9c.R(this.w1, l8c.e0(l8c.u0(i5, this.K0), l8c.u0(i6, this.K0)), n9c.M(i5), n9c.M(i6), this.K0);
        this.w1.setGravity(17);
        this.w1.setPadding(cn.M(29.0f), 0, cn.M(29.0f), 0);
        this.w1.setTypeface(cn.o());
        this.v1.addView(this.w1, mgf.e(-1, 48, 83));
        this.w1.setOnClickListener(new tnb(this, (byte) 3));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, cn.i1(), 83);
        layoutParams3.bottomMargin = cn.M(48.0f);
        View view3 = new View(context);
        this.x1 = view3;
        n9c.h(i3, this.K0, view3);
        this.v1.addView(this.x1, layoutParams3);
        j38.e().b(this, j38.r4);
        if (this.Q1 != null) {
            j38.f(this.a).b(this, j38.W1);
            j38.f(this.a).b(this, j38.X1);
        }
        j38.f(this.a).b(this, j38.z0);
        P0();
        R0();
        O0();
        N0(false);
        this.m1.f();
    }

    public final boolean G0() {
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.L1;
        if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || !stickerSet.emojis) {
            if (tL_messages_stickerSet == null && this.J1) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void H0() {
        String str;
        if (this.O1 != null) {
            x57 e0 = x57.e0(this.a);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.L1;
            if (tL_messages_stickerSet == null && (str = this.O1.short_name) != null) {
                tL_messages_stickerSet = e0.r0(str);
                this.L1 = tL_messages_stickerSet;
            }
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
            if (tL_messages_stickerSet == null) {
                tL_messages_stickerSet2 = e0.q0(this.O1.id);
                this.L1 = tL_messages_stickerSet2;
            }
            if (tL_messages_stickerSet2 == null) {
                TLMethod_messages_getStickerSet tLMethod_messages_getStickerSet = new TLMethod_messages_getStickerSet();
                tLMethod_messages_getStickerSet.stickerset = this.O1;
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_messages_getStickerSet, new f4b(this, e0, (byte) 10));
            } else {
                if (this.m1 != null) {
                    R0();
                    P0();
                    this.m1.f();
                }
                O0();
                e0.t1(this.L1);
                z0();
            }
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = this.L1;
        if (tL_messages_stickerSet3 != null) {
            this.a2 = !tL_messages_stickerSet3.set.masks;
        }
        z0();
    }

    public final void I0(xpa xpaVar) {
        int indexOf = this.R1.indexOf(xpaVar);
        if (indexOf >= 0) {
            this.R1.remove(indexOf);
            this.m1.s(indexOf);
            if (this.R1.isEmpty()) {
                dismiss();
            } else {
                P0();
            }
        }
    }

    public final void J0(int i, boolean z) {
        Integer num;
        float f;
        if (this.P1 == null) {
            View[] viewArr = this.C1;
            if (z) {
                if (viewArr[i].getTag() == null) {
                    return;
                }
            } else if (viewArr[i].getTag() != null) {
                return;
            }
            View view = viewArr[i];
            if (z) {
                num = null;
            } else {
                num = 1;
            }
            view.setTag(num);
            if (z) {
                viewArr[i].setVisibility(0);
            }
            AnimatorSet[] animatorSetArr = this.B1;
            AnimatorSet animatorSet = animatorSetArr[i];
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSetArr[i] = animatorSet2;
            View view2 = viewArr[i];
            Property property = View.ALPHA;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet2.playTogether(ObjectAnimator.ofFloat(view2, property, f));
            animatorSetArr[i].setDuration(150L);
            animatorSetArr[i].addListener(new y5(this, i, z));
            animatorSetArr[i].start();
        }
    }

    public final void K0(View.OnClickListener onClickListener, String str, int i) {
        L0(onClickListener, str, i, -1, -1);
    }

    public final void L0(View.OnClickListener onClickListener, String str, int i, int i2, int i3) {
        if (i >= 0) {
            kp kpVar = this.s1;
            this.d2 = i;
            n9c.U(kpVar, i, this.K0);
        }
        this.s1.c(str, false, true);
        this.s1.setOnClickListener(onClickListener);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.s1.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.C1[1].getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) this.l1.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) this.D1.getLayoutParams();
        if (onClickListener == null) {
            this.s1.setAlpha(0.0f);
        } else if (i2 >= 0 && i3 >= 0) {
            kp kpVar2 = this.s1;
            int M = cn.M(24.0f);
            int u0 = l8c.u0(i2, this.K0);
            int u02 = l8c.u0(i3, this.K0);
            n9c.R(kpVar2, l8c.h0(M, M, M, M, u0, u02, u02), n9c.M(i2), n9c.M(i3), this.K0);
            n9c.h(l8c.b5, this.K0, this.u1);
            int M2 = cn.M(8.0f);
            marginLayoutParams.bottomMargin = M2;
            marginLayoutParams.rightMargin = M2;
            marginLayoutParams.topMargin = M2;
            marginLayoutParams.leftMargin = M2;
            int M3 = cn.M(64.0f);
            marginLayoutParams2.bottomMargin = M3;
            marginLayoutParams3.bottomMargin = M3;
            marginLayoutParams4.bottomMargin = M3;
            if (this.s1.getAlpha() < 1.0f) {
                j19.u(this.s1.animate().alpha(1.0f), m93.h, 240L);
            }
        } else {
            kp kpVar3 = this.s1;
            int i4 = l8c.b5;
            int u03 = l8c.u0(i4, this.K0);
            int i5 = l8c.k7;
            n9c.R(kpVar3, l8c.e0(u03, l8c.q1(0.1f, l8c.u0(i5, this.K0))), n9c.M(i4), n9c.K(0.1f, i5), this.K0);
            this.u1.setBackgroundColor(0);
            marginLayoutParams.bottomMargin = 0;
            marginLayoutParams.rightMargin = 0;
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.leftMargin = 0;
            int M4 = cn.M(48.0f);
            marginLayoutParams2.bottomMargin = M4;
            marginLayoutParams3.bottomMargin = M4;
            marginLayoutParams4.bottomMargin = M4;
            if (this.s1.getAlpha() < 1.0f) {
                j19.u(this.s1.animate().alpha(1.0f), m93.h, 240L);
            }
        }
        this.b.requestLayout();
    }

    public final void M0(int i) {
        this.X1 = i;
        if (this.P1 == null) {
            float f = i;
            this.p1.setTranslationY(f);
            if (this.Q1 == null) {
                this.q1.setTranslationY(f);
            }
            this.C1[0].setTranslationY(f);
        }
        this.b.invalidate();
    }

    public final void N0(boolean z) {
        this.m1.getClass();
        this.p1.setHighlightColor(l8c.u0(l8c.f5, this.K0));
        this.v1.setBackgroundColor(l8c.u0(l8c.b5, this.K0) & (-536870913));
        this.q1.setIconColor(l8c.u0(l8c.sj, this.K0));
        this.q1.O(l8c.u0(l8c.y8, this.K0), false);
        this.q1.O(l8c.u0(l8c.z8, this.K0), true);
        this.q1.setPopupItemsSelectorColor(l8c.u0(l8c.C5, this.K0));
        this.q1.I(l8c.u0(l8c.A8, this.K0));
        if (this.r1 != null) {
            int u0 = l8c.u0(l8c.k7, this.K0);
            this.r1.d(u0, u0);
            this.r1.setSelectorColor(l8c.q1(0.1f, u0));
            if (this.r1.getRightIcon() != null && u0 != this.n2) {
                this.n2 = u0;
                this.r1.getRightIcon().setColorFilter(u0);
            }
        }
        if (z) {
            if (l8c.g1() && this.m2 == null) {
                ArrayList O = O();
                this.m2 = O;
                int size = O.size();
                for (int i = 0; i < size; i++) {
                    ((p9c) this.m2.get(i)).g = null;
                }
            }
            int size2 = this.m2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                p9c p9cVar = (p9c) this.m2.get(i2);
                p9cVar.e(l8c.u0(p9cVar.e, this.K0), false, false);
            }
        }
        if (!l8c.g1() && this.m2 != null) {
            this.m2 = null;
        }
    }

    @Override
    public final ArrayList O() {
        ArrayList arrayList = new ArrayList();
        m30 m30Var = new m30(this, (byte) 20);
        ViewGroup viewGroup = this.b;
        Drawable[] drawableArr = {this.t0};
        int i = l8c.b5;
        arrayList.add(new p9c(viewGroup, 0, (Class[]) null, (Paint) null, drawableArr, (o9c) null, i));
        arrayList.add(new p9c(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.rj));
        if (this.m1.r.P1 != null) {
            wg4.a(arrayList, m30Var);
        }
        arrayList.add(new p9c(this.q1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.wj));
        arrayList.add(new p9c(this.s1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        kp kpVar = this.s1;
        int i2 = l8c.c6;
        arrayList.add(new p9c(kpVar, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i2));
        arrayList.add(new p9c(this.s1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, this.d2));
        arrayList.add(new p9c(this.w1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.w1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i2));
        return arrayList;
    }

    public final void O0() {
        if (this.b != null && !hwc.h(this.a).p()) {
            fi7.g4(this.L1);
        }
    }

    public final void P0() {
        int size;
        int size2;
        ArrayList<TLRPC.Document> arrayList;
        boolean z;
        TLRPC.StickerSet stickerSet;
        String G;
        int i;
        int i2;
        String G2;
        ArrayList<TLRPC.Document> arrayList2;
        TLRPC.StickerSet stickerSet2;
        int size3;
        TLRPC.StickerSet stickerSet3;
        int size4;
        TLRPC.StickerSet stickerSet4;
        TLRPC.StickerSet stickerSet5;
        int i3;
        String M0;
        int i4;
        int i5;
        int i6;
        TLRPC.StickerSet stickerSet6;
        boolean z2;
        TLRPC.StickerSet stickerSet7;
        float f;
        if (this.p1 == null) {
            return;
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.L1;
        int i7 = 1;
        if (tL_messages_stickerSet != null && (arrayList = tL_messages_stickerSet.documents) != null && !arrayList.isEmpty()) {
            CharSequence m = u24.m(this.L1.set.title, this.p1.getPaint().getFontMetricsInt(), false, null, 0);
            try {
                Pattern pattern = this.k1;
                if (pattern == null) {
                    pattern = Pattern.compile("@[a-zA-Z\\d_]{1,32}");
                    this.k1 = pattern;
                }
                Matcher matcher = pattern.matcher(m);
                SpannableStringBuilder spannableStringBuilder = null;
                while (matcher.find()) {
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder(m);
                    }
                    int start = matcher.start();
                    int end = matcher.end();
                    if (this.L1.set.title.charAt(start) != '@') {
                        start++;
                    }
                    spannableStringBuilder.setSpan(new qk((byte) 4, this, m.subSequence(start + 1, end).toString()), start, end, 0);
                }
                if (spannableStringBuilder != null) {
                    m = spannableStringBuilder;
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
            this.p1.setText(m);
            if (G0()) {
                int measuredWidth = this.l1.getMeasuredWidth();
                if (measuredWidth == 0) {
                    measuredWidth = cn.q.x;
                }
                eob eobVar = this.m1;
                if (cn.S1()) {
                    f = 60.0f;
                } else {
                    f = 45.0f;
                }
                eobVar.d = Math.max(1, measuredWidth / cn.M(f));
            } else {
                this.m1.d = 5;
            }
            this.F1.x1(this.m1.d);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = this.L1;
            int i8 = -1;
            if (tL_messages_stickerSet2 != null && (stickerSet7 = tL_messages_stickerSet2.set) != null && stickerSet7.emojis && !hwc.h(this.a).p() && this.W1 == null) {
                if (this.L1.documents != null) {
                    for (int i9 = 0; i9 < this.L1.documents.size(); i9++) {
                        if (!fi7.y3(this.L1.documents.get(i9))) {
                            this.t1.setVisibility(0);
                            this.s1.setBackground(null);
                            K0(null, null, -1);
                            this.t1.b(xo6.M0(2131743311, null), new tnb(this, (byte) 8), false);
                            return;
                        }
                    }
                }
            } else {
                this.t1.setVisibility(4);
            }
            x57 e0 = x57.e0(this.a);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = this.L1;
            if (tL_messages_stickerSet3 != null && (stickerSet6 = tL_messages_stickerSet3.set) != null && stickerSet6.emojis) {
                ArrayList u0 = e0.u0(5);
                for (int i10 = 0; u0 != null && i10 < u0.size(); i10++) {
                    if (u0.get(i10) != null && ((TLRPC.TL_messages_stickerSet) u0.get(i10)).set != null && ((TLRPC.TL_messages_stickerSet) u0.get(i10)).set.id == this.L1.set.id) {
                        z2 = true;
                        break;
                    }
                }
                z2 = false;
                z = !z2;
            } else if (tL_messages_stickerSet3 != null && (stickerSet = tL_messages_stickerSet3.set) != null && e0.E0(stickerSet.id, true)) {
                z = false;
            } else {
                z = true;
            }
            tp5 tp5Var = this.W1;
            if (tp5Var != null) {
                tnb tnbVar = new tnb(this, (byte) 9);
                boolean z3 = tp5Var.c.R;
                boolean z4 = tp5Var.a;
                if (z3) {
                    if (z4) {
                        i6 = 2131745871;
                    } else {
                        i6 = 2131745097;
                    }
                    M0 = xo6.M0(i6, null);
                } else {
                    if (z4) {
                        i3 = 2131745870;
                    } else {
                        i3 = 2131745096;
                    }
                    M0 = xo6.M0(i3, null);
                }
                String str = M0;
                boolean z5 = this.W1.a;
                if (z5) {
                    i4 = l8c.k7;
                } else {
                    i4 = l8c.Bi;
                }
                if (!z5) {
                    i5 = l8c.xi;
                } else {
                    i5 = -1;
                }
                if (!z5) {
                    i8 = l8c.zi;
                }
                L0(tnbVar, str, i4, i5, i8);
                return;
            }
            if (z) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = this.L1;
                if (tL_messages_stickerSet4 != null && (stickerSet5 = tL_messages_stickerSet4.set) != null && stickerSet5.emojis) {
                    i7 = 5;
                } else if (tL_messages_stickerSet4 == null || (stickerSet4 = tL_messages_stickerSet4.set) == null || !stickerSet4.masks) {
                    i7 = 0;
                }
                if (!e0.a0[i7]) {
                    e0.E(i7);
                    L0(null, "", -1, -1, -1);
                    return;
                }
            }
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet5 = this.L1;
            if (z) {
                if (tL_messages_stickerSet5 != null && (stickerSet3 = tL_messages_stickerSet5.set) != null && stickerSet3.masks) {
                    ArrayList<TLRPC.Document> arrayList3 = tL_messages_stickerSet5.documents;
                    if (arrayList3 == null) {
                        size4 = 0;
                    } else {
                        size4 = arrayList3.size();
                    }
                    G2 = xo6.G(size4, "AddManyMasksCount", new Object[0]);
                } else if (tL_messages_stickerSet5 != null && (stickerSet2 = tL_messages_stickerSet5.set) != null && stickerSet2.emojis) {
                    ArrayList<TLRPC.Document> arrayList4 = tL_messages_stickerSet5.documents;
                    if (arrayList4 == null) {
                        size3 = 0;
                    } else {
                        size3 = arrayList4.size();
                    }
                    G2 = xo6.G(size3, "AddManyEmojiCount", new Object[0]);
                } else {
                    if (tL_messages_stickerSet5 != null && (arrayList2 = tL_messages_stickerSet5.documents) != null) {
                        i2 = arrayList2.size();
                    } else {
                        i2 = 0;
                    }
                    G2 = xo6.G(i2, "AddManyStickersCount", new Object[0]);
                }
                L0(new tnb(this, (byte) 10), G2, l8c.Bi, l8c.xi, l8c.zi);
            } else {
                TLRPC.StickerSet stickerSet8 = tL_messages_stickerSet5.set;
                boolean z6 = stickerSet8.creator;
                if (z6) {
                    if (this.K1) {
                        i = 2131751277;
                    } else {
                        i = 2131751144;
                    }
                    G = xo6.M0(i, null);
                } else if (stickerSet8.masks) {
                    G = xo6.G(tL_messages_stickerSet5.documents.size(), "RemoveManyMasksCount", new Object[0]);
                } else {
                    boolean z7 = stickerSet8.emojis;
                    ArrayList<TLRPC.Document> arrayList5 = tL_messages_stickerSet5.documents;
                    if (z7) {
                        G = xo6.G(arrayList5.size(), "RemoveManyEmojiCount", new Object[0]);
                    } else {
                        G = xo6.G(arrayList5.size(), "RemoveManyStickersCount", new Object[0]);
                    }
                }
                String str2 = G;
                if (z6) {
                    L0(new tnb(this, (byte) 11), str2, l8c.Bi, l8c.xi, l8c.zi);
                } else if (this.L1.set.official) {
                    K0(new tnb(this, (byte) 12), str2, l8c.k7);
                } else {
                    K0(new tnb(this, (byte) 13), str2, l8c.k7);
                }
            }
            this.m1.f();
            return;
        }
        ArrayList arrayList6 = this.Q1;
        if (arrayList6 != null) {
            vj6 vj6Var = this.p1;
            ArrayList arrayList7 = this.R1;
            if (arrayList7 != null) {
                size = arrayList7.size();
            } else {
                size = arrayList6.size();
            }
            vj6Var.setText(xo6.G(size, "Stickers", new Object[0]));
            HashMap hashMap = this.S1;
            if (hashMap != null && !hashMap.isEmpty()) {
                K0(null, xo6.M0(2131748868, null), l8c.k5);
                this.s1.setEnabled(false);
                return;
            }
            tnb tnbVar2 = new tnb(this, (byte) 14);
            ArrayList arrayList8 = this.R1;
            if (arrayList8 != null) {
                size2 = arrayList8.size();
            } else {
                size2 = arrayList6.size();
            }
            K0(tnbVar2, xo6.a0("ImportStickers", null, 2131748881, xo6.G(size2, "Stickers", new Object[0])), l8c.h5);
            this.s1.setEnabled(true);
            return;
        }
        K0(new tnb(this, (byte) 0), xo6.M0(2131751964, null), l8c.h5);
    }

    public final void Q0() {
        if (this.l1.getChildCount() <= 0) {
            M0(this.l1.getPaddingTop());
            return;
        }
        int i = 0;
        View view = null;
        int i2 = -1;
        for (int i3 = 0; i3 < this.l1.getChildCount(); i3++) {
            View childAt = this.l1.getChildAt(i3);
            this.l1.getClass();
            int U = RecyclerView.U(childAt);
            if (i2 == -1 || i2 > U) {
                view = childAt;
                i2 = U;
            }
        }
        if (view != null && view.getTop() >= 0) {
            int top = view.getTop();
            J0(0, false);
            i = top;
        } else {
            J0(0, true);
        }
        J0(1, true);
        if (this.X1 != i) {
            M0(i);
        }
    }

    public final void R0() {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        Point point = cn.q;
        int min = (int) ((Math.min(point.x, point.y) / 2) / cn.p);
        if (this.Q1 != null) {
            this.w1.setText(xo6.M0(2131748867, null));
            n9c.X(this.w1, l8c.k7, this.K0);
            float f = min;
            this.y1.setLayoutParams(mgf.d(min, f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
            this.z1.setLayoutParams(mgf.d(min, f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
            this.w1.setVisibility(0);
            this.x1.setVisibility(0);
        } else if (this.U1 != null && ((tL_messages_stickerSet = this.L1) == null || !tL_messages_stickerSet.set.masks)) {
            this.w1.setText(xo6.M0(2131745142, null));
            float f2 = min;
            this.y1.setLayoutParams(mgf.d(min, f2, 17, 0.0f, 0.0f, 0.0f, 30.0f));
            this.z1.setLayoutParams(mgf.d(min, f2, 17, 0.0f, 0.0f, 0.0f, 30.0f));
            this.w1.setVisibility(0);
            this.x1.setVisibility(0);
        } else {
            this.w1.setText(xo6.M0(2131751964, null));
            this.y1.setLayoutParams(mgf.e(min, min, 17));
            this.z1.setLayoutParams(mgf.e(min, min, 17));
            this.w1.setVisibility(8);
            this.x1.setVisibility(8);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.r4) {
            bea beaVar = this.l1;
            if (beaVar != null) {
                int childCount = beaVar.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    this.l1.getChildAt(i3).invalidate();
                }
            }
        } else if (i == j38.W1) {
            HashMap hashMap = this.S1;
            if (hashMap != null) {
                String str = (String) objArr[0];
                xpa xpaVar = (xpa) hashMap.get(str);
                if (xpaVar != null) {
                    xpaVar.a(this.a, (TLRPC.InputFile) objArr[1], new sta(this, str, xpaVar, (byte) 25));
                }
            }
        } else if (i == j38.X1) {
            HashMap hashMap2 = this.S1;
            if (hashMap2 != null) {
                xpa xpaVar2 = (xpa) hashMap2.remove((String) objArr[0]);
                if (xpaVar2 != null) {
                    I0(xpaVar2);
                }
                if (this.S1.isEmpty()) {
                    P0();
                }
            }
        } else if (i == j38.z0) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
            if (this.O1 != null) {
                x57 e0 = x57.e0(this.a);
                String str2 = this.O1.short_name;
                if (str2 != null) {
                    tL_messages_stickerSet = e0.r0(str2);
                }
                if (tL_messages_stickerSet == null) {
                    tL_messages_stickerSet = e0.q0(this.O1.id);
                }
            }
            if (tL_messages_stickerSet != null && tL_messages_stickerSet != this.L1) {
                this.L1 = tL_messages_stickerSet;
                H0();
            }
            P0();
        }
    }

    @Override
    public void dismiss() {
        super.dismiss();
        this.e2.p(false);
        Runnable runnable = this.l2;
        if (runnable != null) {
            runnable.run();
        }
        if (this.Y1 != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.Y1, true);
            this.Y1 = 0;
        }
        j38.e().n(this, j38.r4);
        if (this.Q1 != null) {
            ArrayList arrayList = this.R1;
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    xpa xpaVar = (xpa) this.R1.get(i);
                    if (!xpaVar.c) {
                        ok4.I(this.a).b(xpaVar.a, false);
                    }
                    if (xpaVar.e) {
                        new File(xpaVar.a).delete();
                    }
                }
            }
            j38.f(this.a).n(this, j38.W1);
            j38.f(this.a).n(this, j38.X1);
        }
        j38.f(this.a).n(this, j38.z0);
        j38.e().k(j38.m1, 4);
    }

    @Override
    public final void l0() {
        super.l0();
        N0(false);
        try {
            int u0 = l8c.u0(l8c.b5, this.K0);
            if (this.t0 != null && u0 != this.o2) {
                this.o2 = u0;
                o0(u0);
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void m(Runnable runnable) {
        this.l2 = runnable;
    }

    @Override
    public final void onBackPressed() {
        if (p13.e().E) {
            p13.e().c();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void onStart() {
        super.onStart();
        w51.a((FrameLayout) this.b, new k00(this, (byte) 23));
    }

    @Override
    public final void onStop() {
        super.onStop();
        w51.h((FrameLayout) this.b);
    }

    @Override
    public final void show() {
        super.show();
        j38.e().k(j38.l1, 4);
    }

    @Override
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.A8));
        hashSet.add(Integer.valueOf(l8c.C5));
        hashSet.add(Integer.valueOf(l8c.z8));
        hashSet.add(Integer.valueOf(l8c.y8));
        hashSet.add(Integer.valueOf(l8c.sj));
        hashSet.add(Integer.valueOf(l8c.f5));
    }

    public final void z0() {
        if (this.L1 != null) {
            TLRPC.TL_messages_stickerSet x0 = pq7.v1(this.a).x0(this.L1);
            this.L1 = x0;
            if (x0 == null) {
                dismiss();
            }
        }
    }

    public iob(Context context, String str, ArrayList arrayList, ArrayList arrayList2) {
        super(1, (h8c) null, context, false);
        this.B1 = new AnimatorSet[2];
        this.C1 = new View[2];
        this.c2 = true;
        this.e2 = new fr((byte) 9);
        this.f2 = new xnb(this);
        E();
        this.G1 = (Activity) context;
        this.Q1 = arrayList;
        this.T1 = str;
        Utilities.e.b(new sta(this, arrayList, arrayList2, (byte) 23));
        F0(context);
    }

    public iob(Context context, e eVar, TLRPC.InputStickerSet inputStickerSet, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, fob fobVar, h8c h8cVar) {
        super(1, h8cVar, context, false);
        this.B1 = new AnimatorSet[2];
        this.C1 = new View[2];
        this.c2 = true;
        this.e2 = new fr((byte) 9);
        this.f2 = new xnb(this);
        E();
        this.U1 = fobVar;
        this.O1 = inputStickerSet;
        this.L1 = tL_messages_stickerSet;
        this.E1 = eVar;
        H0();
        F0(context);
    }
}
