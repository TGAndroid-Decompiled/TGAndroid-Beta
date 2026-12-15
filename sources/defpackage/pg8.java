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
public final class pg8 extends e implements qv7 {
    public final byte E;
    public boolean F;
    public final boolean G;
    public final boolean H;
    public final gw1 I;
    public byte J;
    public boolean K;
    public o8 L;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout M;
    public c8[] N;
    public FrameLayout O;
    public mx3 P;
    public v86 Q;
    public ImageView R;
    public ng8 S;
    public wb T;
    public View U;
    public final TextPaint V;
    public final RectF W;
    public final Paint X;
    public og8 Y;
    public Editable a;
    public final HashMap b;
    public final ArrayList c;
    public ArrayList d;
    public final eq e;
    public final py4 f;
    public boolean h;
    public byte n;
    public gg9 r;
    public t82 s;
    public FrameLayout w;
    public TextView x;
    public boolean y;

    public pg8(int i, boolean z, boolean z2, gw1 gw1Var) {
        super(null);
        this.b = new HashMap();
        this.c = new ArrayList();
        this.d = null;
        this.e = new eq((byte) 4);
        this.f = new py4(new WeakReference(this), new ld8((byte) 4));
        this.h = false;
        this.n = (byte) 2;
        this.F = true;
        this.K = true;
        this.V = new TextPaint(1);
        this.W = new RectF();
        this.X = new Paint(1);
        this.I = gw1Var;
        this.E = i;
        this.G = z;
        this.H = z2;
    }

    public final void a0(lu6 lu6Var) {
        if (lu6Var != null) {
            ci8 ci8Var = new ci8(0, lu6Var, this.b, this.c, this.E, this.H, this.I, false);
            Editable text = this.P.getText();
            this.a = text;
            ci8Var.d = text;
            mx3 mx3Var = ci8Var.e0;
            if (mx3Var != null) {
                mx3Var.setText(text);
            }
            ci8Var.t0 = new pd3(this, (byte) 27);
            ci8Var.l0(this.J, this.K);
            presentFragment(ci8Var);
            return;
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        boolean z = this.G;
        byte b = this.E;
        boolean z2 = this.H;
        if (z) {
            ki8 ki8Var = new ki8(hashMap, arrayList, b, z2, this.I);
            Editable text2 = this.P.getText();
            this.a = text2;
            ci8 ci8Var2 = ki8Var.a;
            if (ci8Var2 != null) {
                ci8Var2.d = text2;
                mx3 mx3Var2 = ci8Var2.e0;
                if (mx3Var2 != null) {
                    mx3Var2.setText(text2);
                }
            }
            mg8 mg8Var = new mg8(this, hashMap, arrayList, (byte) 1);
            ci8Var2.t0 = mg8Var;
            ci8 ci8Var3 = ki8Var.b;
            ci8Var3.t0 = mg8Var;
            ci8Var2.u0 = new xl4(ki8Var, (byte) 27);
            ci8Var3.u0 = new yl4(ki8Var, (byte) 26);
            byte b2 = this.J;
            boolean z3 = this.K;
            ci8Var2.l0(b2, z3);
            ci8Var3.l0(b2, z3);
            presentFragment(ki8Var);
            return;
        }
        ci8 ci8Var4 = new ci8(0, lu6Var, hashMap, arrayList, b, z2, this.I, false);
        Editable text3 = this.P.getText();
        this.a = text3;
        ci8Var4.d = text3;
        mx3 mx3Var3 = ci8Var4.e0;
        if (mx3Var3 != null) {
            mx3Var3.setText(text3);
        }
        ci8Var4.t0 = new mg8(this, hashMap, arrayList, (byte) 0);
        ci8Var4.l0(this.J, this.K);
        presentFragment(ci8Var4);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(gyb.X9));
    }

