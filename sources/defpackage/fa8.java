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
public final class fa8 extends e implements kp7 {
    public final byte E;
    public boolean F;
    public final boolean G;
    public final boolean H;
    public final zv1 I;
    public byte J;
    public boolean K;
    public m8 L;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout M;
    public a8[] N;
    public FrameLayout O;
    public qv3 P;
    public a46 Q;
    public ImageView R;
    public da8 S;
    public tb T;
    public View U;
    public final TextPaint V;
    public final RectF W;
    public final Paint X;
    public ea8 Y;
    public Editable a;
    public final HashMap b;
    public final ArrayList c;
    public ArrayList d;
    public final eq e;
    public final ov4 f;
    public boolean h;
    public byte n;
    public u99 r;
    public s30 s;
    public FrameLayout w;
    public TextView x;
    public boolean y;

    public fa8(int i, boolean z, boolean z2, zv1 zv1Var) {
        super(null);
        this.b = new HashMap();
        this.c = new ArrayList();
        this.d = null;
        this.e = new eq((byte) 4);
        this.f = new ov4(new WeakReference(this), new pw7((byte) 24));
        this.h = false;
        this.n = (byte) 2;
        this.F = true;
        this.K = true;
        this.V = new TextPaint(1);
        this.W = new RectF();
        this.X = new Paint(1);
        this.I = zv1Var;
        this.E = i;
        this.G = z;
        this.H = z2;
    }

