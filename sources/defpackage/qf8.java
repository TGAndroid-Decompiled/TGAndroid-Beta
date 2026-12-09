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
public final class qf8 extends e implements zu7 {
    public final byte E;
    public boolean F;
    public final boolean G;
    public final boolean H;
    public final kw1 I;
    public byte J;
    public boolean K;
    public o8 L;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout M;
    public c8[] N;
    public FrameLayout O;
    public xw3 P;
    public i46 Q;
    public ImageView R;
    public of8 S;
    public wb T;
    public View U;
    public final TextPaint V;
    public final RectF W;
    public final Paint X;
    public pf8 Y;
    public Editable a;
    public final HashMap b;
    public final ArrayList c;
    public ArrayList d;
    public final dq e;
    public final yx4 f;
    public boolean h;
    public byte n;
    public hf9 r;
    public a40 s;
    public FrameLayout w;
    public TextView x;
    public boolean y;

    public qf8(int i, boolean z, boolean z2, kw1 kw1Var) {
        super(null);
        this.b = new HashMap();
        this.c = new ArrayList();
        this.d = null;
        this.e = new dq((byte) 4);
        this.f = new yx4(new WeakReference(this), new mc8((byte) 3));
        this.h = false;
        this.n = (byte) 2;
        this.F = true;
        this.K = true;
        this.V = new TextPaint(1);
        this.W = new RectF();
        this.X = new Paint(1);
        this.I = kw1Var;
        this.E = i;
        this.G = z;
        this.H = z2;
    }

