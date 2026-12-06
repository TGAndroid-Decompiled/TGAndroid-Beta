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
public class icb extends qy0 implements ut7 {
    public p66 A1;
    public final e B1;
    public ds0 C1;
    public final Activity D1;
    public int E1;
    public int F1;
    public boolean G1;
    public boolean H1;
    public TLRPC.TL_messages_stickerSet I1;
    public TLRPC.Document J1;
    public oea K1;
    public TLRPC.InputStickerSet L1;
    public ArrayList M1;
    public final ArrayList N1;
    public ArrayList O1;
    public HashMap P1;
    public final String Q1;
    public final fcb R1;
    public gcb S1;
    public qh5 T1;
    public int U1;
    public int V1;
    public boolean W1;
    public boolean X1;
    public boolean Y1;
    public boolean Z1;
    public int a2;
    public final wp b2;
    public final xbb c2;
    public vza d2;
    public String e2;
    public int f2;
    public boolean g2;
    public Pattern h1;
    public String h2;
    public j3a i1;
    public Runnable i2;
    public ecb j1;
    public ArrayList j2;
    public yy5 k1;
    public int k2;
    public TLRPC.Document l1;
    public int l2;
    public db6 m1;
    public t7 n1;
    public c8 o1;
    public ao p1;
    public kr8 q1;
    public FrameLayout r1;
    public FrameLayout s1;
    public TextView t1;
    public View u1;
    public gf0 v1;
    public TextView w1;
    public ua9 x1;
    public final AnimatorSet[] y1;
    public final View[] z1;

