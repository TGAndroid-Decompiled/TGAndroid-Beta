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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
public class lmb extends jz0 implements r18 {
    public fj9 A1;
    public final AnimatorSet[] B1;
    public final View[] C1;
    public ylb D1;
    public final e E1;
    public z42 F1;
    public final Activity G1;
    public int H1;
    public int I1;
    public boolean J1;
    public boolean K1;
    public TLRPC.TL_messages_stickerSet L1;
    public TLRPC.Document M1;
    public goa N1;
    public TLRPC.InputStickerSet O1;
    public ArrayList P1;
    public final ArrayList Q1;
    public ArrayList R1;
    public HashMap S1;
    public final String T1;
    public final imb U1;
    public jmb V1;
    public mo5 W1;
    public int X1;
    public int Y1;
    public boolean Z1;
    public boolean a2;
    public boolean b2;
    public boolean c2;
    public int d2;
    public final fq e2;
    public final amb f2;
    public eza g2;
    public String h2;
    public int i2;
    public boolean j2;
    public Pattern k1;
    public String k2;
    public mca l1;
    public Runnable l2;
    public hmb m1;
    public ArrayList m2;
    public e66 n1;
    public int n2;
    public TLRPC.Document o1;
    public int o2;
    public mi6 p1;
    public t7 q1;
    public c8 r1;
    public ko s1;
    public d09 t1;
    public FrameLayout u1;
    public FrameLayout v1;
    public TextView w1;
    public View x1;
    public xf0 y1;
    public TextView z1;

