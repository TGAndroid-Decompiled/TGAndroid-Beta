package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
public final class gc8 extends e implements kr7 {
    public final byte E;
    public boolean F;
    public final boolean G;
    public final boolean H;
    public final ov1 I;
    public byte J;
    public boolean K;
    public m8 L;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout M;
    public a8[] N;
    public FrameLayout O;
    public tv3 P;
    public f56 Q;
    public ImageView R;
    public ec8 S;
    public sb T;
    public View U;
    public final TextPaint V;
    public final RectF W;
    public final Paint X;
    public fc8 Y;
    public Editable a;
    public final HashMap b;
    public final ArrayList c;
    public ArrayList d;
    public final dp e;
    public final kw4 f;
    public boolean h;
    public byte n;
    public ub9 r;
    public c30 s;
    public FrameLayout w;
    public TextView x;
    public boolean y;

    public gc8(int i, boolean z, boolean z2, ov1 ov1Var) {
        super(null);
        this.b = new HashMap();
        this.c = new ArrayList();
        this.d = null;
        this.e = new dp((byte) 4);
        this.f = new kw4(new WeakReference(this), new bt7((byte) 29));
        this.h = false;
        this.n = (byte) 2;
        this.F = true;
        this.K = true;
        this.V = new TextPaint(1);
        this.W = new RectF();
        this.X = new Paint(1);
        this.I = ov1Var;
        this.E = i;
        this.G = z;
        this.H = z2;
    }