    public icb(Context context, Object obj, TLObject tLObject, nvb nvbVar) {
        super(1, nvbVar, context, false);
        this.y1 = new AnimatorSet[2];
        this.z1 = new View[2];
        this.Z1 = true;
        this.b2 = new wp((byte) 8);
        this.c2 = new xbb(this);
        this.H0 = nvbVar;
        F();
        this.D1 = (Activity) context;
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
        vh8 vh8Var = (vh8) this;
        this.V1 = ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getAttachedStickers, new ev0(vh8Var, obj, tL_messages_getAttachedStickers, new xza(vh8Var, tL_messages_getAttachedStickers, (byte) 7), (byte) 25));
        E0(context);
    }

    public static void B0(e eVar, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, TLRPC.Document document) {
        gw1 gw1Var;
        boolean z;
        TLRPC.StickerSet stickerSet;
        if (eVar != null) {
            if (eVar instanceof gw1) {
                gw1Var = (gw1) eVar;
            } else {
                gw1Var = null;
            }
            if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null && stickerSet.creator) {
                z = true;
            } else {
                z = false;
            }
            if (document != null && document.mime_type.equals("image/webp")) {
                ArrayList arrayList = new ArrayList();
                df4.H(uic.t0);
                File L = df4.L(document, null, true, true);
                if (L != null && L.exists()) {
                    ul.f3(new hda(L, arrayList, eVar, gw1Var, document, z, tL_messages_stickerSet), 300L);
                    return;
                }
                return;
            }
            ul.f3(new pf7(eVar, (Object) tL_messages_stickerSet, (Object) document, (Object) gw1Var, z, (byte) 21), 300L);
        }
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final void A0() {
        if (!this.H1) {
            return;
        }
        this.k1.h(null);
        this.H1 = false;
        this.b2.p(true);
        ul.e0(this.i1, new en0((byte) 28));
        this.n1.postDelayed(new vbb(this, (byte) 0), 200L);
        this.p1.c(fg6.M0(2131751179, null), true, true);
    }

    public final void C0() {
        if (this.H1) {
            return;
        }
        this.k1.h(this.i1);
        this.H1 = true;
        wp wpVar = this.b2;
        char c = 0;
        wpVar.p(false);
        float f = 0.0f;
        Float valueOf = Float.valueOf(0.0f);
        ArrayList arrayList = (ArrayList) wpVar.d;
        if (arrayList.isEmpty()) {
            for (int i = 0; i < 6; i++) {
                arrayList.add(valueOf);
                ((ArrayList) wpVar.e).add(valueOf);
                ((ArrayList) wpVar.f).add(valueOf);
            }
        }
        int i2 = 0;
        for (int i3 = 6; i2 < i3; i3 = 6) {
            long nextFloat = Utilities.b.nextFloat() * 300.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, -2.0f, 0.0f, 2.0f, 0.0f);
            ofFloat.addUpdateListener(new hcb(wpVar, i2, (byte) 3));
            ofFloat.setRepeatCount(-1);
            ofFloat.setRepeatMode(1);
            ofFloat.setInterpolator(new LinearInterpolator());
            ofFloat.setCurrentPlayTime(nextFloat);
            ofFloat.setDuration(300L);
            ofFloat.start();
            float M = ul.M(0.5f);
            char c2 = c;
            float f2 = f;
            float[] fArr = new float[5];
            fArr[c2] = f2;
            fArr[1] = M;
            fArr[2] = f2;
            fArr[3] = -M;
            fArr[4] = f2;
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(fArr);
            ofFloat2.addUpdateListener(new hcb(wpVar, i2, (byte) 4));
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
            ofFloat3.addUpdateListener(new hcb(wpVar, i2, (byte) 5));
            ofFloat3.setRepeatCount(-1);
            ofFloat3.setRepeatMode(1);
            ofFloat3.setInterpolator(new LinearInterpolator());
            ofFloat3.setCurrentPlayTime(nextFloat);
            ofFloat3.setDuration(300L);
            ofFloat3.start();
            ((ArrayList) wpVar.a).add(ofFloat);
            ((ArrayList) wpVar.b).add(ofFloat2);
            ((ArrayList) wpVar.c).add(ofFloat3);
            i2++;
            c = c2;
            f = f2;
        }
        ul.e0(this.i1, new en0((byte) 29));
        this.n1.postDelayed(new vbb(this, (byte) 1), 200L);
        this.p1.c(fg6.M0(2131751312, null), true, true);
    }

    public final void D0() {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.s1, View.ALPHA, 0.0f));
        animatorSet.setDuration(200L);
        animatorSet.addListener(new g59(this, (byte) 28));
        animatorSet.start();
    }

    public final void E0(Context context) {
        int i;
        acb acbVar = new acb(this, context);
        this.b = acbVar;
        acbVar.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, 0, i2, 0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, ul.g1(), 51);
        layoutParams.topMargin = ul.M(48.0f);
        View view = new View(context);
        View[] viewArr = this.z1;
        viewArr[0] = view;
        int i3 = svb.V5;
        qwb.h(i3, this.H0, view);
        viewArr[0].setAlpha(0.0f);
        viewArr[0].setVisibility(4);
        viewArr[0].setTag(1);
        this.b.addView(viewArr[0], layoutParams);
        j3a j3aVar = new j3a((byte) 5, context, this);
        this.i1 = j3aVar;
        j3aVar.setTag(14);
        j3a j3aVar2 = this.i1;
        getContext();
        ds0 ds0Var = new ds0(this);
        this.C1 = ds0Var;
        j3aVar2.setLayoutManager(ds0Var);
        this.C1.O = new gs1(this, (byte) 18);
        this.k1 = new yy5(new bcb(this));
        j3a j3aVar3 = this.i1;
        ecb ecbVar = new ecb(this, context);
        this.j1 = ecbVar;
        j3aVar3.setAdapter(ecbVar);
        this.i1.setVerticalScrollBarEnabled(false);
        this.i1.i(new hs1((byte) 14));
        this.i1.setPadding(ul.M(10.0f), 0, ul.M(10.0f), 0);
        this.i1.setClipToPadding(false);
        this.i1.setEnabled(true);
        qwb.H(this.i1, svb.A5, this.H0);
        this.i1.setOnTouchListener(new c7(this, (byte) 16));
        this.i1.setOnScrollListener(new y6b(this, (byte) 2));
        ua9 ua9Var = new ua9(this, (byte) 17);
        this.x1 = ua9Var;
        this.i1.setOnItemClickListener(ua9Var);
        this.b.addView(this.i1, n0f.d(-1, -1.0f, 51, 0.0f, 48.0f, 0.0f, 48.0f));
        p66 p66Var = new p66((byte) 29, context, this);
        this.A1 = p66Var;
        this.b.addView(p66Var, n0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.i1.setEmptyView(this.A1);
        this.A1.setOnTouchListener(new i12((byte) 26));
        db6 db6Var = new db6(context, null);
        this.m1 = db6Var;
        db6Var.setLines(1);
        this.m1.setSingleLine(true);
        qwb.X(this.m1, svb.j5, this.H0);
        this.m1.setTextSize(1, 20.0f);
        qwb.G(this.m1, svb.k5, this.H0);
        this.m1.setEllipsize(TextUtils.TruncateAt.END);
        this.m1.setPadding(ul.M(18.0f), ul.M(6.0f), ul.M(18.0f), ul.M(6.0f));
        this.m1.setGravity(16);
        this.m1.setTypeface(ul.o());
        this.b.addView(this.m1, n0f.d(-1, 50.0f, 51, 0.0f, 0.0f, 40.0f, 0.0f));
        t7 t7Var = new t7(context, null, 0, svb.w0(svb.yj, this.H0), false, this.H0);
        this.n1 = t7Var;
        t7Var.setLongClickEnabled(false);
        this.n1.setSubMenuOpenSide(2);
        this.n1.setIcon(2131231250);
        t7 t7Var2 = this.n1;
        int i4 = svb.Cj;
        qwb.R(t7Var2, svb.f0(svb.w0(i4, this.H0), 1, -1), null, qwb.M(i4), this.H0);
        this.b.addView(this.n1, n0f.d(40, 40.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
        this.n1.e(1, 2131232371, fg6.M0(2131744445, null));
        this.n1.e(2, 2131232211, fg6.M0(2131751720, null));
        this.n1.setOnClickListener(new tbb(this, (byte) 1));
        this.n1.setDelegate(new ubb(this));
        this.n1.setContentDescription(fg6.M0(2131754834, null));
        t7 t7Var3 = this.n1;
        if (this.L1 != null) {
            i = 0;
        } else {
            i = 8;
        }
        t7Var3.setVisibility(i);
        this.A1.addView(new RadialProgressView(context, null), n0f.e(-2, -2, 17));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, ul.g1(), 83);
        layoutParams2.bottomMargin = ul.M(48.0f);
        View view2 = new View(context);
        viewArr[1] = view2;
        qwb.h(i3, this.H0, view2);
        this.b.addView(viewArr[1], layoutParams2);
        ao aoVar = new ao(context, false, false, false);
        this.p1 = aoVar;
        int i5 = svb.h5;
        int w0 = svb.w0(i5, this.H0);
        int i6 = svb.i6;
        kg0 g0 = svb.g0(w0, svb.w0(i6, this.H0));
        mwb M = qwb.M(i5);
        mwb M2 = qwb.M(i6);
        nvb nvbVar = this.H0;
        aoVar.setBackground(g0);
        qwb.j(aoVar, g0, M, M2, nvbVar);
        ao aoVar2 = this.p1;
        int i7 = svb.n5;
        this.a2 = i7;
        qwb.U(aoVar2, i7, this.H0);
        this.p1.setTextSize(ul.M(14.0f));
        this.p1.setPadding(ul.M(18.0f), 0, ul.M(18.0f), 0);
        this.p1.setTypeface(ul.o());
        this.p1.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(context);
        this.r1 = frameLayout;
        frameLayout.addView(this.p1, n0f.c(48.0f, -1));
        this.b.addView(this.r1, n0f.e(-1, -2, 83));
        kr8 kr8Var = new kr8(ul.M(24.0f), this.H0, context, false);
        this.q1 = kr8Var;
        kr8Var.setIcon(2131624313);
        this.q1.setVisibility(4);
        this.b.addView(this.q1, n0f.d(-1, 48.0f, 87, 8.0f, 0.0f, 8.0f, 8.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s1 = frameLayout2;
        frameLayout2.setVisibility(8);
        this.s1.setSoundEffectsEnabled(false);
        this.b.addView(this.s1, n0f.c(-1.0f, -1));
        this.s1.setOnClickListener(new tbb(this, (byte) 2));
        gf0 gf0Var = new gf0(context);
        this.v1 = gf0Var;
        gf0Var.setAspectFit(true);
        this.v1.setLayerNum(7);
        this.s1.addView(this.v1);
        TextView textView = new TextView(context);
        this.w1 = textView;
        textView.setTextSize(1, 30.0f);
        this.w1.setGravity(85);
        this.s1.addView(this.w1);
        TextView textView2 = new TextView(context);
        this.t1 = textView2;
        textView2.setTextSize(1, 14.0f);
        qwb.X(this.t1, i7, this.H0);
        qwb.R(this.t1, svb.g0(svb.w0(i5, this.H0), svb.w0(i6, this.H0)), qwb.M(i5), qwb.M(i6), this.H0);
        this.t1.setGravity(17);
        this.t1.setPadding(ul.M(29.0f), 0, ul.M(29.0f), 0);
        this.t1.setTypeface(ul.o());
        this.s1.addView(this.t1, n0f.e(-1, 48, 83));
        this.t1.setOnClickListener(new tbb(this, (byte) 3));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, ul.g1(), 83);
        layoutParams3.bottomMargin = ul.M(48.0f);
        View view3 = new View(context);
        this.u1 = view3;
        qwb.h(i3, this.H0, view3);
        this.s1.addView(this.u1, layoutParams3);
        yt7.e().b(this, yt7.n4);
        if (this.N1 != null) {
            yt7.f(this.a).b(this, yt7.W1);
            yt7.f(this.a).b(this, yt7.X1);
        }
        yt7.f(this.a).b(this, yt7.z0);
        O0();
        Q0();
        N0();
        M0(false);
        this.j1.f();
    }

    public final boolean F0() {
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.I1;
        if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || !stickerSet.emojis) {
            if (tL_messages_stickerSet == null && this.G1) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void G0() {
        String str;
        if (this.L1 != null) {
            yw6 d0 = yw6.d0(this.a);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.I1;
            if (tL_messages_stickerSet == null && (str = this.L1.short_name) != null) {
                tL_messages_stickerSet = d0.q0(str);
                this.I1 = tL_messages_stickerSet;
            }
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
            if (tL_messages_stickerSet == null) {
                tL_messages_stickerSet2 = d0.p0(this.L1.id);
                this.I1 = tL_messages_stickerSet2;
            }
            if (tL_messages_stickerSet2 == null) {
                TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                tL_messages_getStickerSet.stickerset = this.L1;
                ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getStickerSet, new xza(this, d0, (byte) 6));
            } else {
                if (this.j1 != null) {
                    Q0();
                    O0();
                    this.j1.f();
                }
                N0();
                d0.s1(this.I1);
                y0();
            }
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = this.I1;
        if (tL_messages_stickerSet3 != null) {
            this.X1 = !tL_messages_stickerSet3.set.masks;
        }
        y0();
    }

    public final void H0(oea oeaVar) {
        int indexOf = this.O1.indexOf(oeaVar);
        if (indexOf >= 0) {
            this.O1.remove(indexOf);
            this.j1.r(indexOf);
            if (this.O1.isEmpty()) {
                dismiss();
            } else {
                O0();
            }
        }
    }

    public final void I0(int i, boolean z) {
        Integer num;
        float f;
        if (this.M1 == null) {
            View[] viewArr = this.z1;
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
            AnimatorSet[] animatorSetArr = this.y1;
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
            ao aoVar = this.p1;
            this.a2 = i;
            qwb.U(aoVar, i, this.H0);
        }
        this.p1.c(str, false, true);
        this.p1.setOnClickListener(onClickListener);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.p1.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.z1[1].getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) this.i1.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) this.A1.getLayoutParams();
        if (onClickListener == null) {
            this.p1.setAlpha(0.0f);
        } else if (i2 >= 0 && i3 >= 0) {
            ao aoVar2 = this.p1;
            int M = ul.M(24.0f);
            int w0 = svb.w0(i2, this.H0);
            int w02 = svb.w0(i3, this.H0);
            qwb.R(aoVar2, svb.i0(M, M, M, M, w0, w02, w02), qwb.M(i2), qwb.M(i3), this.H0);
            qwb.h(svb.h5, this.H0, this.r1);
            int M2 = ul.M(8.0f);
            marginLayoutParams.bottomMargin = M2;
            marginLayoutParams.rightMargin = M2;
            marginLayoutParams.topMargin = M2;
            marginLayoutParams.leftMargin = M2;
            int M3 = ul.M(64.0f);
            marginLayoutParams2.bottomMargin = M3;
            marginLayoutParams3.bottomMargin = M3;
            marginLayoutParams4.bottomMargin = M3;
            if (this.p1.getAlpha() < 1.0f) {
                er8.t(this.p1.animate().alpha(1.0f), n63.h, 240L);
            }
        } else {
            ao aoVar3 = this.p1;
            int i4 = svb.h5;
            int w03 = svb.w0(i4, this.H0);
            int i5 = svb.q7;
            qwb.R(aoVar3, svb.g0(w03, svb.r1(0.1f, svb.w0(i5, this.H0))), qwb.M(i4), qwb.K(0.1f, i5), this.H0);
            this.r1.setBackgroundColor(0);
            marginLayoutParams.bottomMargin = 0;
            marginLayoutParams.rightMargin = 0;
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.leftMargin = 0;
            int M4 = ul.M(48.0f);
            marginLayoutParams2.bottomMargin = M4;
            marginLayoutParams3.bottomMargin = M4;
            marginLayoutParams4.bottomMargin = M4;
            if (this.p1.getAlpha() < 1.0f) {
                er8.t(this.p1.animate().alpha(1.0f), n63.h, 240L);
            }
        }
        this.b.requestLayout();
    }

    public final void L0(int i) {
        this.U1 = i;
        if (this.M1 == null) {
            float f = i;
            this.m1.setTranslationY(f);
            if (this.N1 == null) {
                this.n1.setTranslationY(f);
            }
            this.z1[0].setTranslationY(f);
        }
        this.b.invalidate();
    }

    public final void M0(boolean z) {
        this.j1.getClass();
        this.m1.setHighlightColor(svb.w0(svb.l5, this.H0));
        this.s1.setBackgroundColor(svb.w0(svb.h5, this.H0) & (-536870913));
        this.n1.setIconColor(svb.w0(svb.yj, this.H0));
        this.n1.O(svb.w0(svb.E8, this.H0), false);
        this.n1.O(svb.w0(svb.F8, this.H0), true);
        this.n1.setPopupItemsSelectorColor(svb.w0(svb.I5, this.H0));
        this.n1.I(svb.w0(svb.G8, this.H0));
        if (this.o1 != null) {
            int w0 = svb.w0(svb.q7, this.H0);
            this.o1.d(w0, w0);
            this.o1.setSelectorColor(svb.r1(0.1f, w0));
            if (this.o1.getRightIcon() != null && w0 != this.k2) {
                this.k2 = w0;
                this.o1.getRightIcon().setColorFilter(w0);
            }
        }
        if (z) {
            if (svb.h1() && this.j2 == null) {
                ArrayList P = P();
                this.j2 = P;
                int size = P.size();
                for (int i = 0; i < size; i++) {
                    ((swb) this.j2.get(i)).g = null;
                }
            }
            int size2 = this.j2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                swb swbVar = (swb) this.j2.get(i2);
                swbVar.e(svb.w0(swbVar.e, this.H0), false, false);
            }
        }
        if (!svb.h1() && this.j2 != null) {
            this.j2 = null;
        }
    }

    public final void N0() {
        if (this.b != null && !uic.h(this.a).p()) {
            k97.V3(this.I1);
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
        if (this.m1 == null) {
            return;
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.I1;
        int i7 = 1;
        if (tL_messages_stickerSet != null && (arrayList = tL_messages_stickerSet.documents) != null && !arrayList.isEmpty()) {
            CharSequence m = yx3.m(this.I1.set.title, this.m1.getPaint().getFontMetricsInt(), false, null, 0);
            try {
                Pattern pattern = this.h1;
                if (pattern == null) {
                    pattern = Pattern.compile("@[a-zA-Z\\d_]{1,32}");
                    this.h1 = pattern;
                }
                Matcher matcher = pattern.matcher(m);
                SpannableStringBuilder spannableStringBuilder = null;
                while (matcher.find()) {
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder(m);
                    }
                    int start = matcher.start();
                    int end = matcher.end();
                    if (this.I1.set.title.charAt(start) != '@') {
                        start++;
                    }
                    spannableStringBuilder.setSpan(new jj(this, m.subSequence(start + 1, end).toString(), (byte) 4), start, end, 0);
                }
                if (spannableStringBuilder != null) {
                    m = spannableStringBuilder;
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
            this.m1.setText(m);
            if (F0()) {
                int measuredWidth = this.i1.getMeasuredWidth();
                if (measuredWidth == 0) {
                    measuredWidth = ul.q.x;
                }
                ecb ecbVar = this.j1;
                if (ul.Q1()) {
                    f = 60.0f;
                } else {
                    f = 45.0f;
                }
                ecbVar.d = Math.max(1, measuredWidth / ul.M(f));
            } else {
                this.j1.d = 5;
            }
            this.C1.x1(this.j1.d);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = this.I1;
            int i8 = -1;
            if (tL_messages_stickerSet2 != null && (stickerSet7 = tL_messages_stickerSet2.set) != null && stickerSet7.emojis && !uic.h(this.a).p() && this.T1 == null) {
                if (this.I1.documents != null) {
                    for (int i9 = 0; i9 < this.I1.documents.size(); i9++) {
                        if (!k97.n3(this.I1.documents.get(i9))) {
                            this.q1.setVisibility(0);
                            this.p1.setBackground(null);
                            J0(null, null, -1);
                            this.q1.b(fg6.M0(2131743462, null), new tbb(this, (byte) 8), false);
                            return;
                        }
                    }
                }
            } else {
                this.q1.setVisibility(4);
            }
            yw6 d0 = yw6.d0(this.a);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = this.I1;
            if (tL_messages_stickerSet3 != null && (stickerSet6 = tL_messages_stickerSet3.set) != null && stickerSet6.emojis) {
                ArrayList t0 = d0.t0(5);
                for (int i10 = 0; t0 != null && i10 < t0.size(); i10++) {
                    if (t0.get(i10) != null && ((TLRPC.TL_messages_stickerSet) t0.get(i10)).set != null && ((TLRPC.TL_messages_stickerSet) t0.get(i10)).set.id == this.I1.set.id) {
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
            qh5 qh5Var = this.T1;
            if (qh5Var != null) {
                tbb tbbVar = new tbb(this, (byte) 9);
                boolean z3 = qh5Var.c.O;
                boolean z4 = qh5Var.a;
                if (z3) {
                    if (z4) {
                        i6 = 2131745985;
                    } else {
                        i6 = 2131745217;
                    }
                    M0 = fg6.M0(i6, null);
                } else {
                    if (z4) {
                        i3 = 2131745984;
                    } else {
                        i3 = 2131745216;
                    }
                    M0 = fg6.M0(i3, null);
                }
                String str = M0;
                boolean z5 = this.T1.a;
                if (z5) {
                    i4 = svb.q7;
                } else {
                    i4 = svb.Hi;
                }
                if (!z5) {
                    i5 = svb.Di;
                } else {
                    i5 = -1;
                }
                if (!z5) {
                    i8 = svb.Fi;
                }
                K0(tbbVar, str, i4, i5, i8);
                return;
            }
            if (z) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = this.I1;
                if (tL_messages_stickerSet4 != null && (stickerSet5 = tL_messages_stickerSet4.set) != null && stickerSet5.emojis) {
                    i7 = 5;
                } else if (tL_messages_stickerSet4 == null || (stickerSet4 = tL_messages_stickerSet4.set) == null || !stickerSet4.masks) {
                    i7 = 0;
                }
                if (!d0.X[i7]) {
                    d0.D(i7);
                    K0(null, "", -1, -1, -1);
                    return;
                }
            }
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet5 = this.I1;
            if (z) {
                if (tL_messages_stickerSet5 != null && (stickerSet3 = tL_messages_stickerSet5.set) != null && stickerSet3.masks) {
                    ArrayList<TLRPC.Document> arrayList3 = tL_messages_stickerSet5.documents;
                    if (arrayList3 == null) {
                        size4 = 0;
                    } else {
                        size4 = arrayList3.size();
                    }
                    G2 = fg6.G(size4, "AddManyMasksCount", new Object[0]);
                } else if (tL_messages_stickerSet5 != null && (stickerSet2 = tL_messages_stickerSet5.set) != null && stickerSet2.emojis) {
                    ArrayList<TLRPC.Document> arrayList4 = tL_messages_stickerSet5.documents;
                    if (arrayList4 == null) {
                        size3 = 0;
                    } else {
                        size3 = arrayList4.size();
                    }
                    G2 = fg6.G(size3, "AddManyEmojiCount", new Object[0]);
                } else {
                    if (tL_messages_stickerSet5 != null && (arrayList2 = tL_messages_stickerSet5.documents) != null) {
                        i2 = arrayList2.size();
                    } else {
                        i2 = 0;
                    }
                    G2 = fg6.G(i2, "AddManyStickersCount", new Object[0]);
                }
                K0(new tbb(this, (byte) 10), G2, svb.Hi, svb.Di, svb.Fi);
            } else {
                TLRPC.StickerSet stickerSet8 = tL_messages_stickerSet5.set;
                boolean z6 = stickerSet8.creator;
                if (z6) {
                    if (this.H1) {
                        i = 2131751312;
                    } else {
                        i = 2131751179;
                    }
                    G = fg6.M0(i, null);
                } else if (stickerSet8.masks) {
                    G = fg6.G(tL_messages_stickerSet5.documents.size(), "RemoveManyMasksCount", new Object[0]);
                } else {
                    boolean z7 = stickerSet8.emojis;
                    ArrayList<TLRPC.Document> arrayList5 = tL_messages_stickerSet5.documents;
                    if (z7) {
                        G = fg6.G(arrayList5.size(), "RemoveManyEmojiCount", new Object[0]);
                    } else {
                        G = fg6.G(arrayList5.size(), "RemoveManyStickersCount", new Object[0]);
                    }
                }
                String str2 = G;
                if (z6) {
                    K0(new tbb(this, (byte) 11), str2, svb.Hi, svb.Di, svb.Fi);
                } else if (this.I1.set.official) {
                    J0(new tbb(this, (byte) 12), str2, svb.q7);
                } else {
                    J0(new tbb(this, (byte) 13), str2, svb.q7);
                }
            }
            this.j1.f();
            return;
        }
        ArrayList arrayList6 = this.N1;
        if (arrayList6 != null) {
            db6 db6Var = this.m1;
            ArrayList arrayList7 = this.O1;
            if (arrayList7 != null) {
                size = arrayList7.size();
            } else {
                size = arrayList6.size();
            }
            db6Var.setText(fg6.G(size, "Stickers", new Object[0]));
            HashMap hashMap = this.P1;
            if (hashMap != null && !hashMap.isEmpty()) {
                J0(null, fg6.M0(2131748976, null), svb.q5);
                this.p1.setEnabled(false);
                return;
            }
            tbb tbbVar2 = new tbb(this, (byte) 14);
            ArrayList arrayList8 = this.O1;
            if (arrayList8 != null) {
                size2 = arrayList8.size();
            } else {
                size2 = arrayList6.size();
            }
            J0(tbbVar2, fg6.a0("ImportStickers", null, 2131748989, fg6.G(size2, "Stickers", new Object[0])), svb.n5);
            this.p1.setEnabled(true);
            return;
        }
        J0(new tbb(this, (byte) 0), fg6.M0(2131751999, null), svb.n5);
    }

    @Override
    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        x10 x10Var = new x10(this, (byte) 20);
        ViewGroup viewGroup = this.b;
        Drawable[] drawableArr = {this.q0};
        int i = svb.h5;
        arrayList.add(new swb(viewGroup, 0, (Class[]) null, (Paint) null, drawableArr, (rwb) null, i));
        arrayList.add(new swb(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.xj));
        if (this.j1.r.M1 != null) {
            lb4.a(arrayList, x10Var);
        }
        arrayList.add(new swb(this.n1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Cj));
        arrayList.add(new swb(this.p1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        ao aoVar = this.p1;
        int i2 = svb.i6;
        arrayList.add(new swb(aoVar, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb(this.p1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, this.a2));
        arrayList.add(new swb(this.t1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.t1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i2));
        return arrayList;
    }

    public final void P0() {
        if (this.i1.getChildCount() <= 0) {
            L0(this.i1.getPaddingTop());
            return;
        }
        int i = 0;
        View view = null;
        int i2 = -1;
        for (int i3 = 0; i3 < this.i1.getChildCount(); i3++) {
            View childAt = this.i1.getChildAt(i3);
            this.i1.getClass();
            int S = RecyclerView.S(childAt);
            if (i2 == -1 || i2 > S) {
                view = childAt;
                i2 = S;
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
        if (this.U1 != i) {
            L0(i);
        }
    }

    public final void Q0() {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        Point point = ul.q;
        int min = (int) ((Math.min(point.x, point.y) / 2) / ul.p);
        if (this.N1 != null) {
            this.t1.setText(fg6.M0(2131748975, null));
            qwb.X(this.t1, svb.q7, this.H0);
            float f = min;
            this.v1.setLayoutParams(n0f.d(min, f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
            this.w1.setLayoutParams(n0f.d(min, f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
            this.t1.setVisibility(0);
            this.u1.setVisibility(0);
        } else if (this.R1 != null && ((tL_messages_stickerSet = this.I1) == null || !tL_messages_stickerSet.set.masks)) {
            this.t1.setText(fg6.M0(2131745262, null));
            float f2 = min;
            this.v1.setLayoutParams(n0f.d(min, f2, 17, 0.0f, 0.0f, 0.0f, 30.0f));
            this.w1.setLayoutParams(n0f.d(min, f2, 17, 0.0f, 0.0f, 0.0f, 30.0f));
            this.t1.setVisibility(0);
            this.u1.setVisibility(0);
        } else {
            this.t1.setText(fg6.M0(2131751999, null));
            this.v1.setLayoutParams(n0f.e(min, min, 17));
            this.w1.setLayoutParams(n0f.e(min, min, 17));
            this.t1.setVisibility(8);
            this.u1.setVisibility(8);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.n4) {
            j3a j3aVar = this.i1;
            if (j3aVar != null) {
                int childCount = j3aVar.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    this.i1.getChildAt(i3).invalidate();
                }
            }
        } else if (i == yt7.W1) {
            HashMap hashMap = this.P1;
            if (hashMap != null) {
                String str = (String) objArr[0];
                oea oeaVar = (oea) hashMap.get(str);
                if (oeaVar != null) {
                    oeaVar.a(this.a, (TLRPC.InputFile) objArr[1], new vza(this, str, oeaVar, (byte) 12));
                }
            }
        } else if (i == yt7.X1) {
            HashMap hashMap2 = this.P1;
            if (hashMap2 != null) {
                oea oeaVar2 = (oea) hashMap2.remove((String) objArr[0]);
                if (oeaVar2 != null) {
                    H0(oeaVar2);
                }
                if (this.P1.isEmpty()) {
                    O0();
                }
            }
        } else if (i == yt7.z0) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
            if (this.L1 != null) {
                yw6 d0 = yw6.d0(this.a);
                String str2 = this.L1.short_name;
                if (str2 != null) {
                    tL_messages_stickerSet = d0.q0(str2);
                }
                if (tL_messages_stickerSet == null) {
                    tL_messages_stickerSet = d0.p0(this.L1.id);
                }
            }
            if (tL_messages_stickerSet != null && tL_messages_stickerSet != this.I1) {
                this.I1 = tL_messages_stickerSet;
                G0();
            }
            O0();
        }
    }

    @Override
    public void dismiss() {
        super.dismiss();
        this.b2.p(false);
        Runnable runnable = this.i2;
        if (runnable != null) {
            runnable.run();
        }
        if (this.V1 != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.V1, true);
            this.V1 = 0;
        }
        yt7.e().n(this, yt7.n4);
        if (this.N1 != null) {
            ArrayList arrayList = this.O1;
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    oea oeaVar = (oea) this.O1.get(i);
                    if (!oeaVar.c) {
                        df4.H(this.a).b(oeaVar.a, false);
                    }
                    if (oeaVar.e) {
                        new File(oeaVar.a).delete();
                    }
                }
            }
            yt7.f(this.a).n(this, yt7.W1);
            yt7.f(this.a).n(this, yt7.X1);
        }
        yt7.f(this.a).n(this, yt7.z0);
        yt7.e().k(yt7.m1, 4);
    }

    @Override
    public final void l0() {
        super.l0();
        M0(false);
        try {
            int w0 = svb.w0(svb.h5, this.H0);
            if (this.q0 != null && w0 != this.l2) {
                this.l2 = w0;
                o0(w0);
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void n(Runnable runnable) {
        this.i2 = runnable;
    }

    @Override
    public final void onBackPressed() {
        if (ty2.e().E) {
            ty2.e().c();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void onStart() {
        super.onStart();
        z31.a((FrameLayout) this.b, new yy(this, (byte) 20));
    }

    @Override
    public final void onStop() {
        super.onStop();
        z31.h((FrameLayout) this.b);
    }

    @Override
    public final void show() {
        super.show();
        yt7.e().k(yt7.l1, 4);
    }

    @Override
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.G8));
        hashSet.add(Integer.valueOf(svb.I5));
        hashSet.add(Integer.valueOf(svb.F8));
        hashSet.add(Integer.valueOf(svb.E8));
        hashSet.add(Integer.valueOf(svb.yj));
        hashSet.add(Integer.valueOf(svb.l5));
    }

    public final void y0() {
        if (this.I1 != null) {
            TLRPC.TL_messages_stickerSet x0 = qh7.s1(this.a).x0(this.I1);
            this.I1 = x0;
            if (x0 == null) {
                dismiss();
            }
        }
    }

    public final void z0(TextView textView, String str, boolean z) {
        if (z) {
            textView.setText(fg6.M0(2131748982, null));
            qwb.X(textView, svb.w6, this.H0);
            this.g2 = true;
            this.e2 = str;
            return;
        }
        vza vzaVar = this.d2;
        if (vzaVar != null) {
            ul.r(vzaVar);
            this.d2 = null;
            this.e2 = null;
            if (this.f2 != 0) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.f2, true);
            }
        }
        if (TextUtils.isEmpty(str)) {
            textView.setText(fg6.M0(2131748984, null));
            qwb.X(textView, svb.q5, this.H0);
            return;
        }
        this.g2 = false;
        if (str != null) {
            if (!str.startsWith("_") && !str.endsWith("_")) {
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    char charAt = str.charAt(i);
                    if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        textView.setText(fg6.M0(2131748984, null));
                        qwb.X(textView, svb.p7, this.H0);
                        return;
                    }
                }
            } else {
                textView.setText(fg6.M0(2131748980, null));
                qwb.X(textView, svb.p7, this.H0);
                return;
            }
        }
        if (str != null && str.length() >= 5) {
            if (str.length() > 32) {
                textView.setText(fg6.M0(2131748979, null));
                qwb.X(textView, svb.p7, this.H0);
                return;
            }
            textView.setText(fg6.M0(2131748981, null));
            qwb.X(textView, svb.F6, this.H0);
            this.e2 = str;
            vza vzaVar2 = new vza(this, str, textView, (byte) 14);
            this.d2 = vzaVar2;
            ul.f3(vzaVar2, 300L);
            return;
        }
        textView.setText(fg6.M0(2131748978, null));
        qwb.X(textView, svb.p7, this.H0);
    }

    public icb(Context context, String str, ArrayList arrayList, ArrayList arrayList2) {
        super(1, (nvb) null, context, false);
        this.y1 = new AnimatorSet[2];
        this.z1 = new View[2];
        this.Z1 = true;
        this.b2 = new wp((byte) 8);
        this.c2 = new xbb(this);
        F();
        this.D1 = (Activity) context;
        this.N1 = arrayList;
        this.Q1 = str;
        Utilities.e.b(new vza(this, arrayList, arrayList2, (byte) 10));
        E0(context);
    }

    public icb(Context context, e eVar, TLRPC.InputStickerSet inputStickerSet, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, fcb fcbVar, nvb nvbVar) {
        super(1, nvbVar, context, false);
        this.y1 = new AnimatorSet[2];
        this.z1 = new View[2];
        this.Z1 = true;
        this.b2 = new wp((byte) 8);
        this.c2 = new xbb(this);
        F();
        this.R1 = fcbVar;
        this.L1 = inputStickerSet;
        this.I1 = tL_messages_stickerSet;
        this.B1 = eVar;
        G0();
        E0(context);
    }
}