    public final void Z(bq6 bq6Var) {
        if (bq6Var != null) {
            sb8 sb8Var = new sb8(0, bq6Var, this.b, this.c, this.E, this.H, this.I, false);
            Editable text = this.P.getText();
            this.a = text;
            sb8Var.d = text;
            qv3 qv3Var = sb8Var.e0;
            if (qv3Var != null) {
                qv3Var.setText(text);
            }
            sb8Var.t0 = new a54(this, (byte) 23);
            sb8Var.k0(this.J, this.K);
            presentFragment(sb8Var);
            return;
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        boolean z = this.G;
        byte b = this.E;
        boolean z2 = this.H;
        if (z) {
            ac8 ac8Var = new ac8(hashMap, arrayList, b, z2, this.I);
            Editable text2 = this.P.getText();
            this.a = text2;
            sb8 sb8Var2 = ac8Var.a;
            if (sb8Var2 != null) {
                sb8Var2.d = text2;
                qv3 qv3Var2 = sb8Var2.e0;
                if (qv3Var2 != null) {
                    qv3Var2.setText(text2);
                }
            }
            ca8 ca8Var = new ca8(this, hashMap, arrayList, (byte) 1);
            sb8Var2.t0 = ca8Var;
            sb8 sb8Var3 = ac8Var.b;
            sb8Var3.t0 = ca8Var;
            sb8Var2.u0 = new ci4(ac8Var, (byte) 24);
            sb8Var3.u0 = new dj4(ac8Var, (byte) 26);
            byte b2 = this.J;
            boolean z3 = this.K;
            sb8Var2.k0(b2, z3);
            sb8Var3.k0(b2, z3);
            presentFragment(ac8Var);
            return;
        }
        sb8 sb8Var4 = new sb8(0, bq6Var, hashMap, arrayList, b, z2, this.I, false);
        Editable text3 = this.P.getText();
        this.a = text3;
        sb8Var4.d = text3;
        qv3 qv3Var3 = sb8Var4.e0;
        if (qv3Var3 != null) {
            qv3Var3.setText(text3);
        }
        sb8Var4.t0 = new ca8(this, hashMap, arrayList, (byte) 0);
        sb8Var4.k0(this.J, this.K);
        presentFragment(sb8Var4);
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
                if (obj instanceof lq6) {
                    lq6 lq6Var = (lq6) obj;
                    String str2 = lq6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = lq6Var.I;
                    }
                    obj2.e = lq6Var.c;
                    obj2.f = lq6Var.g;
                    obj2.k = lq6Var.s;
                    obj2.o = lq6Var.b;
                    CharSequence charSequence = lq6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = lq6Var.n;
                    obj2.j = lq6Var.r;
                    obj2.h = lq6Var.x;
                } else if (obj instanceof pq6) {
                    pq6 pq6Var = (pq6) obj;
                    String str3 = pq6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = pq6Var;
                    }
                    obj2.e = pq6Var.c;
                    obj2.f = pq6Var.g;
                    obj2.k = pq6Var.s;
                    CharSequence charSequence2 = pq6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = pq6Var.n;
                    obj2.j = pq6Var.r;
                    obj2.h = pq6Var.x;
                    TLRPC.BotInlineResult botInlineResult = pq6Var.N;
                    if (botInlineResult != null && pq6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = pq6Var.O;
                    }
                    System.currentTimeMillis();
                }
            }
            this.Y.m(arrayList2);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.da));
    }

    public final void b0(boolean z) {
        boolean z2;
        Integer num;
        float f;
        float f2;
        float f3;
        float f4;
        float L;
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
            hm.t1(this.P.getEditText());
        }
        this.P.k(true);
        FrameLayout frameLayout2 = this.O;
        if (z) {
            frameLayout2.setVisibility(0);
            this.Q.setVisibility(0);
        } else {
            frameLayout2.setVisibility(4);
            this.Q.setVisibility(4);
        }
        a46 a46Var = this.Q;
        float f5 = 0.2f;
        float f6 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.2f;
        }
        a46Var.setScaleX(f);
        a46 a46Var2 = this.Q;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.2f;
        }
        a46Var2.setScaleY(f2);
        a46 a46Var3 = this.Q;
        float f7 = 0.0f;
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        a46Var3.setAlpha(f3);
        tb tbVar = this.T;
        if (z) {
            f4 = 1.0f;
        } else {
            f4 = 0.2f;
        }
        tbVar.setScaleX(f4);
        tb tbVar2 = this.T;
        if (z) {
            f5 = 1.0f;
        }
        tbVar2.setScaleY(f5);
        tb tbVar3 = this.T;
        if (!z) {
            f6 = 0.0f;
        }
        tbVar3.setAlpha(f6);
        FrameLayout frameLayout3 = this.O;
        if (z) {
            L = 0.0f;
        } else {
            L = hm.L(48.0f);
        }
        frameLayout3.setTranslationY(L);
        View view = this.U;
        if (!z) {
            f7 = hm.L(48.0f);
        }
        view.setTranslationY(f7);
    }

    @Override
    public final View createView(Context context) {
        ArrayList arrayList;
        a aVar = this.actionBar;
        int i = brb.h5;
        asb.h(i, null, aVar);
        a aVar2 = this.actionBar;
        int i2 = brb.j5;
        asb.l(aVar2, 5, i2, null);
        asb.l(this.actionBar, 1, i2, null);
        asb.l(this.actionBar, 3, brb.I5, null);
        this.actionBar.setBackButtonImage(2131231244);
        this.actionBar.setActionBarMenuOnItemClick(new tn5(this, (byte) 19));
        r6 u = this.actionBar.u();
        if (this.F) {
            u.a(2, 2131232503).setContentDescription(nd6.M0(2131745532, null));
        }
        r7 a = u.a(0, 2131231248);
        a.setContentDescription(nd6.M0(2131754834, null));
        a.e(1, 2131232271, nd6.M0(2131747491, null));
        da8 da8Var = new da8(this, context);
        this.S = da8Var;
        asb.h(i, null, da8Var);
        this.fragmentView = this.S;
        this.actionBar.setTitle(nd6.M0(2131750413, null));
        u99 u99Var = new u99(context, null);
        this.r = u99Var;
        u99Var.setPadding(hm.L(6.0f), hm.L(4.0f), hm.L(6.0f), hm.L(54.0f));
        this.r.setClipToPadding(false);
        this.r.setHorizontalScrollBarEnabled(false);
        this.r.setVerticalScrollBarEnabled(false);
        this.r.setLayoutManager(new v66(1, false));
        this.r.setDrawingCacheEnabled(false);
        this.S.addView(this.r, dve.e(-1, -1, 51));
        u99 u99Var2 = this.r;
        s30 s30Var = new s30(this, context, (byte) 10);
        this.s = s30Var;
        u99Var2.setAdapter(s30Var);
        asb.H(this.r, i, null);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-8355712);
        this.x.setTextSize(1, 20.0f);
        this.x.setGravity(17);
        this.x.setVisibility(8);
        this.x.setText(nd6.M0(2131747879, null));
        this.S.addView(this.x, dve.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.x.setOnTouchListener(new a12((byte) 18));
        FrameLayout frameLayout = new FrameLayout(context);
        this.w = frameLayout;
        frameLayout.setVisibility(8);
        this.S.addView(this.w, dve.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        radialProgressView.setProgressColor(-11371101);
        this.w.addView(radialProgressView, dve.e(-2, -2, 17));
        View view = new View(context);
        this.U = view;
        view.setBackgroundResource(2131231242);
        this.U.setTranslationY(hm.L(48.0f));
        this.S.addView(this.U, dve.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.O = frameLayout2;
        asb.h(i, null, frameLayout2);
        this.O.setVisibility(4);
        this.O.setTranslationY(hm.L(48.0f));
        this.S.addView(this.O, dve.e(-1, 48, 83));
        this.O.setOnTouchListener(new a12((byte) 19));
        qv3 qv3Var = this.P;
        if (qv3Var != null) {
            qv3Var.o();
        }
        this.P = new qv3(context, this.S, null, 1, false, null);
        this.P.setFilters(new InputFilter[]{new InputFilter.LengthFilter(ye7.t1(aec.t0).I0())});
        this.P.setHint(nd6.M0(2131754447, null));
        gv3 editText = this.P.getEditText();
        editText.setMaxLines(1);
        editText.setSingleLine(true);
        this.O.addView(this.P, dve.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
        Editable editable = this.a;
        if (editable != null) {
            this.P.setText(editable);
        }
        a46 a46Var = new a46((byte) 7, context, this);
        this.Q = a46Var;
        a46Var.setFocusable(true);
        this.Q.setFocusableInTouchMode(true);
        this.Q.setVisibility(4);
        this.Q.setScaleX(0.2f);
        this.Q.setScaleY(0.2f);
        this.Q.setAlpha(0.0f);
        this.S.addView(this.Q, dve.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        this.R = new ImageView(context);
        this.R.setBackgroundDrawable(brb.h0(hm.L(56.0f), brb.w0(null, brb.S5, false), brb.w0(null, brb.T5, false)));
        this.R.setImageResource(2131230877);
        this.R.setImportantForAccessibility(2);
        asb.s(this.R, brb.U5, null, PorterDuff.Mode.MULTIPLY);
        this.R.setScaleType(ImageView.ScaleType.CENTER);
        this.R.setOutlineProvider(new yj((byte) 8));
        this.Q.addView(this.R, dve.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
        this.R.setOnClickListener(new b97(this, (byte) 12));
        this.R.setOnLongClickListener(new zt(this, (byte) 8));
        TextPaint textPaint = this.V;
        textPaint.setTextSize(hm.L(12.0f));
        textPaint.setTypeface(hm.o());
        tb tbVar = new tb((byte) 24, context, this);
        this.T = tbVar;
        tbVar.setAlpha(0.0f);
        this.T.setScaleX(0.2f);
        this.T.setScaleY(0.2f);
        this.S.addView(this.T, dve.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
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
        if (i == op7.s) {
            removeSelfFromStack(true);
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new csb(this.r, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.X9));
        return arrayList;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        qv3 qv3Var = this.P;
        if (qv3Var != null && qv3Var.e) {
            if (z) {
                qv3Var.k(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        u99 u99Var = this.r;
        if (u99Var != null) {
            u99Var.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 8));
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        ArrayList arrayList;
        rv4 a = rv4.a();
        ArrayList arrayList2 = a.c;
        ov4 ov4Var = this.f;
        if (!arrayList2.contains(ov4Var)) {
            arrayList2.add(ov4Var);
        }
        nv4 nv4Var = a.d;
        boolean z = false;
        ba8 ba8Var = new ba8(this, (byte) 0);
        eq eqVar = this.e;
        eqVar.q(nv4Var, ba8Var);
        if (((nv4) eqVar.b) != null) {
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
        op7.f(this.currentAccount).b(this, op7.s);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        qv3 qv3Var = this.P;
        if (qv3Var != null) {
            qv3Var.o();
        }
        rv4.a().c(this.f);
        op7.f(this.currentAccount).n(this, op7.s);
        super.onFragmentDestroy();
    }

    @Override
    public final void onResume() {
        super.onResume();
        s30 s30Var = this.s;
        if (s30Var != null) {
            s30Var.f();
        }
        qv3 qv3Var = this.P;
        if (qv3Var != null) {
            qv3Var.s();
        }
        u99 u99Var = this.r;
        if (u99Var != null) {
            u99Var.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 8));
        }
    }
}