    public final void b0(HashMap hashMap, ArrayList arrayList, boolean z, int i) {
        if (!hashMap.isEmpty() && this.Y != null && !this.y) {
            this.y = true;
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                Object obj = hashMap.get(arrayList.get(i2));
                ?? obj2 = new Object();
                arrayList2.add(obj2);
                String str = null;
                if (obj instanceof wu6) {
                    wu6 wu6Var = (wu6) obj;
                    String str2 = wu6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = wu6Var.I;
                    }
                    obj2.e = wu6Var.c;
                    obj2.f = wu6Var.g;
                    obj2.k = wu6Var.s;
                    obj2.o = wu6Var.b;
                    CharSequence charSequence = wu6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = wu6Var.n;
                    obj2.j = wu6Var.r;
                    obj2.h = wu6Var.x;
                } else if (obj instanceof av6) {
                    av6 av6Var = (av6) obj;
                    String str3 = av6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = av6Var;
                    }
                    obj2.e = av6Var.c;
                    obj2.f = av6Var.g;
                    obj2.k = av6Var.s;
                    CharSequence charSequence2 = av6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = av6Var.n;
                    obj2.j = av6Var.r;
                    obj2.h = av6Var.x;
                    TLRPC.BotInlineResult botInlineResult = av6Var.N;
                    if (botInlineResult != null && av6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = av6Var.O;
                    }
                    System.currentTimeMillis();
                }
            }
            this.Y.f(arrayList2);
        }
    }

    public final void c0(boolean z) {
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
        v86 v86Var = this.Q;
        float f5 = 0.2f;
        float f6 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.2f;
        }
        v86Var.setScaleX(f);
        v86 v86Var2 = this.Q;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.2f;
        }
        v86Var2.setScaleY(f2);
        v86 v86Var3 = this.Q;
        float f7 = 0.0f;
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        v86Var3.setAlpha(f3);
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
        int i = gyb.b5;
        izb.h(i, null, aVar);
        a aVar2 = this.actionBar;
        int i2 = gyb.d5;
        izb.l(aVar2, 5, i2, null);
        izb.l(this.actionBar, 1, i2, null);
        izb.l(this.actionBar, 3, gyb.C5, null);
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setActionBarMenuOnItemClick(new qy5(this, (byte) 18));
        s6 x = this.actionBar.x();
        if (this.F) {
            x.a(2, 2131232512).setContentDescription(ki6.M0(2131745476, null));
        }
        t7 a = x.a(0, 2131231250);
        a.setContentDescription(ki6.M0(2131754834, null));
        a.e(1, 2131232275, ki6.M0(2131747438, null));
        ng8 ng8Var = new ng8(this, context);
        this.S = ng8Var;
        izb.h(i, null, ng8Var);
        this.fragmentView = this.S;
        this.actionBar.setTitle(ki6.M0(2131750435, null));
        gg9 gg9Var = new gg9(context, null);
        this.r = gg9Var;
        gg9Var.setPadding(bm.M(6.0f), bm.M(4.0f), bm.M(6.0f), bm.M(54.0f));
        this.r.setClipToPadding(false);
        this.r.setHorizontalScrollBarEnabled(false);
        this.r.setVerticalScrollBarEnabled(false);
        this.r.setLayoutManager(new qb6(1, false));
        this.r.setDrawingCacheEnabled(false);
        this.S.addView(this.r, l3f.e(-1, -1, 51));
        gg9 gg9Var2 = this.r;
        t82 t82Var = new t82(this, context, (byte) 9);
        this.s = t82Var;
        gg9Var2.setAdapter(t82Var);
        izb.H(this.r, i, null);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-8355712);
        this.x.setTextSize(1, 20.0f);
        this.x.setGravity(17);
        this.x.setVisibility(8);
        this.x.setText(ki6.M0(2131747826, null));
        this.S.addView(this.x, l3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.x.setOnTouchListener(new y52((byte) 14));
        FrameLayout frameLayout = new FrameLayout(context);
        this.w = frameLayout;
        frameLayout.setVisibility(8);
        this.S.addView(this.w, l3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        radialProgressView.setProgressColor(-11371101);
        this.w.addView(radialProgressView, l3f.e(-2, -2, 17));
        View view = new View(context);
        this.U = view;
        view.setBackgroundResource(2131231244);
        this.U.setTranslationY(bm.M(48.0f));
        this.S.addView(this.U, l3f.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.O = frameLayout2;
        izb.h(i, null, frameLayout2);
        this.O.setVisibility(4);
        this.O.setTranslationY(bm.M(48.0f));
        this.S.addView(this.O, l3f.e(-1, 48, 83));
        this.O.setOnTouchListener(new y52((byte) 15));
        mx3 mx3Var = this.P;
        if (mx3Var != null) {
            mx3Var.q();
        }
        this.P = new mx3(context, this.S, null, 1, false, null);
        this.P.setFilters(new InputFilter[]{new InputFilter.LengthFilter(oj7.s1(ilc.t0).H0())});
        this.P.setHint(ki6.M0(2131754447, null));
        yw3 editText = this.P.getEditText();
        editText.setMaxLines(1);
        editText.setSingleLine(true);
        this.O.addView(this.P, l3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
        Editable editable = this.a;
        if (editable != null) {
            this.P.setText(editable);
        }
        v86 v86Var = new v86((byte) 7, context, this);
        this.Q = v86Var;
        v86Var.setFocusable(true);
        this.Q.setFocusableInTouchMode(true);
        this.Q.setVisibility(4);
        this.Q.setScaleX(0.2f);
        this.Q.setScaleY(0.2f);
        this.Q.setAlpha(0.0f);
        this.S.addView(this.Q, l3f.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        this.R = new ImageView(context);
        this.R.setBackgroundDrawable(gyb.f0(bm.M(56.0f), gyb.v0(null, gyb.M5, false), gyb.v0(null, gyb.N5, false)));
        this.R.setImageResource(2131230879);
        this.R.setImportantForAccessibility(2);
        izb.s(this.R, gyb.O5, null, PorterDuff.Mode.MULTIPLY);
        this.R.setScaleType(ImageView.ScaleType.CENTER);
        this.R.setOutlineProvider(new sj((byte) 8));
        this.Q.addView(this.R, l3f.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
        this.R.setOnClickListener(new gc7(this, (byte) 14));
        this.R.setOnLongClickListener(new yt(this, (byte) 8));
        TextPaint textPaint = this.V;
        textPaint.setTextSize(bm.M(12.0f));
        textPaint.setTypeface(bm.o());
        wb wbVar = new wb((byte) 25, context, this);
        this.T = wbVar;
        wbVar.setAlpha(0.0f);
        this.T.setScaleX(0.2f);
        this.T.setScaleY(0.2f);
        this.S.addView(this.T, l3f.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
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
        if (i == uv7.s) {
            removeSelfFromStack(true);
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new kzb(this.r, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.R9));
        return arrayList;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        mx3 mx3Var = this.P;
        if (mx3Var != null && mx3Var.e) {
            if (z) {
                mx3Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        gg9 gg9Var = this.r;
        if (gg9Var != null) {
            gg9Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 7));
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        ArrayList arrayList;
        sy4 a = sy4.a();
        ArrayList arrayList2 = a.c;
        py4 py4Var = this.f;
        if (!arrayList2.contains(py4Var)) {
            arrayList2.add(py4Var);
        }
        oy4 oy4Var = a.d;
        boolean z = false;
        lg8 lg8Var = new lg8(this, (byte) 0);
        eq eqVar = this.e;
        eqVar.q(oy4Var, lg8Var);
        if (((oy4) eqVar.b) != null) {
            byte b = this.E;
            if (b != 1 && b != 2 && b != 10 && this.F) {
                arrayList = (ArrayList) eqVar.d;
            } else {
                arrayList = (ArrayList) eqVar.e;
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
        uv7.f(this.currentAccount).b(this, uv7.s);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        mx3 mx3Var = this.P;
        if (mx3Var != null) {
            mx3Var.q();
        }
        sy4.a().c(this.f);
        uv7.f(this.currentAccount).n(this, uv7.s);
        super.onFragmentDestroy();
    }

    @Override
    public final void onResume() {
        super.onResume();
        t82 t82Var = this.s;
        if (t82Var != null) {
            t82Var.f();
        }
        mx3 mx3Var = this.P;
        if (mx3Var != null) {
            mx3Var.v();
        }
        gg9 gg9Var = this.r;
        if (gg9Var != null) {
            gg9Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 7));
        }
    }
}
