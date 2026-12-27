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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
public class bob extends d01 implements a38 {
    public ig9 A1;
    public final AnimatorSet[] B1;
    public final View[] C1;
    public af6 D1;
    public final e E1;
    public p52 F1;
    public final Activity G1;
    public int H1;
    public int I1;
    public boolean J1;
    public boolean K1;
    public TLRPC.TL_messages_stickerSet L1;
    public TLRPC.Document M1;
    public ppa N1;
    public TLRPC.InputStickerSet O1;
    public ArrayList P1;
    public final ArrayList Q1;
    public ArrayList R1;
    public HashMap S1;
    public final String T1;
    public final ynb U1;
    public znb V1;
    public kp5 W1;
    public int X1;
    public int Y1;
    public boolean Z1;
    public boolean a2;
    public boolean b2;
    public boolean c2;
    public int d2;
    public final dr e2;
    public final qnb f2;
    public kta g2;
    public String h2;
    public int i2;
    public boolean j2;
    public Pattern k1;
    public String k2;
    public tda l1;
    public Runnable l2;
    public xnb m1;
    public ArrayList m2;
    public e76 n1;
    public int n2;
    public TLRPC.Document o1;
    public int o2;
    public pj6 p1;
    public t7 q1;
    public c8 r1;
    public ip s1;
    public n19 t1;
    public FrameLayout u1;
    public FrameLayout v1;
    public TextView w1;
    public View x1;
    public vg0 y1;
    public TextView z1;