    public final void Z(hr6 hr6Var) {
        if (hr6Var != null) {
            ud8 ud8Var = new ud8(0, hr6Var, this.b, this.c, this.E, this.H, this.I, false);
            Editable text = this.P.getText();
            this.a = text;
            ud8Var.d = text;
            tv3 tv3Var = ud8Var.e0;
            if (tv3Var != null) {
                tv3Var.setText(text);
            }
            ud8Var.t0 = new eo3(this, (byte) 24);
            ud8Var.k0(this.J, this.K);
            presentFragment(ud8Var);
            return;
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        boolean z = this.G;
        byte b = this.E;
        boolean z2 = this.H;
        if (z) {
            ce8 ce8Var = new ce8(hashMap, arrayList, b, z2, this.I);
            Editable text2 = this.P.getText();
            this.a = text2;
            ud8 ud8Var2 = ce8Var.a;
            if (ud8Var2 != null) {
                ud8Var2.d = text2;
                tv3 tv3Var2 = ud8Var2.e0;
                if (tv3Var2 != null) {
                    tv3Var2.setText(text2);
                }
            }
            dc8 dc8Var = new dc8(this, hashMap, arrayList, (byte) 1);
            ud8Var2.t0 = dc8Var;
            ud8 ud8Var3 = ce8Var.b;
            ud8Var3.t0 = dc8Var;
            ud8Var2.u0 = new sq3(ce8Var);
            ud8Var3.u0 = new th4(ce8Var, (byte) 28);
            byte b2 = this.J;
            boolean z3 = this.K;
            ud8Var2.k0(b2, z3);
            ud8Var3.k0(b2, z3);
            presentFragment(ce8Var);
            return;
        }
        ud8 ud8Var4 = new ud8(0, hr6Var, hashMap, arrayList, b, z2, this.I, false);
        Editable text3 = this.P.getText();
        this.a = text3;
        ud8Var4.d = text3;
        tv3 tv3Var3 = ud8Var4.e0;
        if (tv3Var3 != null) {
            tv3Var3.setText(text3);
        }
        ud8Var4.t0 = new dc8(this, hashMap, arrayList, (byte) 0);
        ud8Var4.k0(this.J, this.K);
        presentFragment(ud8Var4);
    }

    public final void a0(HashMap hashMap, ArrayList arrayList, boolean z, int i) {
        if (!hashMap.isEmpty() && this.Y != null && !this.y) {
            this.y = true;
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                Object obj = hashMap.get(arrayList.get(i2));
                ?? obj2 = new Object();
                arrayList2.add(obj2);
                String str = null;
                if (obj instanceof rr6) {
                    rr6 rr6Var = (rr6) obj;
                    String str2 = rr6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = rr6Var.I;
                    }
                    obj2.e = rr6Var.c;
                    obj2.f = rr6Var.g;
                    obj2.k = rr6Var.s;
                    obj2.o = rr6Var.b;
                    CharSequence charSequence = rr6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = rr6Var.n;
                    obj2.j = rr6Var.r;
                    obj2.h = rr6Var.x;
                } else if (obj instanceof vr6) {
                    vr6 vr6Var = (vr6) obj;
                    String str3 = vr6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = vr6Var;
                    }
                    obj2.e = vr6Var.c;
                    obj2.f = vr6Var.g;
                    obj2.k = vr6Var.s;
                    CharSequence charSequence2 = vr6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = vr6Var.n;
                    obj2.j = vr6Var.r;
                    obj2.h = vr6Var.x;
                    TLRPC.BotInlineResult botInlineResult = vr6Var.N;
                    if (botInlineResult != null && vr6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = vr6Var.O;
                    }
                    System.currentTimeMillis();
                }
            }
            this.Y.d(arrayList2);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(etb.da));
    }

    public final void b0(boolean z) {
        boolean z2;
        Integer num;
        float f;
        float f2;
        float f3;
        float f4;
        float M;
        if (this.O.getTag() != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z == z2) {
            return;
        }
        FrameLayout frameLayout = this.O;
        if (z) {
            num = 1;
        } else {
            num = null;
        }
        frameLayout.setTag(num);
        if (this.P.getEditText().isFocused()) {
            gl.u1(this.P.getEditText());
        }
        this.P.m(true);
        FrameLayout frameLayout2 = this.O;
        if (z) {
            frameLayout2.setVisibility(0);
            this.Q.setVisibility(0);
        } else {
            frameLayout2.setVisibility(4);
            this.Q.setVisibility(4);
        }
        f56 f56Var = this.Q;
        float f5 = 0.2f;
        float f6 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.2f;
        }
        f56Var.setScaleX(f);
        f56 f56Var2 = this.Q;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.2f;
        }
        f56Var2.setScaleY(f2);
        f56 f56Var3 = this.Q;
        float f7 = 0.0f;
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        f56Var3.setAlpha(f3);
        sb sbVar = this.T;
        if (z) {
            f4 = 1.0f;
        } else {
            f4 = 0.2f;
        }
        sbVar.setScaleX(f4);
        sb sbVar2 = this.T;
        if (z) {
            f5 = 1.0f;
        }
        sbVar2.setScaleY(f5);
        sb sbVar3 = this.T;
        if (!z) {
            f6 = 0.0f;
        }
        sbVar3.setAlpha(f6);
        FrameLayout frameLayout3 = this.O;
        if (z) {
            M = 0.0f;
        } else {
            M = gl.M(48.0f);
        }
        frameLayout3.setTranslationY(M);
        View view = this.U;
        if (!z) {
            f7 = gl.M(48.0f);
        }
        view.setTranslationY(f7);
    }

    @Override
    public final View createView(Context context) {
        ArrayList arrayList;
        a aVar = this.actionBar;
        int i = etb.h5;
        cub.h(i, null, aVar);
        a aVar2 = this.actionBar;
        int i2 = etb.j5;
        cub.l(aVar2, 5, i2, null);
        cub.l(this.actionBar, 1, i2, null);
        cub.l(this.actionBar, 3, etb.I5, null);
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setActionBarMenuOnItemClick(new dv5(this, (byte) 18));
        r6 x = this.actionBar.x();
        if (this.F) {
            x.a(2, 2131232506).setContentDescription(ue6.M0(2131745554, null));
        }
        r7 a = x.a(0, 2131231250);
        a.setContentDescription(ue6.M0(2131754834, null));
        a.e(1, 2131232273, ue6.M0(2131747513, null));
        ec8 ec8Var = new ec8(this, context);
        this.S = ec8Var;
        cub.h(i, null, ec8Var);
        this.fragmentView = this.S;
        this.actionBar.setTitle(ue6.M0(2131750437, null));
        ub9 ub9Var = new ub9(context, null);
        this.r = ub9Var;
        ub9Var.setPadding(gl.M(6.0f), gl.M(4.0f), gl.M(6.0f), gl.M(54.0f));
        this.r.setClipToPadding(false);
        this.r.setHorizontalScrollBarEnabled(false);
        this.r.setVerticalScrollBarEnabled(false);
        this.r.setLayoutManager(new a86(1, false));
        this.r.setDrawingCacheEnabled(false);
        this.S.addView(this.r, vxe.e(-1, -1, 51));
        ub9 ub9Var2 = this.r;
        c30 c30Var = new c30(this, context, (byte) 10);
        this.s = c30Var;
        ub9Var2.setAdapter(c30Var);
        cub.H(this.r, i, null);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-8355712);
        this.x.setTextSize(1, 20.0f);
        this.x.setGravity(17);
        this.x.setVisibility(8);
        this.x.setText(ue6.M0(2131747901, null));
        this.S.addView(this.x, vxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.x.setOnTouchListener(new q02((byte) 18));
        FrameLayout frameLayout = new FrameLayout(context);
        this.w = frameLayout;
        frameLayout.setVisibility(8);
        this.S.addView(this.w, vxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        radialProgressView.setProgressColor(-11371101);
        this.w.addView(radialProgressView, vxe.e(-2, -2, 17));
        View view = new View(context);
        this.U = view;
        view.setBackgroundResource(2131231244);
        this.U.setTranslationY(gl.M(48.0f));
        this.S.addView(this.U, vxe.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.O = frameLayout2;
        cub.h(i, null, frameLayout2);
        this.O.setVisibility(4);
        this.O.setTranslationY(gl.M(48.0f));
        this.S.addView(this.O, vxe.e(-1, 48, 83));
        this.O.setOnTouchListener(new q02((byte) 19));
        tv3 tv3Var = this.P;
        if (tv3Var != null) {
            tv3Var.q();
        }
        this.P = new tv3(context, this.S, null, 1, false, null);
        this.P.setFilters(new InputFilter[]{new InputFilter.LengthFilter(fg7.s1(dgc.t0).H0())});
        this.P.setHint(ue6.M0(2131754447, null));
        fv3 editText = this.P.getEditText();
        editText.setMaxLines(1);
        editText.setSingleLine(true);
        this.O.addView(this.P, vxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
        Editable editable = this.a;
        if (editable != null) {
            this.P.setText(editable);
        }
        f56 f56Var = new f56((byte) 7, context, this);
        this.Q = f56Var;
        f56Var.setFocusable(true);
        this.Q.setFocusableInTouchMode(true);
        this.Q.setVisibility(4);
        this.Q.setScaleX(0.2f);
        this.Q.setScaleY(0.2f);
        this.Q.setAlpha(0.0f);
        this.S.addView(this.Q, vxe.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        this.R = new ImageView(context);
        this.R.setBackgroundDrawable(etb.h0(gl.M(56.0f), etb.w0(null, etb.S5, false), etb.w0(null, etb.T5, false)));
        this.R.setImageResource(2131230879);
        this.R.setImportantForAccessibility(2);
        cub.s(this.R, etb.U5, null, PorterDuff.Mode.MULTIPLY);
        this.R.setScaleType(ImageView.ScaleType.CENTER);
        this.R.setOutlineProvider(new xi((byte) 8));
        this.Q.addView(this.R, vxe.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
        this.R.setOnClickListener(new yu7(this, (byte) 10));
        this.R.setOnLongClickListener(new xs(this, (byte) 8));
        TextPaint textPaint = this.V;
        textPaint.setTextSize(gl.M(12.0f));
        textPaint.setTypeface(gl.o());
        sb sbVar = new sb((byte) 25, context, this);
        this.T = sbVar;
        sbVar.setAlpha(0.0f);
        this.T.setScaleX(0.2f);
        this.T.setScaleY(0.2f);
        this.S.addView(this.T, vxe.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
        if (this.E != 0) {
            this.P.setVisibility(8);
        }
        if (this.h && ((arrayList = this.d) == null || arrayList.isEmpty())) {
            this.w.setVisibility(0);
            this.r.setEmptyView(null);
        } else {
            this.w.setVisibility(8);
            this.r.setEmptyView(this.x);
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.s) {
            removeSelfFromStack(true);
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eub(this.r, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.X9));
        return arrayList;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        tv3 tv3Var = this.P;
        if (tv3Var != null && tv3Var.e) {
            if (z) {
                tv3Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ub9 ub9Var = this.r;
        if (ub9Var != null) {
            ub9Var.getViewTreeObserver().addOnPreDrawListener(new fb(this, (byte) 8));
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        ArrayList arrayList;
        nw4 a = nw4.a();
        ArrayList arrayList2 = a.c;
        kw4 kw4Var = this.f;
        if (!arrayList2.contains(kw4Var)) {
            arrayList2.add(kw4Var);
        }
        jw4 jw4Var = a.d;
        boolean z = false;
        cc8 cc8Var = new cc8(this, (byte) 0);
        dp dpVar = this.e;
        dpVar.q(jw4Var, cc8Var);
        if (((jw4) dpVar.b) != null) {
            byte b = this.E;
            if (b != 1 && b != 2 && b != 10 && this.F) {
                arrayList = (ArrayList) dpVar.d;
            } else {
                arrayList = (ArrayList) dpVar.e;
            }
        } else {
            arrayList = null;
        }
        this.d = arrayList;
        if (arrayList == null) {
            z = true;
        }
        this.h = z;
        a.b(this.classGuid);
        or7.f(this.currentAccount).b(this, or7.s);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        tv3 tv3Var = this.P;
        if (tv3Var != null) {
            tv3Var.q();
        }
        nw4.a().c(this.f);
        or7.f(this.currentAccount).n(this, or7.s);
        super.onFragmentDestroy();
    }

    @Override
    public final void onResume() {
        super.onResume();
        c30 c30Var = this.s;
        if (c30Var != null) {
            c30Var.f();
        }
        tv3 tv3Var = this.P;
        if (tv3Var != null) {
            tv3Var.v();
        }
        ub9 ub9Var = this.r;
        if (ub9Var != null) {
            ub9Var.getViewTreeObserver().addOnPreDrawListener(new fb(this, (byte) 8));
        }
    }
}
