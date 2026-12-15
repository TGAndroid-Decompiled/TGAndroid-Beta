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
public final class mg8 extends e implements nv7 {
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
    public lx3 P;
    public s86 Q;
    public ImageView R;
    public kg8 S;
    public wb T;
    public View U;
    public final TextPaint V;
    public final RectF W;
    public final Paint X;
    public lg8 Y;
    public Editable a;
    public final HashMap b;
    public final ArrayList c;
    public ArrayList d;
    public final eq e;
    public final my4 f;
    public boolean h;
    public byte n;
    public dg9 r;
    public t82 s;
    public FrameLayout w;
    public TextView x;
    public boolean y;

    public mg8(int i, boolean z, boolean z2, gw1 gw1Var) {
        super(null);
        this.b = new HashMap();
        this.c = new ArrayList();
        this.d = null;
        this.e = new eq((byte) 4);
        this.f = new my4(new WeakReference(this), new id8((byte) 4));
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

    public final void a0(iu6 iu6Var) {
        if (iu6Var != null) {
            zh8 zh8Var = new zh8(0, iu6Var, this.b, this.c, this.E, this.H, this.I, false);
            Editable text = this.P.getText();
            this.a = text;
            zh8Var.d = text;
            lx3 lx3Var = zh8Var.e0;
            if (lx3Var != null) {
                lx3Var.setText(text);
            }
            zh8Var.t0 = new pd3(this, (byte) 27);
            zh8Var.l0(this.J, this.K);
            presentFragment(zh8Var);
            return;
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        boolean z = this.G;
        byte b = this.E;
        boolean z2 = this.H;
        if (z) {
            hi8 hi8Var = new hi8(hashMap, arrayList, b, z2, this.I);
            Editable text2 = this.P.getText();
            this.a = text2;
            zh8 zh8Var2 = hi8Var.a;
            if (zh8Var2 != null) {
                zh8Var2.d = text2;
                lx3 lx3Var2 = zh8Var2.e0;
                if (lx3Var2 != null) {
                    lx3Var2.setText(text2);
                }
            }
            jg8 jg8Var = new jg8(this, hashMap, arrayList, (byte) 1);
            zh8Var2.t0 = jg8Var;
            zh8 zh8Var3 = hi8Var.b;
            zh8Var3.t0 = jg8Var;
            zh8Var2.u0 = new wl4(hi8Var, (byte) 27);
            zh8Var3.u0 = new xl4(hi8Var, (byte) 26);
            byte b2 = this.J;
            boolean z3 = this.K;
            zh8Var2.l0(b2, z3);
            zh8Var3.l0(b2, z3);
            presentFragment(hi8Var);
            return;
        }
        zh8 zh8Var4 = new zh8(0, iu6Var, hashMap, arrayList, b, z2, this.I, false);
        Editable text3 = this.P.getText();
        this.a = text3;
        zh8Var4.d = text3;
        lx3 lx3Var3 = zh8Var4.e0;
        if (lx3Var3 != null) {
            lx3Var3.setText(text3);
        }
        zh8Var4.t0 = new jg8(this, hashMap, arrayList, (byte) 0);
        zh8Var4.l0(this.J, this.K);
        presentFragment(zh8Var4);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(cyb.X9));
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
                if (obj instanceof tu6) {
                    tu6 tu6Var = (tu6) obj;
                    String str2 = tu6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = tu6Var.I;
                    }
                    obj2.e = tu6Var.c;
                    obj2.f = tu6Var.g;
                    obj2.k = tu6Var.s;
                    obj2.o = tu6Var.b;
                    CharSequence charSequence = tu6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = tu6Var.n;
                    obj2.j = tu6Var.r;
                    obj2.h = tu6Var.x;
                } else if (obj instanceof xu6) {
                    xu6 xu6Var = (xu6) obj;
                    String str3 = xu6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = xu6Var;
                    }
                    obj2.e = xu6Var.c;
                    obj2.f = xu6Var.g;
                    obj2.k = xu6Var.s;
                    CharSequence charSequence2 = xu6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = xu6Var.n;
                    obj2.j = xu6Var.r;
                    obj2.h = xu6Var.x;
                    TLRPC.BotInlineResult botInlineResult = xu6Var.N;
                    if (botInlineResult != null && xu6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = xu6Var.O;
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
        s86 s86Var = this.Q;
        float f5 = 0.2f;
        float f6 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.2f;
        }
        s86Var.setScaleX(f);
        s86 s86Var2 = this.Q;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.2f;
        }
        s86Var2.setScaleY(f2);
        s86 s86Var3 = this.Q;
        float f7 = 0.0f;
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        s86Var3.setAlpha(f3);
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
        int i = cyb.b5;
        ezb.h(i, null, aVar);
        a aVar2 = this.actionBar;
        int i2 = cyb.d5;
        ezb.l(aVar2, 5, i2, null);
        ezb.l(this.actionBar, 1, i2, null);
        ezb.l(this.actionBar, 3, cyb.C5, null);
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setActionBarMenuOnItemClick(new ny5(this, (byte) 18));
        s6 x = this.actionBar.x();
        if (this.F) {
            x.a(2, 2131232512).setContentDescription(hi6.M0(2131745476, null));
        }
        t7 a = x.a(0, 2131231250);
        a.setContentDescription(hi6.M0(2131754834, null));
        a.e(1, 2131232275, hi6.M0(2131747438, null));
        kg8 kg8Var = new kg8(this, context);
        this.S = kg8Var;
        ezb.h(i, null, kg8Var);
        this.fragmentView = this.S;
        this.actionBar.setTitle(hi6.M0(2131750435, null));
        dg9 dg9Var = new dg9(context, null);
        this.r = dg9Var;
        dg9Var.setPadding(bm.M(6.0f), bm.M(4.0f), bm.M(6.0f), bm.M(54.0f));
        this.r.setClipToPadding(false);
        this.r.setHorizontalScrollBarEnabled(false);
        this.r.setVerticalScrollBarEnabled(false);
        this.r.setLayoutManager(new nb6(1, false));
        this.r.setDrawingCacheEnabled(false);
        this.S.addView(this.r, h3f.e(-1, -1, 51));
        dg9 dg9Var2 = this.r;
        t82 t82Var = new t82(this, context, (byte) 9);
        this.s = t82Var;
        dg9Var2.setAdapter(t82Var);
        ezb.H(this.r, i, null);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-8355712);
        this.x.setTextSize(1, 20.0f);
        this.x.setGravity(17);
        this.x.setVisibility(8);
        this.x.setText(hi6.M0(2131747826, null));
        this.S.addView(this.x, h3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.x.setOnTouchListener(new y52((byte) 14));
        FrameLayout frameLayout = new FrameLayout(context);
        this.w = frameLayout;
        frameLayout.setVisibility(8);
        this.S.addView(this.w, h3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        radialProgressView.setProgressColor(-11371101);
        this.w.addView(radialProgressView, h3f.e(-2, -2, 17));
        View view = new View(context);
        this.U = view;
        view.setBackgroundResource(2131231244);
        this.U.setTranslationY(bm.M(48.0f));
        this.S.addView(this.U, h3f.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.O = frameLayout2;
        ezb.h(i, null, frameLayout2);
        this.O.setVisibility(4);
        this.O.setTranslationY(bm.M(48.0f));
        this.S.addView(this.O, h3f.e(-1, 48, 83));
        this.O.setOnTouchListener(new y52((byte) 15));
        lx3 lx3Var = this.P;
        if (lx3Var != null) {
            lx3Var.q();
        }
        this.P = new lx3(context, this.S, null, 1, false, null);
        this.P.setFilters(new InputFilter[]{new InputFilter.LengthFilter(lj7.s1(dlc.t0).H0())});
        this.P.setHint(hi6.M0(2131754447, null));
        xw3 editText = this.P.getEditText();
        editText.setMaxLines(1);
        editText.setSingleLine(true);
        this.O.addView(this.P, h3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
        Editable editable = this.a;
        if (editable != null) {
            this.P.setText(editable);
        }
        s86 s86Var = new s86((byte) 7, context, this);
        this.Q = s86Var;
        s86Var.setFocusable(true);
        this.Q.setFocusableInTouchMode(true);
        this.Q.setVisibility(4);
        this.Q.setScaleX(0.2f);
        this.Q.setScaleY(0.2f);
        this.Q.setAlpha(0.0f);
        this.S.addView(this.Q, h3f.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        this.R = new ImageView(context);
        this.R.setBackgroundDrawable(cyb.f0(bm.M(56.0f), cyb.v0(null, cyb.M5, false), cyb.v0(null, cyb.N5, false)));
        this.R.setImageResource(2131230879);
        this.R.setImportantForAccessibility(2);
        ezb.s(this.R, cyb.O5, null, PorterDuff.Mode.MULTIPLY);
        this.R.setScaleType(ImageView.ScaleType.CENTER);
        this.R.setOutlineProvider(new sj((byte) 8));
        this.Q.addView(this.R, h3f.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
        this.R.setOnClickListener(new dc7(this, (byte) 14));
        this.R.setOnLongClickListener(new yt(this, (byte) 8));
        TextPaint textPaint = this.V;
        textPaint.setTextSize(bm.M(12.0f));
        textPaint.setTypeface(bm.o());
        wb wbVar = new wb((byte) 25, context, this);
        this.T = wbVar;
        wbVar.setAlpha(0.0f);
        this.T.setScaleX(0.2f);
        this.T.setScaleY(0.2f);
        this.S.addView(this.T, h3f.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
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
        if (i == rv7.s) {
            removeSelfFromStack(true);
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new gzb(this.r, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.R9));
        return arrayList;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        lx3 lx3Var = this.P;
        if (lx3Var != null && lx3Var.e) {
            if (z) {
                lx3Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        dg9 dg9Var = this.r;
        if (dg9Var != null) {
            dg9Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 7));
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        ArrayList arrayList;
        py4 a = py4.a();
        ArrayList arrayList2 = a.c;
        my4 my4Var = this.f;
        if (!arrayList2.contains(my4Var)) {
            arrayList2.add(my4Var);
        }
        ly4 ly4Var = a.d;
        boolean z = false;
        ig8 ig8Var = new ig8(this, (byte) 0);
        eq eqVar = this.e;
        eqVar.q(ly4Var, ig8Var);
        if (((ly4) eqVar.b) != null) {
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
        rv7.f(this.currentAccount).b(this, rv7.s);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        lx3 lx3Var = this.P;
        if (lx3Var != null) {
            lx3Var.q();
        }
        py4.a().c(this.f);
        rv7.f(this.currentAccount).n(this, rv7.s);
        super.onFragmentDestroy();
    }

    @Override
    public final void onResume() {
        super.onResume();
        t82 t82Var = this.s;
        if (t82Var != null) {
            t82Var.f();
        }
        lx3 lx3Var = this.P;
        if (lx3Var != null) {
            lx3Var.v();
        }
        dg9 dg9Var = this.r;
        if (dg9Var != null) {
            dg9Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 7));
        }
    }
}