    public final void Z(xt6 xt6Var) {
        if (xt6Var != null) {
            eh8 eh8Var = new eh8(0, xt6Var, this.b, this.c, this.E, this.H, this.I, false);
            Editable text = this.P.getText();
            this.a = text;
            eh8Var.d = text;
            xw3 xw3Var = eh8Var.e0;
            if (xw3Var != null) {
                xw3Var.setText(text);
            }
            eh8Var.t0 = new tm4(this, (byte) 21);
            eh8Var.k0(this.J, this.K);
            presentFragment(eh8Var);
            return;
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        boolean z = this.G;
        byte b = this.E;
        boolean z2 = this.H;
        if (z) {
            mh8 mh8Var = new mh8(hashMap, arrayList, b, z2, this.I);
            Editable text2 = this.P.getText();
            this.a = text2;
            eh8 eh8Var2 = mh8Var.a;
            if (eh8Var2 != null) {
                eh8Var2.d = text2;
                xw3 xw3Var2 = eh8Var2.e0;
                if (xw3Var2 != null) {
                    xw3Var2.setText(text2);
                }
            }
            nf8 nf8Var = new nf8(this, hashMap, arrayList, (byte) 1);
            eh8Var2.t0 = nf8Var;
            eh8 eh8Var3 = mh8Var.b;
            eh8Var3.t0 = nf8Var;
            eh8Var2.u0 = new wr3(mh8Var, (byte) 28);
            eh8Var3.u0 = new so4(mh8Var, (byte) 25);
            byte b2 = this.J;
            boolean z3 = this.K;
            eh8Var2.k0(b2, z3);
            eh8Var3.k0(b2, z3);
            presentFragment(mh8Var);
            return;
        }
        eh8 eh8Var4 = new eh8(0, xt6Var, hashMap, arrayList, b, z2, this.I, false);
        Editable text3 = this.P.getText();
        this.a = text3;
        eh8Var4.d = text3;
        xw3 xw3Var3 = eh8Var4.e0;
        if (xw3Var3 != null) {
            xw3Var3.setText(text3);
        }
        eh8Var4.t0 = new nf8(this, hashMap, arrayList, (byte) 0);
        eh8Var4.k0(this.J, this.K);
        presentFragment(eh8Var4);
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
                if (obj instanceof hu6) {
                    hu6 hu6Var = (hu6) obj;
                    String str2 = hu6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = hu6Var.I;
                    }
                    obj2.e = hu6Var.c;
                    obj2.f = hu6Var.g;
                    obj2.k = hu6Var.s;
                    obj2.o = hu6Var.b;
                    CharSequence charSequence = hu6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = hu6Var.n;
                    obj2.j = hu6Var.r;
                    obj2.h = hu6Var.x;
                } else if (obj instanceof lu6) {
                    lu6 lu6Var = (lu6) obj;
                    String str3 = lu6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = lu6Var;
                    }
                    obj2.e = lu6Var.c;
                    obj2.f = lu6Var.g;
                    obj2.k = lu6Var.s;
                    CharSequence charSequence2 = lu6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = lu6Var.n;
                    obj2.j = lu6Var.r;
                    obj2.h = lu6Var.x;
                    TLRPC.BotInlineResult botInlineResult = lu6Var.N;
                    if (botInlineResult != null && lu6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = lu6Var.O;
                    }
                    System.currentTimeMillis();
                }
            }
            this.Y.i(arrayList2);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.da));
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
            bm.w1(this.P.getEditText());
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
        i46 i46Var = this.Q;
        float f5 = 0.2f;
        float f6 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.2f;
        }
        i46Var.setScaleX(f);
        i46 i46Var2 = this.Q;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.2f;
        }
        i46Var2.setScaleY(f2);
        i46 i46Var3 = this.Q;
        float f7 = 0.0f;
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        i46Var3.setAlpha(f3);
        wb wbVar = this.T;
        if (z) {
            f4 = 1.0f;
        } else {
            f4 = 0.2f;
        }
        wbVar.setScaleX(f4);
        wb wbVar2 = this.T;
        if (z) {
            f5 = 1.0f;
        }
        wbVar2.setScaleY(f5);
        wb wbVar3 = this.T;
        if (!z) {
            f6 = 0.0f;
        }
        wbVar3.setAlpha(f6);
        FrameLayout frameLayout3 = this.O;
        if (z) {
            M = 0.0f;
        } else {
            M = bm.M(48.0f);
        }
        frameLayout3.setTranslationY(M);
        View view = this.U;
        if (!z) {
            f7 = bm.M(48.0f);
        }
        view.setTranslationY(f7);
    }

    @Override
    public final View createView(Context context) {
        ArrayList arrayList;
        a aVar = this.actionBar;
        int i = nwb.h5;
        lxb.h(i, null, aVar);
        a aVar2 = this.actionBar;
        int i2 = nwb.j5;
        lxb.l(aVar2, 5, i2, null);
        lxb.l(this.actionBar, 1, i2, null);
        lxb.l(this.actionBar, 3, nwb.I5, null);
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setActionBarMenuOnItemClick(new rx5(this, (byte) 18));
        s6 x = this.actionBar.x();
        if (this.F) {
            x.a(2, 2131232512).setContentDescription(kh6.M0(2131745500, null));
        }
        t7 a = x.a(0, 2131231250);
        a.setContentDescription(kh6.M0(2131754834, null));
        a.e(1, 2131232275, kh6.M0(2131747462, null));
        of8 of8Var = new of8(this, context);
        this.S = of8Var;
        lxb.h(i, null, of8Var);
        this.fragmentView = this.S;
        this.actionBar.setTitle(kh6.M0(2131750438, null));
        hf9 hf9Var = new hf9(context, null);
        this.r = hf9Var;
        hf9Var.setPadding(bm.M(6.0f), bm.M(4.0f), bm.M(6.0f), bm.M(54.0f));
        this.r.setClipToPadding(false);
        this.r.setHorizontalScrollBarEnabled(false);
        this.r.setVerticalScrollBarEnabled(false);
        this.r.setLayoutManager(new ra6(1, false));
        this.r.setDrawingCacheEnabled(false);
        this.S.addView(this.r, k1f.e(-1, -1, 51));
        hf9 hf9Var2 = this.r;
        a40 a40Var = new a40(this, context, (byte) 10);
        this.s = a40Var;
        hf9Var2.setAdapter(a40Var);
        lxb.H(this.r, i, null);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-8355712);
        this.x.setTextSize(1, 20.0f);
        this.x.setGravity(17);
        this.x.setVisibility(8);
        this.x.setText(kh6.M0(2131747850, null));
        this.S.addView(this.x, k1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.x.setOnTouchListener(new m12((byte) 18));
        FrameLayout frameLayout = new FrameLayout(context);
        this.w = frameLayout;
        frameLayout.setVisibility(8);
        this.S.addView(this.w, k1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        radialProgressView.setProgressColor(-11371101);
        this.w.addView(radialProgressView, k1f.e(-2, -2, 17));
        View view = new View(context);
        this.U = view;
        view.setBackgroundResource(2131231244);
        this.U.setTranslationY(bm.M(48.0f));
        this.S.addView(this.U, k1f.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.O = frameLayout2;
        lxb.h(i, null, frameLayout2);
        this.O.setVisibility(4);
        this.O.setTranslationY(bm.M(48.0f));
        this.S.addView(this.O, k1f.e(-1, 48, 83));
        this.O.setOnTouchListener(new m12((byte) 19));
        xw3 xw3Var = this.P;
        if (xw3Var != null) {
            xw3Var.q();
        }
        this.P = new xw3(context, this.S, null, 1, false, null);
        this.P.setFilters(new InputFilter[]{new InputFilter.LengthFilter(xi7.s1(njc.t0).H0())});
        this.P.setHint(kh6.M0(2131754447, null));
        jw3 editText = this.P.getEditText();
        editText.setMaxLines(1);
        editText.setSingleLine(true);
        this.O.addView(this.P, k1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
        Editable editable = this.a;
        if (editable != null) {
            this.P.setText(editable);
        }
        i46 i46Var = new i46((byte) 8, context, this);
        this.Q = i46Var;
        i46Var.setFocusable(true);
        this.Q.setFocusableInTouchMode(true);
        this.Q.setVisibility(4);
        this.Q.setScaleX(0.2f);
        this.Q.setScaleY(0.2f);
        this.Q.setAlpha(0.0f);
        this.S.addView(this.Q, k1f.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        this.R = new ImageView(context);
        this.R.setBackgroundDrawable(nwb.h0(bm.M(56.0f), nwb.x0(null, nwb.S5, false), nwb.x0(null, nwb.T5, false)));
        this.R.setImageResource(2131230879);
        this.R.setImportantForAccessibility(2);
        lxb.s(this.R, nwb.U5, null, PorterDuff.Mode.MULTIPLY);
        this.R.setScaleType(ImageView.ScaleType.CENTER);
        this.R.setOutlineProvider(new sj((byte) 8));
        this.Q.addView(this.R, k1f.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
        this.R.setOnClickListener(new sc7(this, (byte) 13));
        this.R.setOnLongClickListener(new xt(this, (byte) 8));
        TextPaint textPaint = this.V;
        textPaint.setTextSize(bm.M(12.0f));
        textPaint.setTypeface(bm.o());
        wb wbVar = new wb((byte) 25, context, this);
        this.T = wbVar;
        wbVar.setAlpha(0.0f);
        this.T.setScaleX(0.2f);
        this.T.setScaleY(0.2f);
        this.S.addView(this.T, k1f.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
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
        if (i == dv7.s) {
            removeSelfFromStack(true);
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new nxb(this.r, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.X9));
        return arrayList;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        xw3 xw3Var = this.P;
        if (xw3Var != null && xw3Var.e) {
            if (z) {
                xw3Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        hf9 hf9Var = this.r;
        if (hf9Var != null) {
            hf9Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 8));
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        ArrayList arrayList;
        by4 a = by4.a();
        ArrayList arrayList2 = a.c;
        yx4 yx4Var = this.f;
        if (!arrayList2.contains(yx4Var)) {
            arrayList2.add(yx4Var);
        }
        xx4 xx4Var = a.d;
        boolean z = false;
        mf8 mf8Var = new mf8(this, (byte) 0);
        dq dqVar = this.e;
        dqVar.q(xx4Var, mf8Var);
        if (((xx4) dqVar.b) != null) {
            byte b = this.E;
            if (b != 1 && b != 2 && b != 10 && this.F) {
                arrayList = (ArrayList) dqVar.d;
            } else {
                arrayList = (ArrayList) dqVar.e;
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
        dv7.f(this.currentAccount).b(this, dv7.s);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        xw3 xw3Var = this.P;
        if (xw3Var != null) {
            xw3Var.q();
        }
        by4.a().c(this.f);
        dv7.f(this.currentAccount).n(this, dv7.s);
        super.onFragmentDestroy();
    }

    @Override
    public final void onResume() {
        super.onResume();
        a40 a40Var = this.s;
        if (a40Var != null) {
            a40Var.f();
        }
        xw3 xw3Var = this.P;
        if (xw3Var != null) {
            xw3Var.v();
        }
        hf9 hf9Var = this.r;
        if (hf9Var != null) {
            hf9Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 8));
        }
    }
}
