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
public final class hf8 extends e implements nu7 {
    public final byte E;
    public boolean F;
    public final boolean G;
    public final boolean H;
    public final hw1 I;
    public byte J;
    public boolean K;
    public o8 L;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout M;
    public c8[] N;
    public FrameLayout O;
    public vw3 P;
    public u76 Q;
    public ImageView R;
    public ff8 S;
    public vb T;
    public View U;
    public final TextPaint V;
    public final RectF W;
    public final Paint X;
    public gf8 Y;
    public Editable a;
    public final HashMap b;
    public final ArrayList c;
    public ArrayList d;
    public final dq e;
    public final wx4 f;
    public boolean h;
    public byte n;
    public ye9 r;
    public t82 s;
    public FrameLayout w;
    public TextView x;
    public boolean y;

    public hf8(int i, boolean z, boolean z2, hw1 hw1Var) {
        super(null);
        this.b = new HashMap();
        this.c = new ArrayList();
        this.d = null;
        this.e = new dq((byte) 4);
        this.f = new wx4(new WeakReference(this), new dc8((byte) 3));
        this.h = false;
        this.n = (byte) 2;
        this.F = true;
        this.K = true;
        this.V = new TextPaint(1);
        this.W = new RectF();
        this.X = new Paint(1);
        this.I = hw1Var;
        this.E = i;
        this.G = z;
        this.H = z2;
    }