    public bob(Context context, Object obj, TLObject tLObject, krd krdVar) {
        super(1, krdVar, context, false);
        this.B1 = new AnimatorSet[2];
        this.C1 = new View[2];
        this.c2 = true;
        this.e2 = new dr((byte) 9);
        this.f2 = new qnb(this);
        this.K0 = krdVar;
        D();
        this.G1 = (Activity) context;
        ?? tLMethod = new TLMethod();
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.Photo photo = (TLRPC.Photo) tLObject;
            ?? tLObject2 = new TLObject();
            TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
            tLObject2.id = tL_inputPhoto;
            tL_inputPhoto.id = photo.id;
            tL_inputPhoto.access_hash = photo.access_hash;
            byte[] bArr = photo.file_reference;
            tL_inputPhoto.file_reference = bArr;
            if (bArr == null) {
                tL_inputPhoto.file_reference = new byte[0];
            }
            tLMethod.media = tLObject2;
        } else if (tLObject instanceof TLRPC.Document) {
            TLRPC.Document document = (TLRPC.Document) tLObject;
            ?? tLObject3 = new TLObject();
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tLObject3.id = tL_inputDocument;
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            byte[] bArr2 = document.file_reference;
            tL_inputDocument.file_reference = bArr2;
            if (bArr2 == null) {
                tL_inputDocument.file_reference = new byte[0];
            }
            tLMethod.media = tLObject3;
        }
        xr8 xr8Var = (xr8) this;
        this.Y1 = ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new rw0(xr8Var, obj, (Object) tLMethod, new x3b(xr8Var, tLMethod, (byte) 11), (byte) 25));
        F0(context);
    }

    public static void C0(e eVar, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, TLRPC.Document document) {
        rx1 rx1Var;
        boolean z;
        TLRPC.StickerSet stickerSet;
        if (eVar != null) {
            if (eVar instanceof rx1) {
                rx1Var = (rx1) eVar;
            } else {
                rx1Var = null;
            }
            if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null && stickerSet.creator) {
                z = true;
            } else {
                z = false;
            }
            if (document != null && document.mime_type.equals("image/webp")) {
                ArrayList arrayList = new ArrayList();
                hk4.I(mfe.w0);
                File M = hk4.M(document, null, true, true);
                if (M != null && M.exists()) {
                    an.i3(new hoa(M, arrayList, eVar, rx1Var, document, z, tL_messages_stickerSet), 300L);
                    return;
                }
                return;
            }
            an.i3(new io7(eVar, (Object) tL_messages_stickerSet, (Object) document, (Object) rx1Var, z, (byte) 22), 300L);
        }
    }

    public final void A0(TextView textView, String str, boolean z) {
        if (z) {
            textView.setText(qo6.M0(2131748877, null));
            qsd.X(textView, ord.q6, this.K0);
            this.j2 = true;
            this.h2 = str;
            return;
        }
        kta ktaVar = this.g2;
        if (ktaVar != null) {
            an.r(ktaVar);
            this.g2 = null;
            this.h2 = null;
            if (this.i2 != 0) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.i2, true);
            }
        }
        if (TextUtils.isEmpty(str)) {
            textView.setText(qo6.M0(2131748879, null));
            qsd.X(textView, ord.k5, this.K0);
            return;
        }
        this.j2 = false;
        if (str != null) {
            if (!str.startsWith("_") && !str.endsWith("_")) {
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    char charAt = str.charAt(i);
                    if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        textView.setText(qo6.M0(2131748879, null));
                        qsd.X(textView, ord.j7, this.K0);
                        return;
                    }
                }
            } else {
                textView.setText(qo6.M0(2131748875, null));
                qsd.X(textView, ord.j7, this.K0);
                return;
            }
        }
        if (str != null && str.length() >= 5) {
            if (str.length() > 32) {
                textView.setText(qo6.M0(2131748874, null));
                qsd.X(textView, ord.j7, this.K0);
                return;
            }
            textView.setText(qo6.M0(2131748876, null));
            qsd.X(textView, ord.z6, this.K0);
            this.h2 = str;
            kta ktaVar2 = new kta(this, str, textView, (byte) 27);
            this.g2 = ktaVar2;
            an.i3(ktaVar2, 300L);
            return;
        }
        textView.setText(qo6.M0(2131748873, null));
        qsd.X(textView, ord.j7, this.K0);
    }

    public final void B0() {
        if (!this.K1) {
            return;
        }
        this.n1.h(null);
        this.K1 = false;
        this.e2.p(true);
        an.e0(this.l1, new wo0((byte) 27));
        this.q1.postDelayed(new onb(this, (byte) 0), 200L);
        this.s1.c(qo6.M0(2131751144, null), true, true);
    }

    public final void D0() {
        if (this.K1) {
            return;
        }
        this.n1.h(this.l1);
        this.K1 = true;
        dr drVar = this.e2;
        char c = 0;
        drVar.p(false);
        float f = 0.0f;
        Float valueOf = Float.valueOf(0.0f);
        ArrayList arrayList = (ArrayList) drVar.d;
        if (arrayList.isEmpty()) {
            for (int i = 0; i < 6; i++) {
                arrayList.add(valueOf);
                ((ArrayList) drVar.e).add(valueOf);
                ((ArrayList) drVar.f).add(valueOf);
            }
        }
        int i2 = 0;
        for (int i3 = 6; i2 < i3; i3 = 6) {
            long nextFloat = Utilities.b.nextFloat() * 300.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, -2.0f, 0.0f, 2.0f, 0.0f);
            ofFloat.addUpdateListener(new aob(drVar, i2, (byte) 3));
            ofFloat.setRepeatCount(-1);
            ofFloat.setRepeatMode(1);
            ofFloat.setInterpolator(new LinearInterpolator());
            ofFloat.setCurrentPlayTime(nextFloat);
            ofFloat.setDuration(300L);
            ofFloat.start();
            float M = an.M(0.5f);
            char c2 = c;
            float f2 = f;
            float[] fArr = new float[5];
            fArr[c2] = f2;
            fArr[1] = M;
            fArr[2] = f2;
            fArr[3] = -M;
            fArr[4] = f2;
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(fArr);
            ofFloat2.addUpdateListener(new aob(drVar, i2, (byte) 4));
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
            ofFloat3.addUpdateListener(new aob(drVar, i2, (byte) 5));
            ofFloat3.setRepeatCount(-1);
            ofFloat3.setRepeatMode(1);
            ofFloat3.setInterpolator(new LinearInterpolator());
            ofFloat3.setCurrentPlayTime(nextFloat);
            ofFloat3.setDuration(300L);
            ofFloat3.start();
            ((ArrayList) drVar.a).add(ofFloat);
            ((ArrayList) drVar.b).add(ofFloat2);
            ((ArrayList) drVar.c).add(ofFloat3);
            i2++;
            c = c2;
            f = f2;
        }
        an.e0(this.l1, new wo0((byte) 28));
        this.q1.postDelayed(new onb(this, (byte) 1), 200L);
        this.s1.c(qo6.M0(2131751277, null), true, true);
    }

    public final void E0() {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.v1, View.ALPHA, 0.0f));
        animatorSet.setDuration(200L);
        animatorSet.addListener(new wcb(this, (byte) 4));
        animatorSet.start();
    }

    public final void F0(Context context) {
        int i;
        tnb tnbVar = new tnb(this, context);
        this.b = tnbVar;
        tnbVar.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.setPadding(i2, 0, i2, 0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, an.i1(), 51);
        layoutParams.topMargin = an.M(48.0f);
        View view = new View(context);
        View[] viewArr = this.C1;
        viewArr[0] = view;
        int i3 = ord.P5;
        qsd.h(i3, this.K0, view);
        viewArr[0].setAlpha(0.0f);
        viewArr[0].setVisibility(4);
        viewArr[0].setTag(1);
        this.b.addView(viewArr[0], layoutParams);
        tda tdaVar = new tda((byte) 6, context, this);
        this.l1 = tdaVar;
        tdaVar.setTag(14);
        tda tdaVar2 = this.l1;
        getContext();
        p52 p52Var = new p52(this);
        this.F1 = p52Var;
        tdaVar2.setLayoutManager(p52Var);
        this.F1.O = new rt0(this, (byte) 19);
        this.n1 = new e76(new unb(this));
        tda tdaVar3 = this.l1;
        xnb xnbVar = new xnb(this, context);
        this.m1 = xnbVar;
        tdaVar3.setAdapter(xnbVar);
        this.l1.setVerticalScrollBarEnabled(false);
        this.l1.i(new rm3((byte) 14));
        this.l1.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
        this.l1.setClipToPadding(false);
        this.l1.setEnabled(true);
        qsd.H(this.l1, ord.u5, this.K0);
        this.l1.setOnTouchListener(new c7(this, (byte) 15));
        this.l1.setOnScrollListener(new ncb(this, (byte) 4));
        ig9 ig9Var = new ig9(this, (byte) 19);
        this.A1 = ig9Var;
        this.l1.setOnItemClickListener(ig9Var);
        this.b.addView(this.l1, tzg.d(-1, -1.0f, 51, 0.0f, 48.0f, 0.0f, 48.0f));
        af6 af6Var = new af6((byte) 29, context, this);
        this.D1 = af6Var;
        this.b.addView(af6Var, tzg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.l1.setEmptyView(this.D1);
        this.D1.setOnTouchListener(new q72((byte) 22));
        pj6 pj6Var = new pj6(context, null);
        this.p1 = pj6Var;
        pj6Var.setLines(1);
        this.p1.setSingleLine(true);
        qsd.X(this.p1, ord.d5, this.K0);
        this.p1.setTextSize(1, 20.0f);
        qsd.G(this.p1, ord.e5, this.K0);
        this.p1.setEllipsize(TextUtils.TruncateAt.END);
        this.p1.setPadding(an.M(18.0f), an.M(6.0f), an.M(18.0f), an.M(6.0f));
        this.p1.setGravity(16);
        this.p1.setTypeface(an.o());
        this.b.addView(this.p1, tzg.d(-1, 50.0f, 51, 0.0f, 0.0f, 40.0f, 0.0f));
        t7 t7Var = new t7(context, null, 0, ord.u0(ord.sj, this.K0), false, this.K0);
        this.q1 = t7Var;
        t7Var.setLongClickEnabled(false);
        this.q1.setSubMenuOpenSide(2);
        this.q1.setIcon(2131231253);
        t7 t7Var2 = this.q1;
        int i4 = ord.wj;
        qsd.R(t7Var2, ord.d0(ord.u0(i4, this.K0), 1, -1), null, qsd.M(i4), this.K0);
        this.b.addView(this.q1, tzg.d(40, 40.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
        this.q1.e(1, 2131232378, qo6.M0(2131744299, null));
        this.q1.e(2, 2131232218, qo6.M0(2131751685, null));
        this.q1.setOnClickListener(new mnb(this, (byte) 1));
        this.q1.setDelegate(new nnb(this));
        this.q1.setContentDescription(qo6.M0(2131754834, null));
        t7 t7Var3 = this.q1;
        if (this.O1 != null) {
            i = 0;
        } else {
            i = 8;
        }
        t7Var3.setVisibility(i);
        this.D1.addView(new RadialProgressView(context, null), tzg.e(-2, -2, 17));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, an.i1(), 83);
        layoutParams2.bottomMargin = an.M(48.0f);
        View view2 = new View(context);
        viewArr[1] = view2;
        qsd.h(i3, this.K0, view2);
        this.b.addView(viewArr[1], layoutParams2);
        ip ipVar = new ip(context, false, false, false);
        this.s1 = ipVar;
        int i5 = ord.b5;
        int u0 = ord.u0(i5, this.K0);
        int i6 = ord.c6;
        e4a e0 = ord.e0(u0, ord.u0(i6, this.K0));
        msd M = qsd.M(i5);
        msd M2 = qsd.M(i6);
        krd krdVar = this.K0;
        ipVar.setBackground(e0);
        qsd.j(ipVar, e0, M, M2, krdVar);
        ip ipVar2 = this.s1;
        int i7 = ord.h5;
        this.d2 = i7;
        qsd.U(ipVar2, i7, this.K0);
        this.s1.setTextSize(an.M(14.0f));
        this.s1.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
        this.s1.setTypeface(an.o());
        this.s1.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(context);
        this.u1 = frameLayout;
        frameLayout.addView(this.s1, tzg.c(48.0f, -1));
        this.b.addView(this.u1, tzg.e(-1, -2, 83));
        n19 n19Var = new n19(an.M(24.0f), this.K0, context, false);
        this.t1 = n19Var;
        n19Var.setIcon(2131624327);
        this.t1.setVisibility(4);
        this.b.addView(this.t1, tzg.d(-1, 48.0f, 87, 8.0f, 0.0f, 8.0f, 8.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.v1 = frameLayout2;
        frameLayout2.setVisibility(8);
        this.v1.setSoundEffectsEnabled(false);
        this.b.addView(this.v1, tzg.c(-1.0f, -1));
        this.v1.setOnClickListener(new mnb(this, (byte) 2));
        vg0 vg0Var = new vg0(context);
        this.y1 = vg0Var;
        vg0Var.setAspectFit(true);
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
        qsd.X(this.w1, i7, this.K0);
        qsd.R(this.w1, ord.e0(ord.u0(i5, this.K0), ord.u0(i6, this.K0)), qsd.M(i5), qsd.M(i6), this.K0);
        this.w1.setGravity(17);
        this.w1.setPadding(an.M(29.0f), 0, an.M(29.0f), 0);
        this.w1.setTypeface(an.o());
        this.v1.addView(this.w1, tzg.e(-1, 48, 83));
        this.w1.setOnClickListener(new mnb(this, (byte) 3));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, an.i1(), 83);
        layoutParams3.bottomMargin = an.M(48.0f);
        View view3 = new View(context);
        this.x1 = view3;
        qsd.h(i3, this.K0, view3);
        this.v1.addView(this.x1, layoutParams3);
        e38.e().b(this, e38.r4);
        if (this.Q1 != null) {
            e38.f(this.a).b(this, e38.W1);
            e38.f(this.a).b(this, e38.X1);
        }
        e38.f(this.a).b(this, e38.z0);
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
            q57 e0 = q57.e0(this.a);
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
                ?? tLMethod = new TLMethod();
                tLMethod.stickerset = this.O1;
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new x3b(this, e0, (byte) 10));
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

    public final void I0(ppa ppaVar) {
        int indexOf = this.R1.indexOf(ppaVar);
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
            ip ipVar = this.s1;
            this.d2 = i;
            qsd.U(ipVar, i, this.K0);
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
            ip ipVar2 = this.s1;
            int M = an.M(24.0f);
            int u0 = ord.u0(i2, this.K0);
            int u02 = ord.u0(i3, this.K0);
            qsd.R(ipVar2, ord.h0(M, M, M, M, u0, u02, u02), qsd.M(i2), qsd.M(i3), this.K0);
            qsd.h(ord.b5, this.K0, this.u1);
            int M2 = an.M(8.0f);
            marginLayoutParams.bottomMargin = M2;
            marginLayoutParams.rightMargin = M2;
            marginLayoutParams.topMargin = M2;
            marginLayoutParams.leftMargin = M2;
            int M3 = an.M(64.0f);
            marginLayoutParams2.bottomMargin = M3;
            marginLayoutParams3.bottomMargin = M3;
            marginLayoutParams4.bottomMargin = M3;
            if (this.s1.getAlpha() < 1.0f) {
                g19.u(this.s1.animate().alpha(1.0f), d93.h, 240L);
            }
        } else {
            ip ipVar3 = this.s1;
            int i4 = ord.b5;
            int u03 = ord.u0(i4, this.K0);
            int i5 = ord.k7;
            qsd.R(ipVar3, ord.e0(u03, ord.q1(0.1f, ord.u0(i5, this.K0))), qsd.M(i4), qsd.K(0.1f, i5), this.K0);
            this.u1.setBackgroundColor(0);
            marginLayoutParams.bottomMargin = 0;
            marginLayoutParams.rightMargin = 0;
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.leftMargin = 0;
            int M4 = an.M(48.0f);
            marginLayoutParams2.bottomMargin = M4;
            marginLayoutParams3.bottomMargin = M4;
            marginLayoutParams4.bottomMargin = M4;
            if (this.s1.getAlpha() < 1.0f) {
                g19.u(this.s1.animate().alpha(1.0f), d93.h, 240L);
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

    @Override
    public final ArrayList N() {
        ArrayList arrayList = new ArrayList();
        k30 k30Var = new k30(this, (byte) 20);
        ViewGroup viewGroup = this.b;
        Drawable[] drawableArr = {this.t0};
        int i = ord.b5;
        arrayList.add(new ssd(viewGroup, 0, (Class[]) null, (Paint) null, drawableArr, (rsd) null, i));
        arrayList.add(new ssd(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.rj));
        if (this.m1.r.P1 != null) {
            pg4.a(arrayList, k30Var);
        }
        arrayList.add(new ssd(this.q1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.wj));
        arrayList.add(new ssd(this.s1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        ip ipVar = this.s1;
        int i2 = ord.c6;
        arrayList.add(new ssd(ipVar, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i2));
        arrayList.add(new ssd(this.s1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, this.d2));
        arrayList.add(new ssd(this.w1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.w1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i2));
        return arrayList;
    }

    public final void N0(boolean z) {
        this.m1.getClass();
        this.p1.setHighlightColor(ord.u0(ord.f5, this.K0));
        this.v1.setBackgroundColor(ord.u0(ord.b5, this.K0) & (-536870913));
        this.q1.setIconColor(ord.u0(ord.sj, this.K0));
        this.q1.O(ord.u0(ord.y8, this.K0), false);
        this.q1.O(ord.u0(ord.z8, this.K0), true);
        this.q1.setPopupItemsSelectorColor(ord.u0(ord.C5, this.K0));
        this.q1.I(ord.u0(ord.A8, this.K0));
        if (this.r1 != null) {
            int u0 = ord.u0(ord.k7, this.K0);
            this.r1.d(u0, u0);
            this.r1.setSelectorColor(ord.q1(0.1f, u0));
            if (this.r1.getRightIcon() != null && u0 != this.n2) {
                this.n2 = u0;
                this.r1.getRightIcon().setColorFilter(u0);
            }
        }
        if (z) {
            if (ord.g1() && this.m2 == null) {
                ArrayList N = N();
                this.m2 = N;
                int size = N.size();
                for (int i = 0; i < size; i++) {
                    ((ssd) this.m2.get(i)).g = null;
                }
            }
            int size2 = this.m2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                ssd ssdVar = (ssd) this.m2.get(i2);
                ssdVar.e(ord.u0(ssdVar.e, this.K0), false, false);
            }
        }
        if (!ord.g1() && this.m2 != null) {
            this.m2 = null;
        }
    }

    public final void O0() {
        if (this.b != null && !mfe.h(this.a).p()) {
            vh7.g4(this.L1);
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
            CharSequence m = p24.m(this.L1.set.title, this.p1.getPaint().getFontMetricsInt(), false, null, 0);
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
                    spannableStringBuilder.setSpan(new pk((byte) 4, this, m.subSequence(start + 1, end).toString()), start, end, 0);
                }
                if (spannableStringBuilder != null) {
                    m = spannableStringBuilder;
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
            this.p1.setText(m);
            if (G0()) {
                int measuredWidth = this.l1.getMeasuredWidth();
                if (measuredWidth == 0) {
                    measuredWidth = an.q.x;
                }
                xnb xnbVar = this.m1;
                if (an.S1()) {
                    f = 60.0f;
                } else {
                    f = 45.0f;
                }
                xnbVar.d = Math.max(1, measuredWidth / an.M(f));
            } else {
                this.m1.d = 5;
            }
            this.F1.x1(this.m1.d);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = this.L1;
            int i8 = -1;
            if (tL_messages_stickerSet2 != null && (stickerSet7 = tL_messages_stickerSet2.set) != null && stickerSet7.emojis && !mfe.h(this.a).p() && this.W1 == null) {
                if (this.L1.documents != null) {
                    for (int i9 = 0; i9 < this.L1.documents.size(); i9++) {
                        if (!vh7.y3(this.L1.documents.get(i9))) {
                            this.t1.setVisibility(0);
                            this.s1.setBackground(null);
                            K0(null, null, -1);
                            this.t1.b(qo6.M0(2131743314, null), new mnb(this, (byte) 8), false);
                            return;
                        }
                    }
                }
            } else {
                this.t1.setVisibility(4);
            }
            q57 e0 = q57.e0(this.a);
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
            kp5 kp5Var = this.W1;
            if (kp5Var != null) {
                mnb mnbVar = new mnb(this, (byte) 9);
                boolean z3 = kp5Var.c.R;
                boolean z4 = kp5Var.a;
                if (z3) {
                    if (z4) {
                        i6 = 2131745874;
                    } else {
                        i6 = 2131745100;
                    }
                    M0 = qo6.M0(i6, null);
                } else {
                    if (z4) {
                        i3 = 2131745873;
                    } else {
                        i3 = 2131745099;
                    }
                    M0 = qo6.M0(i3, null);
                }
                String str = M0;
                boolean z5 = this.W1.a;
                if (z5) {
                    i4 = ord.k7;
                } else {
                    i4 = ord.Bi;
                }
                if (!z5) {
                    i5 = ord.xi;
                } else {
                    i5 = -1;
                }
                if (!z5) {
                    i8 = ord.zi;
                }
                L0(mnbVar, str, i4, i5, i8);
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
                    G2 = qo6.G(size4, "AddManyMasksCount", new Object[0]);
                } else if (tL_messages_stickerSet5 != null && (stickerSet2 = tL_messages_stickerSet5.set) != null && stickerSet2.emojis) {
                    ArrayList<TLRPC.Document> arrayList4 = tL_messages_stickerSet5.documents;
                    if (arrayList4 == null) {
                        size3 = 0;
                    } else {
                        size3 = arrayList4.size();
                    }
                    G2 = qo6.G(size3, "AddManyEmojiCount", new Object[0]);
                } else {
                    if (tL_messages_stickerSet5 != null && (arrayList2 = tL_messages_stickerSet5.documents) != null) {
                        i2 = arrayList2.size();
                    } else {
                        i2 = 0;
                    }
                    G2 = qo6.G(i2, "AddManyStickersCount", new Object[0]);
                }
                L0(new mnb(this, (byte) 10), G2, ord.Bi, ord.xi, ord.zi);
            } else {
                TLRPC.StickerSet stickerSet8 = tL_messages_stickerSet5.set;
                boolean z6 = stickerSet8.creator;
                if (z6) {
                    if (this.K1) {
                        i = 2131751277;
                    } else {
                        i = 2131751144;
                    }
                    G = qo6.M0(i, null);
                } else if (stickerSet8.masks) {
                    G = qo6.G(tL_messages_stickerSet5.documents.size(), "RemoveManyMasksCount", new Object[0]);
                } else {
                    boolean z7 = stickerSet8.emojis;
                    ArrayList<TLRPC.Document> arrayList5 = tL_messages_stickerSet5.documents;
                    if (z7) {
                        G = qo6.G(arrayList5.size(), "RemoveManyEmojiCount", new Object[0]);
                    } else {
                        G = qo6.G(arrayList5.size(), "RemoveManyStickersCount", new Object[0]);
                    }
                }
                String str2 = G;
                if (z6) {
                    L0(new mnb(this, (byte) 11), str2, ord.Bi, ord.xi, ord.zi);
                } else if (this.L1.set.official) {
                    K0(new mnb(this, (byte) 12), str2, ord.k7);
                } else {
                    K0(new mnb(this, (byte) 13), str2, ord.k7);
                }
            }
            this.m1.f();
            return;
        }
        ArrayList arrayList6 = this.Q1;
        if (arrayList6 != null) {
            pj6 pj6Var = this.p1;
            ArrayList arrayList7 = this.R1;
            if (arrayList7 != null) {
                size = arrayList7.size();
            } else {
                size = arrayList6.size();
            }
            pj6Var.setText(qo6.G(size, "Stickers", new Object[0]));
            HashMap hashMap = this.S1;
            if (hashMap != null && !hashMap.isEmpty()) {
                K0(null, qo6.M0(2131748871, null), ord.k5);
                this.s1.setEnabled(false);
                return;
            }
            mnb mnbVar2 = new mnb(this, (byte) 14);
            ArrayList arrayList8 = this.R1;
            if (arrayList8 != null) {
                size2 = arrayList8.size();
            } else {
                size2 = arrayList6.size();
            }
            K0(mnbVar2, qo6.a0("ImportStickers", null, 2131748884, qo6.G(size2, "Stickers", new Object[0])), ord.h5);
            this.s1.setEnabled(true);
            return;
        }
        K0(new mnb(this, (byte) 0), qo6.M0(2131751964, null), ord.h5);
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
        Point point = an.q;
        int min = (int) ((Math.min(point.x, point.y) / 2) / an.p);
        if (this.Q1 != null) {
            this.w1.setText(qo6.M0(2131748870, null));
            qsd.X(this.w1, ord.k7, this.K0);
            float f = min;
            this.y1.setLayoutParams(tzg.d(min, f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
            this.z1.setLayoutParams(tzg.d(min, f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
            this.w1.setVisibility(0);
            this.x1.setVisibility(0);
        } else if (this.U1 != null && ((tL_messages_stickerSet = this.L1) == null || !tL_messages_stickerSet.set.masks)) {
            this.w1.setText(qo6.M0(2131745145, null));
            float f2 = min;
            this.y1.setLayoutParams(tzg.d(min, f2, 17, 0.0f, 0.0f, 0.0f, 30.0f));
            this.z1.setLayoutParams(tzg.d(min, f2, 17, 0.0f, 0.0f, 0.0f, 30.0f));
            this.w1.setVisibility(0);
            this.x1.setVisibility(0);
        } else {
            this.w1.setText(qo6.M0(2131751964, null));
            this.y1.setLayoutParams(tzg.e(min, min, 17));
            this.z1.setLayoutParams(tzg.e(min, min, 17));
            this.w1.setVisibility(8);
            this.x1.setVisibility(8);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.r4) {
            tda tdaVar = this.l1;
            if (tdaVar != null) {
                int childCount = tdaVar.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    this.l1.getChildAt(i3).invalidate();
                }
            }
        } else if (i == e38.W1) {
            HashMap hashMap = this.S1;
            if (hashMap != null) {
                String str = (String) objArr[0];
                ppa ppaVar = (ppa) hashMap.get(str);
                if (ppaVar != null) {
                    ppaVar.a(this.a, (TLRPC.InputFile) objArr[1], new kta(this, str, ppaVar, (byte) 25));
                }
            }
        } else if (i == e38.X1) {
            HashMap hashMap2 = this.S1;
            if (hashMap2 != null) {
                ppa ppaVar2 = (ppa) hashMap2.remove((String) objArr[0]);
                if (ppaVar2 != null) {
                    I0(ppaVar2);
                }
                if (this.S1.isEmpty()) {
                    P0();
                }
            }
        } else if (i == e38.z0) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
            if (this.O1 != null) {
                q57 e0 = q57.e0(this.a);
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
        e38.e().n(this, e38.r4);
        if (this.Q1 != null) {
            ArrayList arrayList = this.R1;
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ppa ppaVar = (ppa) this.R1.get(i);
                    if (!ppaVar.c) {
                        hk4.I(this.a).b(ppaVar.a, false);
                    }
                    if (ppaVar.e) {
                        new File(ppaVar.a).delete();
                    }
                }
            }
            e38.f(this.a).n(this, e38.W1);
            e38.f(this.a).n(this, e38.X1);
        }
        e38.f(this.a).n(this, e38.z0);
        e38.e().k(e38.m1, 4);
    }

    @Override
    public final void m(Runnable runnable) {
        this.l2 = runnable;
    }

    @Override
    public final void m0() {
        super.m0();
        N0(false);
        try {
            int u0 = ord.u0(ord.b5, this.K0);
            if (this.t0 != null && u0 != this.o2) {
                this.o2 = u0;
                p0(u0);
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        if (h13.e().E) {
            h13.e().c();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void onStart() {
        super.onStart();
        q51.a((FrameLayout) this.b, new i00(this, (byte) 23));
    }

    @Override
    public final void onStop() {
        super.onStop();
        q51.h((FrameLayout) this.b);
    }

    @Override
    public final void show() {
        super.show();
        e38.e().k(e38.l1, 4);
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.A8));
        hashSet.add(Integer.valueOf(ord.C5));
        hashSet.add(Integer.valueOf(ord.z8));
        hashSet.add(Integer.valueOf(ord.y8));
        hashSet.add(Integer.valueOf(ord.sj));
        hashSet.add(Integer.valueOf(ord.f5));
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final void z0() {
        if (this.L1 != null) {
            TLRPC.TL_messages_stickerSet y0 = kq7.w1(this.a).y0(this.L1);
            this.L1 = y0;
            if (y0 == null) {
                dismiss();
            }
        }
    }

    public bob(Context context, String str, ArrayList arrayList, ArrayList arrayList2) {
        super(1, (krd) null, context, false);
        this.B1 = new AnimatorSet[2];
        this.C1 = new View[2];
        this.c2 = true;
        this.e2 = new dr((byte) 9);
        this.f2 = new qnb(this);
        D();
        this.G1 = (Activity) context;
        this.Q1 = arrayList;
        this.T1 = str;
        Utilities.e.b(new kta(this, arrayList, arrayList2, (byte) 23));
        F0(context);
    }

    public bob(Context context, e eVar, TLRPC.InputStickerSet inputStickerSet, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, ynb ynbVar, krd krdVar) {
        super(1, krdVar, context, false);
        this.B1 = new AnimatorSet[2];
        this.C1 = new View[2];
        this.c2 = true;
        this.e2 = new dr((byte) 9);
        this.f2 = new qnb(this);
        D();
        this.U1 = ynbVar;
        this.O1 = inputStickerSet;
        this.L1 = tL_messages_stickerSet;
        this.E1 = eVar;
        H0();
        F0(context);
    }
}
