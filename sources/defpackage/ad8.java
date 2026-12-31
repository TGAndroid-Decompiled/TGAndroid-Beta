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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
public final class ad8 extends e implements ss7 {
    public final byte H;
    public boolean I;
    public final boolean J;
    public final boolean K;
    public final wu1 L;
    public byte M;
    public boolean N;
    public o8 O;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout P;
    public c8[] Q;
    public FrameLayout R;
    public jw3 S;
    public ju5 T;
    public ImageView U;
    public yc8 V;
    public wb W;
    public View X;
    public final TextPaint Y;
    public final RectF Z;
    public Editable a;
    public final Paint a0;
    public final HashMap b;
    public zc8 b0;
    public final ArrayList c;
    public ArrayList d;
    public final sq e;
    public final zw4 f;
    public boolean h;
    public byte n;
    public rb9 r;
    public st s;
    public FrameLayout w;
    public TextView x;
    public boolean y;

    public ad8(int i, boolean z, boolean z2, wu1 wu1Var) {
        super(null);
        this.b = new HashMap();
        this.c = new ArrayList();
        this.d = null;
        this.e = new sq((byte) 6);
        this.f = new zw4(new WeakReference(this), new h58((byte) 8));
        this.h = false;
        this.n = (byte) 2;
        this.I = true;
        this.N = true;
        this.Y = new TextPaint(1);
        this.Z = new RectF();
        this.a0 = new Paint(1);
        this.L = wu1Var;
        this.H = i;
        this.J = z;
        this.K = z2;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.X9));
    }

    @Override
    public final View createView(Context context) {
        ArrayList arrayList;
        a aVar = this.actionBar;
        int i = ave.b5;
        bwe.h(i, null, aVar);
        a aVar2 = this.actionBar;
        int i2 = ave.d5;
        bwe.l(aVar2, 5, i2, null);
        bwe.l(this.actionBar, 1, i2, null);
        bwe.l(this.actionBar, 3, ave.C5, null);
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setActionBarMenuOnItemClick(new uv5(this, (byte) 23));
        t6 y = this.actionBar.y();
        if (this.I) {
            y.a(2, 2131232517).setContentDescription(rf6.M0(2131745365, null));
        }
        t7 a = y.a(0, 2131231253);
        a.setContentDescription(rf6.M0(2131754834, null));
        a.e(1, 2131232280, rf6.M0(2131747328, null));
        yc8 yc8Var = new yc8(this, context);
        this.V = yc8Var;
        bwe.h(i, null, yc8Var);
        this.fragmentView = this.V;
        this.actionBar.setTitle(rf6.M0(2131750364, null));
        rb9 rb9Var = new rb9(context, null);
        this.r = rb9Var;
        rb9Var.setPadding(pm.M(6.0f), pm.M(4.0f), pm.M(6.0f), pm.M(54.0f));
        this.r.setClipToPadding(false);
        this.r.setHorizontalScrollBarEnabled(false);
        this.r.setVerticalScrollBarEnabled(false);
        this.r.setLayoutManager(new l86(1, false));
        this.r.setDrawingCacheEnabled(false);
        this.V.addView(this.r, g2i.e(-1, -1, 51));
        rb9 rb9Var2 = this.r;
        st stVar = new st((byte) 18, context, this);
        this.s = stVar;
        rb9Var2.setAdapter(stVar);
        bwe.H(this.r, i, null);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-8355712);
        this.x.setTextSize(1, 20.0f);
        this.x.setGravity(17);
        this.x.setVisibility(8);
        this.x.setText(rf6.M0(2131747716, null));
        this.V.addView(this.x, g2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.x.setOnTouchListener(new n42((byte) 14));
        FrameLayout frameLayout = new FrameLayout(context);
        this.w = frameLayout;
        frameLayout.setVisibility(8);
        this.V.addView(this.w, g2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        radialProgressView.setProgressColor(-11371101);
        this.w.addView(radialProgressView, g2i.e(-2, -2, 17));
        View view = new View(context);
        this.X = view;
        view.setBackgroundResource(2131231247);
        this.X.setTranslationY(pm.M(48.0f));
        this.V.addView(this.X, g2i.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.R = frameLayout2;
        bwe.h(i, null, frameLayout2);
        this.R.setVisibility(4);
        this.R.setTranslationY(pm.M(48.0f));
        this.V.addView(this.R, g2i.e(-1, 48, 83));
        this.R.setOnTouchListener(new n42((byte) 15));
        jw3 jw3Var = this.S;
        if (jw3Var != null) {
            jw3Var.q();
        }
        this.S = new jw3(context, this.V, null, 1, false, null);
        this.S.setFilters(new InputFilter[]{new InputFilter.LengthFilter(gg7.w1(zhf.w0).J0())});
        this.S.setHint(rf6.M0(2131754447, null));
        xv3 editText = this.S.getEditText();
        editText.setMaxLines(1);
        editText.setSingleLine(true);
        this.R.addView(this.S, g2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
        Editable editable = this.a;
        if (editable != null) {
            this.S.setText(editable);
        }
        ju5 ju5Var = new ju5((byte) 10, context, this);
        this.T = ju5Var;
        ju5Var.setFocusable(true);
        this.T.setFocusableInTouchMode(true);
        this.T.setVisibility(4);
        this.T.setScaleX(0.2f);
        this.T.setScaleY(0.2f);
        this.T.setAlpha(0.0f);
        this.V.addView(this.T, g2i.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        this.U = new ImageView(context);
        this.U.setBackgroundDrawable(ave.g0(pm.M(56.0f), ave.v0(null, ave.M5, false), ave.v0(null, ave.N5, false)));
        this.U.setImageResource(2131230880);
        this.U.setImportantForAccessibility(2);
        bwe.s(this.U, ave.O5, null, PorterDuff.Mode.MULTIPLY);
        this.U.setScaleType(ImageView.ScaleType.CENTER);
        this.U.setOutlineProvider(new jk((byte) 7));
        this.T.addView(this.U, g2i.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
        this.U.setOnClickListener(new ln6(this, (byte) 17));
        this.U.setOnLongClickListener(new lu(this, (byte) 9));
        TextPaint textPaint = this.Y;
        textPaint.setTextSize(pm.M(12.0f));
        textPaint.setTypeface(pm.o());
        wb wbVar = new wb((byte) 27, context, this);
        this.W = wbVar;
        wbVar.setAlpha(0.0f);
        this.W.setScaleX(0.2f);
        this.W.setScaleY(0.2f);
        this.V.addView(this.W, g2i.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
        if (this.H != 0) {
            this.S.setVisibility(8);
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
        if (i == ws7.s) {
            removeSelfFromStack(true);
        }
    }

    public final void e0(ur6 ur6Var) {
        if (ur6Var != null) {
            pe8 pe8Var = new pe8(0, ur6Var, this.b, this.c, this.H, this.K, this.L, false);
            Editable text = this.S.getText();
            this.a = text;
            pe8Var.d = text;
            jw3 jw3Var = pe8Var.h0;
            if (jw3Var != null) {
                jw3Var.setText(text);
            }
            pe8Var.w0 = new fx6(this, (byte) 10);
            pe8Var.r0(this.M, this.N);
            presentFragment(pe8Var);
            return;
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        boolean z = this.J;
        byte b = this.H;
        boolean z2 = this.K;
        if (z) {
            xe8 xe8Var = new xe8(hashMap, arrayList, b, z2, this.L);
            Editable text2 = this.S.getText();
            this.a = text2;
            pe8 pe8Var2 = xe8Var.a;
            if (pe8Var2 != null) {
                pe8Var2.d = text2;
                jw3 jw3Var2 = pe8Var2.h0;
                if (jw3Var2 != null) {
                    jw3Var2.setText(text2);
                }
            }
            xc8 xc8Var = new xc8(this, hashMap, arrayList, (byte) 1);
            pe8Var2.w0 = xc8Var;
            pe8 pe8Var3 = xe8Var.b;
            pe8Var3.w0 = xc8Var;
            pe8Var2.x0 = new je8(xe8Var, (byte) 1);
            pe8Var3.x0 = new g88(xe8Var, (byte) 4);
            byte b2 = this.M;
            boolean z3 = this.N;
            pe8Var2.r0(b2, z3);
            pe8Var3.r0(b2, z3);
            presentFragment(xe8Var);
            return;
        }
        pe8 pe8Var4 = new pe8(0, ur6Var, hashMap, arrayList, b, z2, this.L, false);
        Editable text3 = this.S.getText();
        this.a = text3;
        pe8Var4.d = text3;
        jw3 jw3Var3 = pe8Var4.h0;
        if (jw3Var3 != null) {
            jw3Var3.setText(text3);
        }
        pe8Var4.w0 = new xc8(this, hashMap, arrayList, (byte) 0);
        pe8Var4.r0(this.M, this.N);
        presentFragment(pe8Var4);
    }

    public final void f0(HashMap hashMap, ArrayList arrayList, boolean z, int i) {
        if (!hashMap.isEmpty() && this.b0 != null && !this.y) {
            this.y = true;
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                Object obj = hashMap.get(arrayList.get(i2));
                ?? obj2 = new Object();
                arrayList2.add(obj2);
                String str = null;
                if (obj instanceof ds6) {
                    ds6 ds6Var = (ds6) obj;
                    String str2 = ds6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = ds6Var.I;
                    }
                    obj2.e = ds6Var.c;
                    obj2.f = ds6Var.g;
                    obj2.k = ds6Var.s;
                    obj2.o = ds6Var.b;
                    CharSequence charSequence = ds6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = ds6Var.n;
                    obj2.j = ds6Var.r;
                    obj2.h = ds6Var.x;
                } else if (obj instanceof hs6) {
                    hs6 hs6Var = (hs6) obj;
                    String str3 = hs6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = hs6Var;
                    }
                    obj2.e = hs6Var.c;
                    obj2.f = hs6Var.g;
                    obj2.k = hs6Var.s;
                    CharSequence charSequence2 = hs6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = hs6Var.n;
                    obj2.j = hs6Var.r;
                    obj2.h = hs6Var.x;
                    pmb pmbVar = hs6Var.N;
                    if (pmbVar != null && hs6Var.H) {
                        obj2.m = pmbVar;
                        obj2.n = hs6Var.O;
                    }
                    System.currentTimeMillis();
                }
            }
            this.b0.l(arrayList2);
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.r, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.R9));
        return arrayList;
    }

    public final void i0(boolean z) {
        boolean z2;
        Integer num;
        float f;
        float f2;
        float f3;
        float f4;
        float M;
        if (this.R.getTag() != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z == z2) {
            return;
        }
        FrameLayout frameLayout = this.R;
        if (z) {
            num = 1;
        } else {
            num = null;
        }
        frameLayout.setTag(num);
        if (this.S.getEditText().isFocused()) {
            pm.x1(this.S.getEditText());
        }
        this.S.m(true);
        FrameLayout frameLayout2 = this.R;
        if (z) {
            frameLayout2.setVisibility(0);
            this.T.setVisibility(0);
        } else {
            frameLayout2.setVisibility(4);
            this.T.setVisibility(4);
        }
        ju5 ju5Var = this.T;
        float f5 = 0.2f;
        float f6 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.2f;
        }
        ju5Var.setScaleX(f);
        ju5 ju5Var2 = this.T;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.2f;
        }
        ju5Var2.setScaleY(f2);
        ju5 ju5Var3 = this.T;
        float f7 = 0.0f;
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        ju5Var3.setAlpha(f3);
        wb wbVar = this.W;
        if (z) {
            f4 = 1.0f;
        } else {
            f4 = 0.2f;
        }
        wbVar.setScaleX(f4);
        wb wbVar2 = this.W;
        if (z) {
            f5 = 1.0f;
        }
        wbVar2.setScaleY(f5);
        wb wbVar3 = this.W;
        if (!z) {
            f6 = 0.0f;
        }
        wbVar3.setAlpha(f6);
        FrameLayout frameLayout3 = this.R;
        if (z) {
            M = 0.0f;
        } else {
            M = pm.M(48.0f);
        }
        frameLayout3.setTranslationY(M);
        View view = this.X;
        if (!z) {
            f7 = pm.M(48.0f);
        }
        view.setTranslationY(f7);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        jw3 jw3Var = this.S;
        if (jw3Var != null && jw3Var.e) {
            if (z) {
                jw3Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        rb9 rb9Var = this.r;
        if (rb9Var != null) {
            rb9Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 7));
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        ArrayList arrayList;
        cx4 a = cx4.a();
        ArrayList arrayList2 = a.c;
        zw4 zw4Var = this.f;
        if (!arrayList2.contains(zw4Var)) {
            arrayList2.add(zw4Var);
        }
        yw4 yw4Var = a.d;
        boolean z = false;
        wc8 wc8Var = new wc8(this, (byte) 0);
        sq sqVar = this.e;
        sqVar.t(yw4Var, wc8Var);
        if (((yw4) sqVar.b) != null) {
            byte b = this.H;
            if (b != 1 && b != 2 && b != 10 && this.I) {
                arrayList = (ArrayList) sqVar.d;
            } else {
                arrayList = (ArrayList) sqVar.e;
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
        ws7.f(this.currentAccount).b(this, ws7.s);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        jw3 jw3Var = this.S;
        if (jw3Var != null) {
            jw3Var.q();
        }
        cx4.a().c(this.f);
        ws7.f(this.currentAccount).n(this, ws7.s);
        super.onFragmentDestroy();
    }

    @Override
    public final void onResume() {
        super.onResume();
        st stVar = this.s;
        if (stVar != null) {
            stVar.f();
        }
        jw3 jw3Var = this.S;
        if (jw3Var != null) {
            jw3Var.v();
        }
        rb9 rb9Var = this.r;
        if (rb9Var != null) {
            rb9Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 7));
        }
    }
}