    public final void a0(lt6 lt6Var) {
        if (lt6Var != null) {
            vg8 vg8Var = new vg8(0, lt6Var, this.b, this.c, this.E, this.H, this.I, false);
            Editable text = this.P.getText();
            this.a = text;
            vg8Var.d = text;
            vw3 vw3Var = vg8Var.e0;
            if (vw3Var != null) {
                vw3Var.setText(text);
            }
            vg8Var.t0 = new w64(this, (byte) 25);
            vg8Var.l0(this.J, this.K);
            presentFragment(vg8Var);
            return;
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        boolean z = this.G;
        byte b = this.E;
        boolean z2 = this.H;
        if (z) {
            dh8 dh8Var = new dh8(hashMap, arrayList, b, z2, this.I);
            Editable text2 = this.P.getText();
            this.a = text2;
            vg8 vg8Var2 = dh8Var.a;
            if (vg8Var2 != null) {
                vg8Var2.d = text2;
                vw3 vw3Var2 = vg8Var2.e0;
                if (vw3Var2 != null) {
                    vw3Var2.setText(text2);
                }
            }
            ef8 ef8Var = new ef8(this, hashMap, arrayList, (byte) 1);
            vg8Var2.t0 = ef8Var;
            vg8 vg8Var3 = dh8Var.b;
            vg8Var3.t0 = ef8Var;
            vg8Var2.u0 = new tf8(dh8Var, (byte) 1);
            vg8Var3.u0 = new fj4(dh8Var, (byte) 27);
            byte b2 = this.J;
            boolean z3 = this.K;
            vg8Var2.l0(b2, z3);
            vg8Var3.l0(b2, z3);
            presentFragment(dh8Var);
            return;
        }
        vg8 vg8Var4 = new vg8(0, lt6Var, hashMap, arrayList, b, z2, this.I, false);
        Editable text3 = this.P.getText();
        this.a = text3;
        vg8Var4.d = text3;
        vw3 vw3Var3 = vg8Var4.e0;
        if (vw3Var3 != null) {
            vw3Var3.setText(text3);
        }
        vg8Var4.t0 = new ef8(this, hashMap, arrayList, (byte) 0);
        vg8Var4.l0(this.J, this.K);
        presentFragment(vg8Var4);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.da));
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
                if (obj instanceof vt6) {
                    vt6 vt6Var = (vt6) obj;
                    String str2 = vt6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = vt6Var.I;
                    }
                    obj2.e = vt6Var.c;
                    obj2.f = vt6Var.g;
                    obj2.k = vt6Var.s;
                    obj2.o = vt6Var.b;
                    CharSequence charSequence = vt6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = vt6Var.n;
                    obj2.j = vt6Var.r;
                    obj2.h = vt6Var.x;
                } else if (obj instanceof zt6) {
                    zt6 zt6Var = (zt6) obj;
                    String str3 = zt6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = zt6Var;
                    }
                    obj2.e = zt6Var.c;
                    obj2.f = zt6Var.g;
                    obj2.k = zt6Var.s;
                    CharSequence charSequence2 = zt6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = zt6Var.n;
                    obj2.j = zt6Var.r;
                    obj2.h = zt6Var.x;
                    TLRPC.BotInlineResult botInlineResult = zt6Var.N;
                    if (botInlineResult != null && zt6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = zt6Var.O;
                    }
                    System.currentTimeMillis();
                }
            }
            this.Y.i(arrayList2);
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
            am.w1(this.P.getEditText());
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
        u76 u76Var = this.Q;
        float f5 = 0.2f;
        float f6 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.2f;
        }
        u76Var.setScaleX(f);
        u76 u76Var2 = this.Q;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.2f;
        }
        u76Var2.setScaleY(f2);
        u76 u76Var3 = this.Q;
        float f7 = 0.0f;
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        u76Var3.setAlpha(f3);
        vb vbVar = this.T;
        if (z) {
            f4 = 1.0f;
        } else {
            f4 = 0.2f;
        }
        vbVar.setScaleX(f4);
        vb vbVar2 = this.T;
        if (z) {
            f5 = 1.0f;
        }
        vbVar2.setScaleY(f5);
        vb vbVar3 = this.T;
        if (!z) {
            f6 = 0.0f;
        }
        vbVar3.setAlpha(f6);
        FrameLayout frameLayout3 = this.O;
        if (z) {
            M = 0.0f;
        } else {
            M = am.M(48.0f);
        }
        frameLayout3.setTranslationY(M);
        View view = this.U;
        if (!z) {
            f7 = am.M(48.0f);
        }
        view.setTranslationY(f7);
    }

    @Override
    public final View createView(Context context) {
        ArrayList arrayList;
        a aVar = this.actionBar;
        int i = jwb.h5;
        hxb.h(i, null, aVar);
        a aVar2 = this.actionBar;
        int i2 = jwb.j5;
        hxb.l(aVar2, 5, i2, null);
        hxb.l(this.actionBar, 1, i2, null);
        hxb.l(this.actionBar, 3, jwb.I5, null);
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setActionBarMenuOnItemClick(new px5(this, (byte) 18));
        s6 x = this.actionBar.x();
        if (this.F) {
            x.a(2, 2131232512).setContentDescription(jh6.M0(2131745492, null));
        }
        t7 a = x.a(0, 2131231250);
        a.setContentDescription(jh6.M0(2131754834, null));
        a.e(1, 2131232275, jh6.M0(2131747454, null));
        ff8 ff8Var = new ff8(this, context);
        this.S = ff8Var;
        hxb.h(i, null, ff8Var);
        this.fragmentView = this.S;
        this.actionBar.setTitle(jh6.M0(2131750439, null));
        ye9 ye9Var = new ye9(context, null);
        this.r = ye9Var;
        ye9Var.setPadding(am.M(6.0f), am.M(4.0f), am.M(6.0f), am.M(54.0f));
        this.r.setClipToPadding(false);
        this.r.setHorizontalScrollBarEnabled(false);
        this.r.setVerticalScrollBarEnabled(false);
        this.r.setLayoutManager(new pa6(1, false));
        this.r.setDrawingCacheEnabled(false);
        this.S.addView(this.r, b1f.e(-1, -1, 51));
        ye9 ye9Var2 = this.r;
        t82 t82Var = new t82(this, context, (byte) 9);
        this.s = t82Var;
        ye9Var2.setAdapter(t82Var);
        hxb.H(this.r, i, null);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-8355712);
        this.x.setTextSize(1, 20.0f);
        this.x.setGravity(17);
        this.x.setVisibility(8);
        this.x.setText(jh6.M0(2131747842, null));
        this.S.addView(this.x, b1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.x.setOnTouchListener(new y52((byte) 14));
        FrameLayout frameLayout = new FrameLayout(context);
        this.w = frameLayout;
        frameLayout.setVisibility(8);
        this.S.addView(this.w, b1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        radialProgressView.setProgressColor(-11371101);
        this.w.addView(radialProgressView, b1f.e(-2, -2, 17));
        View view = new View(context);
        this.U = view;
        view.setBackgroundResource(2131231244);
        this.U.setTranslationY(am.M(48.0f));
        this.S.addView(this.U, b1f.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.O = frameLayout2;
        hxb.h(i, null, frameLayout2);
        this.O.setVisibility(4);
        this.O.setTranslationY(am.M(48.0f));
        this.S.addView(this.O, b1f.e(-1, 48, 83));
        this.O.setOnTouchListener(new y52((byte) 15));
        vw3 vw3Var = this.P;
        if (vw3Var != null) {
            vw3Var.q();
        }
        this.P = new vw3(context, this.S, null, 1, false, null);
        this.P.setFilters(new InputFilter[]{new InputFilter.LengthFilter(li7.s1(djc.t0).H0())});
        this.P.setHint(jh6.M0(2131754447, null));
        hw3 editText = this.P.getEditText();
        editText.setMaxLines(1);
        editText.setSingleLine(true);
        this.O.addView(this.P, b1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
        Editable editable = this.a;
        if (editable != null) {
            this.P.setText(editable);
        }
        u76 u76Var = new u76((byte) 7, context, this);
        this.Q = u76Var;
        u76Var.setFocusable(true);
        this.Q.setFocusableInTouchMode(true);
        this.Q.setVisibility(4);
        this.Q.setScaleX(0.2f);
        this.Q.setScaleY(0.2f);
        this.Q.setAlpha(0.0f);
        this.S.addView(this.Q, b1f.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        this.R = new ImageView(context);
        this.R.setBackgroundDrawable(jwb.h0(am.M(56.0f), jwb.x0(null, jwb.S5, false), jwb.x0(null, jwb.T5, false)));
        this.R.setImageResource(2131230879);
        this.R.setImportantForAccessibility(2);
        hxb.s(this.R, jwb.U5, null, PorterDuff.Mode.MULTIPLY);
        this.R.setScaleType(ImageView.ScaleType.CENTER);
        this.R.setOutlineProvider(new rj((byte) 8));
        this.Q.addView(this.R, b1f.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
        this.R.setOnClickListener(new fb7(this, (byte) 14));
        this.R.setOnLongClickListener(new xt(this, (byte) 8));
        TextPaint textPaint = this.V;
        textPaint.setTextSize(am.M(12.0f));
        textPaint.setTypeface(am.o());
        vb vbVar = new vb((byte) 25, context, this);
        this.T = vbVar;
        vbVar.setAlpha(0.0f);
        this.T.setScaleX(0.2f);
        this.T.setScaleY(0.2f);
        this.S.addView(this.T, b1f.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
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
        if (i == ru7.s) {
            removeSelfFromStack(true);
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jxb(this.r, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.X9));
        return arrayList;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        vw3 vw3Var = this.P;
        if (vw3Var != null && vw3Var.e) {
            if (z) {
                vw3Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ye9 ye9Var = this.r;
        if (ye9Var != null) {
            ye9Var.getViewTreeObserver().addOnPreDrawListener(new ib(this, (byte) 7));
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        ArrayList arrayList;
        zx4 a = zx4.a();
        ArrayList arrayList2 = a.c;
        wx4 wx4Var = this.f;
        if (!arrayList2.contains(wx4Var)) {
            arrayList2.add(wx4Var);
        }
        vx4 vx4Var = a.d;
        boolean z = false;
        df8 df8Var = new df8(this, (byte) 0);
        dq dqVar = this.e;
        dqVar.q(vx4Var, df8Var);
        if (((vx4) dqVar.b) != null) {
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
        ru7.f(this.currentAccount).b(this, ru7.s);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        vw3 vw3Var = this.P;
        if (vw3Var != null) {
            vw3Var.q();
        }
        zx4.a().c(this.f);
        ru7.f(this.currentAccount).n(this, ru7.s);
        super.onFragmentDestroy();
    }

    @Override
    public final void onResume() {
        super.onResume();
        t82 t82Var = this.s;
        if (t82Var != null) {
            t82Var.f();
        }
        vw3 vw3Var = this.P;
        if (vw3Var != null) {
            vw3Var.v();
        }
        ye9 ye9Var = this.r;
        if (ye9Var != null) {
            ye9Var.getViewTreeObserver().addOnPreDrawListener(new ib(this, (byte) 7));
        }
    }
}