    public lmb(Context context, Object obj, TLObject tLObject, f6c f6cVar) {
        super(1, f6cVar, context, false);
        this.B1 = new AnimatorSet[2];
        this.C1 = new View[2];
        this.c2 = true;
        this.e2 = new fq((byte) 8);
        this.f2 = new amb(this);
        this.K0 = f6cVar;
        D();
        this.G1 = (Activity) context;
        TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = new TLRPC.TL_messages_getAttachedStickers();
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
            tL_messages_getAttachedStickers.media = tL_inputStickeredMediaPhoto;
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
            tL_messages_getAttachedStickers.media = tL_inputStickeredMediaDocument;
        }
        oq8 oq8Var = (oq8) this;
        this.Y1 = ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getAttachedStickers, new xv0(oq8Var, obj, tL_messages_getAttachedStickers, new x9b(oq8Var, tL_messages_getAttachedStickers, (byte) 7), (byte) 26));
        E0(context);
    }

    public static void B0(e eVar, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, TLRPC.Document document) {
        zw1 zw1Var;
        boolean z;
        TLRPC.StickerSet stickerSet;
        if (eVar != null) {
            if (eVar instanceof zw1) {
                zw1Var = (zw1) eVar;
            } else {
                zw1Var = null;
            }
            if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null && stickerSet.creator) {
                z = true;
            } else {
                z = false;
            }
            if (document != null && document.mime_type.equals("image/webp")) {
                ArrayList arrayList = new ArrayList();
                kj4.H(ztc.w0);
                File L = kj4.L(document, null, true, true);
                if (L != null && L.exists()) {
                    cm.g3(new zma(L, arrayList, eVar, zw1Var, document, z, tL_messages_stickerSet), 300L);
                    return;
                }
                return;
            }
            cm.g3(new bn7(eVar, (Object) tL_messages_stickerSet, (Object) document, (Object) zw1Var, z, (byte) 21), 300L);
        }
    }

    public final void A0() {
        if (!this.K1) {
            return;
        }
        this.n1.h(null);
        this.K1 = false;
        this.e2.p(true);
        cm.e0(this.l1, new ao0((byte) 27));
        this.q1.postDelayed(new xlb(this, (byte) 0), 200L);
        this.s1.c(on6.M0(2131751180, null), true, true);
    }

    public final void C0() {
        if (this.K1) {
            return;
        }
        this.n1.h(this.l1);
        this.K1 = true;
        fq fqVar = this.e2;
        char c = 0;
        fqVar.p(false);
        float f = 0.0f;
        Float valueOf = Float.valueOf(0.0f);
        ArrayList arrayList = (ArrayList) fqVar.d;
        if (arrayList.isEmpty()) {
            for (int i = 0; i < 6; i++) {
                arrayList.add(valueOf);
                ((ArrayList) fqVar.e).add(valueOf);
                ((ArrayList) fqVar.f).add(valueOf);
            }
        }
        int i2 = 0;
        for (int i3 = 6; i2 < i3; i3 = 6) {
            long nextFloat = Utilities.b.nextFloat() * 300.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, -2.0f, 0.0f, 2.0f, 0.0f);
            ofFloat.addUpdateListener(new kmb(fqVar, i2, (byte) 3));
            ofFloat.setRepeatCount(-1);
            ofFloat.setRepeatMode(1);
            ofFloat.setInterpolator(new LinearInterpolator());
            ofFloat.setCurrentPlayTime(nextFloat);
            ofFloat.setDuration(300L);
            ofFloat.start();
            float M = cm.M(0.5f);
            char c2 = c;
            float f2 = f;
            float[] fArr = new float[5];
            fArr[c2] = f2;
            fArr[1] = M;
            fArr[2] = f2;
            fArr[3] = -M;
            fArr[4] = f2;
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(fArr);
            ofFloat2.addUpdateListener(new kmb(fqVar, i2, (byte) 4));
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
            ofFloat3.addUpdateListener(new kmb(fqVar, i2, (byte) 5));
            ofFloat3.setRepeatCount(-1);
            ofFloat3.setRepeatMode(1);
            ofFloat3.setInterpolator(new LinearInterpolator());
            ofFloat3.setCurrentPlayTime(nextFloat);
            ofFloat3.setDuration(300L);
            ofFloat3.start();
            ((ArrayList) fqVar.a).add(ofFloat);
            ((ArrayList) fqVar.b).add(ofFloat2);
            ((ArrayList) fqVar.c).add(ofFloat3);
            i2++;
            c = c2;
            f = f2;
        }
        cm.e0(this.l1, new ao0((byte) 28));
        this.q1.postDelayed(new xlb(this, (byte) 1), 200L);
        this.s1.c(on6.M0(2131751313, null), true, true);
    }

    public final void D0() {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.v1, View.ALPHA, 0.0f));
        animatorSet.setDuration(200L);
        animatorSet.addListener(new ckb(this, (byte) 1));
        animatorSet.start();
    }

    public final void E0(Context context) {
        int i;
        dmb dmbVar = new dmb(this, context);
        this.b = dmbVar;
        dmbVar.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.setPadding(i2, 0, i2, 0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, cm.h1(), 51);
        layoutParams.topMargin = cm.M(48.0f);
        View view = new View(context);
        View[] viewArr = this.C1;
        viewArr[0] = view;
        int i3 = j6c.P5;
        m7c.h(i3, this.K0, view);
        viewArr[0].setAlpha(0.0f);
        viewArr[0].setVisibility(4);
        viewArr[0].setTag(1);
        this.b.addView(viewArr[0], layoutParams);
        mca mcaVar = new mca((byte) 6, context, this);
        this.l1 = mcaVar;
        mcaVar.setTag(14);
        mca mcaVar2 = this.l1;
        getContext();
        z42 z42Var = new z42(this);
        this.F1 = z42Var;
        mcaVar2.setLayoutManager(z42Var);
        this.F1.O = new ws0(this, (byte) 19);
        this.n1 = new e66(new emb(this));
        mca mcaVar3 = this.l1;
        hmb hmbVar = new hmb(this, context);
        this.m1 = hmbVar;
        mcaVar3.setAdapter(hmbVar);
        this.l1.setVerticalScrollBarEnabled(false);
        this.l1.i(new bt1((byte) 15));
        this.l1.setPadding(cm.M(10.0f), 0, cm.M(10.0f), 0);
        this.l1.setClipToPadding(false);
        this.l1.setEnabled(true);
        m7c.H(this.l1, j6c.u5, this.K0);
        this.l1.setOnTouchListener(new c7(this, (byte) 15));
        this.l1.setOnScrollListener(new kgb(this, (byte) 3));
        fj9 fj9Var = new fj9(this, (byte) 18);
        this.A1 = fj9Var;
        this.l1.setOnItemClickListener(fj9Var);
        this.b.addView(this.l1, zdf.d(-1, -1.0f, 51, 0.0f, 48.0f, 0.0f, 48.0f));
        ylb ylbVar = new ylb((byte) 0, context, this);
        this.D1 = ylbVar;
        this.b.addView(ylbVar, zdf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.l1.setEmptyView(this.D1);
        this.D1.setOnTouchListener(new a72((byte) 22));
        mi6 mi6Var = new mi6(context, null);
        this.p1 = mi6Var;
        mi6Var.setLines(1);
        this.p1.setSingleLine(true);
        m7c.X(this.p1, j6c.d5, this.K0);
        this.p1.setTextSize(1, 20.0f);
        m7c.G(this.p1, j6c.e5, this.K0);
        this.p1.setEllipsize(TextUtils.TruncateAt.END);
        this.p1.setPadding(cm.M(18.0f), cm.M(6.0f), cm.M(18.0f), cm.M(6.0f));
        this.p1.setGravity(16);
        this.p1.setTypeface(cm.o());
        this.b.addView(this.p1, zdf.d(-1, 50.0f, 51, 0.0f, 0.0f, 40.0f, 0.0f));
        t7 t7Var = new t7(context, null, 0, j6c.u0(j6c.sj, this.K0), false, this.K0);
        this.q1 = t7Var;
        t7Var.setLongClickEnabled(false);
        this.q1.setSubMenuOpenSide(2);
        this.q1.setIcon(2131231252);
        t7 t7Var2 = this.q1;
        int i4 = j6c.wj;
        m7c.R(t7Var2, j6c.c0(j6c.u0(i4, this.K0), 1, -1), null, m7c.M(i4), this.K0);
        this.b.addView(this.q1, zdf.d(40, 40.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
        this.q1.e(1, 2131232377, on6.M0(2131744370, null));
        this.q1.e(2, 2131232217, on6.M0(2131751721, null));
        this.q1.setOnClickListener(new vlb(this, (byte) 1));
        this.q1.setDelegate(new wlb(this));
        this.q1.setContentDescription(on6.M0(2131754834, null));
        t7 t7Var3 = this.q1;
        if (this.O1 != null) {
            i = 0;
        } else {
            i = 8;
        }
        t7Var3.setVisibility(i);
        this.D1.addView(new RadialProgressView(context, null), zdf.e(-2, -2, 17));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, cm.h1(), 83);
        layoutParams2.bottomMargin = cm.M(48.0f);
        View view2 = new View(context);
        viewArr[1] = view2;
        m7c.h(i3, this.K0, view2);
        this.b.addView(viewArr[1], layoutParams2);
        ko koVar = new ko(context, false, false, false);
        this.s1 = koVar;
        int i5 = j6c.b5;
        int u0 = j6c.u0(i5, this.K0);
        int i6 = j6c.c6;
        w2a d0 = j6c.d0(u0, j6c.u0(i6, this.K0));
        i7c M = m7c.M(i5);
        i7c M2 = m7c.M(i6);
        f6c f6cVar = this.K0;
        koVar.setBackground(d0);
        m7c.j(koVar, d0, M, M2, f6cVar);
        ko koVar2 = this.s1;
        int i7 = j6c.h5;
        this.d2 = i7;
        m7c.U(koVar2, i7, this.K0);
        this.s1.setTextSize(cm.M(14.0f));
        this.s1.setPadding(cm.M(18.0f), 0, cm.M(18.0f), 0);
        this.s1.setTypeface(cm.o());
        this.s1.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(context);
        this.u1 = frameLayout;
        frameLayout.addView(this.s1, zdf.c(48.0f, -1));
        this.b.addView(this.u1, zdf.e(-1, -2, 83));
        d09 d09Var = new d09(cm.M(24.0f), this.K0, context, false);
        this.t1 = d09Var;
        d09Var.setIcon(2131624326);
        this.t1.setVisibility(4);
        this.b.addView(this.t1, zdf.d(-1, 48.0f, 87, 8.0f, 0.0f, 8.0f, 8.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.v1 = frameLayout2;
        frameLayout2.setVisibility(8);
        this.v1.setSoundEffectsEnabled(false);
        this.b.addView(this.v1, zdf.c(-1.0f, -1));
        this.v1.setOnClickListener(new vlb(this, (byte) 2));
        xf0 xf0Var = new xf0(context);
        this.y1 = xf0Var;
        xf0Var.setAspectFit(true);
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
        m7c.X(this.w1, i7, this.K0);
        m7c.R(this.w1, j6c.d0(j6c.u0(i5, this.K0), j6c.u0(i6, this.K0)), m7c.M(i5), m7c.M(i6), this.K0);
        this.w1.setGravity(17);
        this.w1.setPadding(cm.M(29.0f), 0, cm.M(29.0f), 0);
        this.w1.setTypeface(cm.o());
        this.v1.addView(this.w1, zdf.e(-1, 48, 83));
        this.w1.setOnClickListener(new vlb(this, (byte) 3));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, cm.h1(), 83);
        layoutParams3.bottomMargin = cm.M(48.0f);
        View view3 = new View(context);
        this.x1 = view3;
        m7c.h(i3, this.K0, view3);
        this.v1.addView(this.x1, layoutParams3);
        v18.e().b(this, v18.n4);
        if (this.Q1 != null) {
            v18.f(this.a).b(this, v18.W1);
            v18.f(this.a).b(this, v18.X1);
        }
        v18.f(this.a).b(this, v18.z0);
        O0();
        Q0();
        N0();
        M0(false);
        this.m1.f();
    }

    public final boolean F0() {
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

    public final void G0() {
        String str;
        if (this.O1 != null) {
            l47 d0 = l47.d0(this.a);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.L1;
            if (tL_messages_stickerSet == null && (str = this.O1.short_name) != null) {
                tL_messages_stickerSet = d0.q0(str);
                this.L1 = tL_messages_stickerSet;
            }
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
            if (tL_messages_stickerSet == null) {
                tL_messages_stickerSet2 = d0.p0(this.O1.id);
                this.L1 = tL_messages_stickerSet2;
            }
            if (tL_messages_stickerSet2 == null) {
                TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                tL_messages_getStickerSet.stickerset = this.O1;
                ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getStickerSet, new x9b(this, d0, (byte) 6));
            } else {
                if (this.m1 != null) {
                    Q0();
                    O0();
                    this.m1.f();
                }
                N0();
                d0.s1(this.L1);
                x0();
            }
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = this.L1;
        if (tL_messages_stickerSet3 != null) {
            this.a2 = !tL_messages_stickerSet3.set.masks;
        }
        x0();
    }

    public final void H0(goa goaVar) {
        int indexOf = this.R1.indexOf(goaVar);
        if (indexOf >= 0) {
            this.R1.remove(indexOf);
            this.m1.s(indexOf);
            if (this.R1.isEmpty()) {
                dismiss();
            } else {
                O0();
            }
        }
    }

    public final void I0(int i, boolean z) {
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

    public final void J0(View.OnClickListener onClickListener, String str, int i) {
        K0(onClickListener, str, i, -1, -1);
    }

    public final void K0(View.OnClickListener onClickListener, String str, int i, int i2, int i3) {
        if (i >= 0) {
            ko koVar = this.s1;
            this.d2 = i;
            m7c.U(koVar, i, this.K0);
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
            ko koVar2 = this.s1;
            int M = cm.M(24.0f);
            int u0 = j6c.u0(i2, this.K0);
            int u02 = j6c.u0(i3, this.K0);
            m7c.R(koVar2, j6c.g0(M, M, M, M, u0, u02, u02), m7c.M(i2), m7c.M(i3), this.K0);
            m7c.h(j6c.b5, this.K0, this.u1);
            int M2 = cm.M(8.0f);
            marginLayoutParams.bottomMargin = M2;
            marginLayoutParams.rightMargin = M2;
            marginLayoutParams.topMargin = M2;
            marginLayoutParams.leftMargin = M2;
            int M3 = cm.M(64.0f);
            marginLayoutParams2.bottomMargin = M3;
            marginLayoutParams3.bottomMargin = M3;
            marginLayoutParams4.bottomMargin = M3;
            if (this.s1.getAlpha() < 1.0f) {
                wz8.u(this.s1.animate().alpha(1.0f), i83.h, 240L);
            }
        } else {
            ko koVar3 = this.s1;
            int i4 = j6c.b5;
            int u03 = j6c.u0(i4, this.K0);
            int i5 = j6c.k7;
            m7c.R(koVar3, j6c.d0(u03, j6c.p1(0.1f, j6c.u0(i5, this.K0))), m7c.M(i4), m7c.K(0.1f, i5), this.K0);
            this.u1.setBackgroundColor(0);
            marginLayoutParams.bottomMargin = 0;
            marginLayoutParams.rightMargin = 0;
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.leftMargin = 0;
            int M4 = cm.M(48.0f);
            marginLayoutParams2.bottomMargin = M4;
            marginLayoutParams3.bottomMargin = M4;
            marginLayoutParams4.bottomMargin = M4;
            if (this.s1.getAlpha() < 1.0f) {
                wz8.u(this.s1.animate().alpha(1.0f), i83.h, 240L);
            }
        }
        this.b.requestLayout();
    }

    public final void L0(int i) {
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

    public final void M0(boolean z) {
        this.m1.getClass();
        this.p1.setHighlightColor(j6c.u0(j6c.f5, this.K0));
        this.v1.setBackgroundColor(j6c.u0(j6c.b5, this.K0) & (-536870913));
        this.q1.setIconColor(j6c.u0(j6c.sj, this.K0));
        this.q1.O(j6c.u0(j6c.y8, this.K0), false);
        this.q1.O(j6c.u0(j6c.z8, this.K0), true);
        this.q1.setPopupItemsSelectorColor(j6c.u0(j6c.C5, this.K0));
        this.q1.I(j6c.u0(j6c.A8, this.K0));
        if (this.r1 != null) {
            int u0 = j6c.u0(j6c.k7, this.K0);
            this.r1.d(u0, u0);
            this.r1.setSelectorColor(j6c.p1(0.1f, u0));
            if (this.r1.getRightIcon() != null && u0 != this.n2) {
                this.n2 = u0;
                this.r1.getRightIcon().setColorFilter(u0);
            }
        }
        if (z) {
            if (j6c.f1() && this.m2 == null) {
                ArrayList N = N();
                this.m2 = N;
                int size = N.size();
                for (int i = 0; i < size; i++) {
                    ((o7c) this.m2.get(i)).g = null;
                }
            }
            int size2 = this.m2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                o7c o7cVar = (o7c) this.m2.get(i2);
                o7cVar.e(j6c.u0(o7cVar.e, this.K0), false, false);
            }
        }
        if (!j6c.f1() && this.m2 != null) {
            this.m2 = null;
        }
    }

    @Override
    public final ArrayList N() {
        ArrayList arrayList = new ArrayList();
        l20 l20Var = new l20(this, (byte) 20);
        ViewGroup viewGroup = this.b;
        Drawable[] drawableArr = {this.t0};
        int i = j6c.b5;
        arrayList.add(new o7c(viewGroup, 0, (Class[]) null, (Paint) null, drawableArr, (n7c) null, i));
        arrayList.add(new o7c(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.rj));
        if (this.m1.r.P1 != null) {
            sf4.a(arrayList, l20Var);
        }
        arrayList.add(new o7c(this.q1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.wj));
        arrayList.add(new o7c(this.s1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        ko koVar = this.s1;
        int i2 = j6c.c6;
        arrayList.add(new o7c(koVar, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(this.s1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, this.d2));
        arrayList.add(new o7c(this.w1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.w1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i2));
        return arrayList;
    }

    public final void N0() {
        if (this.b != null && !ztc.h(this.a).p()) {
            ug7.Z3(this.L1);
        }
    }

    public final void O0() {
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
            CharSequence m = m14.m(this.L1.set.title, this.p1.getPaint().getFontMetricsInt(), false, null, 0);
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
                    spannableStringBuilder.setSpan(new qj((byte) 4, this, m.subSequence(start + 1, end).toString()), start, end, 0);
                }
                if (spannableStringBuilder != null) {
                    m = spannableStringBuilder;
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
            this.p1.setText(m);
            if (F0()) {
                int measuredWidth = this.l1.getMeasuredWidth();
                if (measuredWidth == 0) {
                    measuredWidth = cm.q.x;
                }
                hmb hmbVar = this.m1;
                if (cm.R1()) {
                    f = 60.0f;
                } else {
                    f = 45.0f;
                }
                hmbVar.d = Math.max(1, measuredWidth / cm.M(f));
            } else {
                this.m1.d = 5;
            }
            this.F1.x1(this.m1.d);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = this.L1;
            int i8 = -1;
            if (tL_messages_stickerSet2 != null && (stickerSet7 = tL_messages_stickerSet2.set) != null && stickerSet7.emojis && !ztc.h(this.a).p() && this.W1 == null) {
                if (this.L1.documents != null) {
                    for (int i9 = 0; i9 < this.L1.documents.size(); i9++) {
                        if (!ug7.r3(this.L1.documents.get(i9))) {
                            this.t1.setVisibility(0);
                            this.s1.setBackground(null);
                            J0(null, null, -1);
                            this.t1.b(on6.M0(2131743387, null), new vlb(this, (byte) 8), false);
                            return;
                        }
                    }
                }
            } else {
                this.t1.setVisibility(4);
            }
            l47 d0 = l47.d0(this.a);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = this.L1;
            if (tL_messages_stickerSet3 != null && (stickerSet6 = tL_messages_stickerSet3.set) != null && stickerSet6.emojis) {
                ArrayList t0 = d0.t0(5);
                for (int i10 = 0; t0 != null && i10 < t0.size(); i10++) {
                    if (t0.get(i10) != null && ((TLRPC.TL_messages_stickerSet) t0.get(i10)).set != null && ((TLRPC.TL_messages_stickerSet) t0.get(i10)).set.id == this.L1.set.id) {
                        z2 = true;
                        break;
                    }
                }
                z2 = false;
                z = !z2;
            } else if (tL_messages_stickerSet3 != null && (stickerSet = tL_messages_stickerSet3.set) != null && d0.D0(stickerSet.id, true)) {
                z = false;
            } else {
                z = true;
            }
            mo5 mo5Var = this.W1;
            if (mo5Var != null) {
                vlb vlbVar = new vlb(this, (byte) 9);
                boolean z3 = mo5Var.c.R;
                boolean z4 = mo5Var.a;
                if (z3) {
                    if (z4) {
                        i6 = 2131745916;
                    } else {
                        i6 = 2131745142;
                    }
                    M0 = on6.M0(i6, null);
                } else {
                    if (z4) {
                        i3 = 2131745915;
                    } else {
                        i3 = 2131745141;
                    }
                    M0 = on6.M0(i3, null);
                }
                String str = M0;
                boolean z5 = this.W1.a;
                if (z5) {
                    i4 = j6c.k7;
                } else {
                    i4 = j6c.Bi;
                }
                if (!z5) {
                    i5 = j6c.xi;
                } else {
                    i5 = -1;
                }
                if (!z5) {
                    i8 = j6c.zi;
                }
                K0(vlbVar, str, i4, i5, i8);
                return;
            }
            if (z) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = this.L1;
                if (tL_messages_stickerSet4 != null && (stickerSet5 = tL_messages_stickerSet4.set) != null && stickerSet5.emojis) {
                    i7 = 5;
                } else if (tL_messages_stickerSet4 == null || (stickerSet4 = tL_messages_stickerSet4.set) == null || !stickerSet4.masks) {
                    i7 = 0;
                }
                if (!d0.a0[i7]) {
                    d0.D(i7);
                    K0(null, "", -1, -1, -1);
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
                    G2 = on6.G(size4, "AddManyMasksCount", new Object[0]);
                } else if (tL_messages_stickerSet5 != null && (stickerSet2 = tL_messages_stickerSet5.set) != null && stickerSet2.emojis) {
                    ArrayList<TLRPC.Document> arrayList4 = tL_messages_stickerSet5.documents;
                    if (arrayList4 == null) {
                        size3 = 0;
                    } else {
                        size3 = arrayList4.size();
                    }
                    G2 = on6.G(size3, "AddManyEmojiCount", new Object[0]);
                } else {
                    if (tL_messages_stickerSet5 != null && (arrayList2 = tL_messages_stickerSet5.documents) != null) {
                        i2 = arrayList2.size();
                    } else {
                        i2 = 0;
                    }
                    G2 = on6.G(i2, "AddManyStickersCount", new Object[0]);
                }
                K0(new vlb(this, (byte) 10), G2, j6c.Bi, j6c.xi, j6c.zi);
            } else {
                TLRPC.StickerSet stickerSet8 = tL_messages_stickerSet5.set;
                boolean z6 = stickerSet8.creator;
                if (z6) {
                    if (this.K1) {
                        i = 2131751313;
                    } else {
                        i = 2131751180;
                    }
                    G = on6.M0(i, null);
                } else if (stickerSet8.masks) {
                    G = on6.G(tL_messages_stickerSet5.documents.size(), "RemoveManyMasksCount", new Object[0]);
                } else {
                    boolean z7 = stickerSet8.emojis;
                    ArrayList<TLRPC.Document> arrayList5 = tL_messages_stickerSet5.documents;
                    if (z7) {
                        G = on6.G(arrayList5.size(), "RemoveManyEmojiCount", new Object[0]);
                    } else {
                        G = on6.G(arrayList5.size(), "RemoveManyStickersCount", new Object[0]);
                    }
                }
                String str2 = G;
                if (z6) {
                    K0(new vlb(this, (byte) 11), str2, j6c.Bi, j6c.xi, j6c.zi);
                } else if (this.L1.set.official) {
                    J0(new vlb(this, (byte) 12), str2, j6c.k7);
                } else {
                    J0(new vlb(this, (byte) 13), str2, j6c.k7);
                }
            }
            this.m1.f();
            return;
        }
        ArrayList arrayList6 = this.Q1;
        if (arrayList6 != null) {
            mi6 mi6Var = this.p1;
            ArrayList arrayList7 = this.R1;
            if (arrayList7 != null) {
                size = arrayList7.size();
            } else {
                size = arrayList6.size();
            }
            mi6Var.setText(on6.G(size, "Stickers", new Object[0]));
            HashMap hashMap = this.S1;
            if (hashMap != null && !hashMap.isEmpty()) {
                J0(null, on6.M0(2131748914, null), j6c.k5);
                this.s1.setEnabled(false);
                return;
            }
            vlb vlbVar2 = new vlb(this, (byte) 14);
            ArrayList arrayList8 = this.R1;
            if (arrayList8 != null) {
                size2 = arrayList8.size();
            } else {
                size2 = arrayList6.size();
            }
            J0(vlbVar2, on6.a0("ImportStickers", null, 2131748927, on6.G(size2, "Stickers", new Object[0])), j6c.h5);
            this.s1.setEnabled(true);
            return;
        }
        J0(new vlb(this, (byte) 0), on6.M0(2131752000, null), j6c.h5);
    }

    public final void P0() {
        if (this.l1.getChildCount() <= 0) {
            L0(this.l1.getPaddingTop());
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
            I0(0, false);
            i = top;
        } else {
            I0(0, true);
        }
        I0(1, true);
        if (this.X1 != i) {
            L0(i);
        }
    }

    public final void Q0() {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        Point point = cm.q;
        int min = (int) ((Math.min(point.x, point.y) / 2) / cm.p);
        if (this.Q1 != null) {
            this.w1.setText(on6.M0(2131748913, null));
            m7c.X(this.w1, j6c.k7, this.K0);
            float f = min;
            this.y1.setLayoutParams(zdf.d(min, f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
            this.z1.setLayoutParams(zdf.d(min, f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
            this.w1.setVisibility(0);
            this.x1.setVisibility(0);
        } else if (this.U1 != null && ((tL_messages_stickerSet = this.L1) == null || !tL_messages_stickerSet.set.masks)) {
            this.w1.setText(on6.M0(2131745187, null));
            float f2 = min;
            this.y1.setLayoutParams(zdf.d(min, f2, 17, 0.0f, 0.0f, 0.0f, 30.0f));
            this.z1.setLayoutParams(zdf.d(min, f2, 17, 0.0f, 0.0f, 0.0f, 30.0f));
            this.w1.setVisibility(0);
            this.x1.setVisibility(0);
        } else {
            this.w1.setText(on6.M0(2131752000, null));
            this.y1.setLayoutParams(zdf.e(min, min, 17));
            this.z1.setLayoutParams(zdf.e(min, min, 17));
            this.w1.setVisibility(8);
            this.x1.setVisibility(8);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.n4) {
            mca mcaVar = this.l1;
            if (mcaVar != null) {
                int childCount = mcaVar.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    this.l1.getChildAt(i3).invalidate();
                }
            }
        } else if (i == v18.W1) {
            HashMap hashMap = this.S1;
            if (hashMap != null) {
                String str = (String) objArr[0];
                goa goaVar = (goa) hashMap.get(str);
                if (goaVar != null) {
                    goaVar.a(this.a, (TLRPC.InputFile) objArr[1], new eza(this, str, goaVar, (byte) 18));
                }
            }
        } else if (i == v18.X1) {
            HashMap hashMap2 = this.S1;
            if (hashMap2 != null) {
                goa goaVar2 = (goa) hashMap2.remove((String) objArr[0]);
                if (goaVar2 != null) {
                    H0(goaVar2);
                }
                if (this.S1.isEmpty()) {
                    O0();
                }
            }
        } else if (i == v18.z0) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
            if (this.O1 != null) {
                l47 d0 = l47.d0(this.a);
                String str2 = this.O1.short_name;
                if (str2 != null) {
                    tL_messages_stickerSet = d0.q0(str2);
                }
                if (tL_messages_stickerSet == null) {
                    tL_messages_stickerSet = d0.p0(this.O1.id);
                }
            }
            if (tL_messages_stickerSet != null && tL_messages_stickerSet != this.L1) {
                this.L1 = tL_messages_stickerSet;
                G0();
            }
            O0();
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
        v18.e().n(this, v18.n4);
        if (this.Q1 != null) {
            ArrayList arrayList = this.R1;
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    goa goaVar = (goa) this.R1.get(i);
                    if (!goaVar.c) {
                        kj4.H(this.a).b(goaVar.a, false);
                    }
                    if (goaVar.e) {
                        new File(goaVar.a).delete();
                    }
                }
            }
            v18.f(this.a).n(this, v18.W1);
            v18.f(this.a).n(this, v18.X1);
        }
        v18.f(this.a).n(this, v18.z0);
        v18.e().k(v18.m1, 4);
    }

    @Override
    public final void k0() {
        super.k0();
        M0(false);
        try {
            int u0 = j6c.u0(j6c.b5, this.K0);
            if (this.t0 != null && u0 != this.o2) {
                this.o2 = u0;
                n0(u0);
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void m(Runnable runnable) {
        this.l2 = runnable;
    }

    @Override
    public final void onBackPressed() {
        if (n03.e().E) {
            n03.e().c();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void onStart() {
        super.onStart();
        w41.a((FrameLayout) this.b, new iz(this, (byte) 22));
    }

    @Override
    public final void onStop() {
        super.onStop();
        w41.h((FrameLayout) this.b);
    }

    @Override
    public final void show() {
        super.show();
        v18.e().k(v18.l1, 4);
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.A8));
        hashSet.add(Integer.valueOf(j6c.C5));
        hashSet.add(Integer.valueOf(j6c.z8));
        hashSet.add(Integer.valueOf(j6c.y8));
        hashSet.add(Integer.valueOf(j6c.sj));
        hashSet.add(Integer.valueOf(j6c.f5));
    }

    public final void x0() {
        if (this.L1 != null) {
            TLRPC.TL_messages_stickerSet x0 = ep7.s1(this.a).x0(this.L1);
            this.L1 = x0;
            if (x0 == null) {
                dismiss();
            }
        }
    }

    public final void y0(TextView textView, String str, boolean z) {
        if (z) {
            textView.setText(on6.M0(2131748920, null));
            m7c.X(textView, j6c.q6, this.K0);
            this.j2 = true;
            this.h2 = str;
            return;
        }
        eza ezaVar = this.g2;
        if (ezaVar != null) {
            cm.r(ezaVar);
            this.g2 = null;
            this.h2 = null;
            if (this.i2 != 0) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.i2, true);
            }
        }
        if (TextUtils.isEmpty(str)) {
            textView.setText(on6.M0(2131748922, null));
            m7c.X(textView, j6c.k5, this.K0);
            return;
        }
        this.j2 = false;
        if (str != null) {
            if (!str.startsWith("_") && !str.endsWith("_")) {
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    char charAt = str.charAt(i);
                    if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        textView.setText(on6.M0(2131748922, null));
                        m7c.X(textView, j6c.j7, this.K0);
                        return;
                    }
                }
            } else {
                textView.setText(on6.M0(2131748918, null));
                m7c.X(textView, j6c.j7, this.K0);
                return;
            }
        }
        if (str != null && str.length() >= 5) {
            if (str.length() > 32) {
                textView.setText(on6.M0(2131748917, null));
                m7c.X(textView, j6c.j7, this.K0);
                return;
            }
            textView.setText(on6.M0(2131748919, null));
            m7c.X(textView, j6c.z6, this.K0);
            this.h2 = str;
            eza ezaVar2 = new eza(this, str, textView, (byte) 20);
            this.g2 = ezaVar2;
            cm.g3(ezaVar2, 300L);
            return;
        }
        textView.setText(on6.M0(2131748916, null));
        m7c.X(textView, j6c.j7, this.K0);
    }

    @Override
    public final boolean z() {
        return false;
    }

    public lmb(Context context, String str, ArrayList arrayList, ArrayList arrayList2) {
        super(1, (f6c) null, context, false);
        this.B1 = new AnimatorSet[2];
        this.C1 = new View[2];
        this.c2 = true;
        this.e2 = new fq((byte) 8);
        this.f2 = new amb(this);
        D();
        this.G1 = (Activity) context;
        this.Q1 = arrayList;
        this.T1 = str;
        Utilities.e.b(new eza(this, arrayList, arrayList2, (byte) 16));
        E0(context);
    }

    public lmb(Context context, e eVar, TLRPC.InputStickerSet inputStickerSet, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, imb imbVar, f6c f6cVar) {
        super(1, f6cVar, context, false);
        this.B1 = new AnimatorSet[2];
        this.C1 = new View[2];
        this.c2 = true;
        this.e2 = new fq((byte) 8);
        this.f2 = new amb(this);
        D();
        this.U1 = imbVar;
        this.O1 = inputStickerSet;
        this.L1 = tL_messages_stickerSet;
        this.E1 = eVar;
        G0();
        E0(context);
    }
}
