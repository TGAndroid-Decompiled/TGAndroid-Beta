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
public final class eg8 extends e implements uv7 {
    public final byte H;
    public boolean I;
    public final boolean J;
    public final boolean K;
    public final yv1 L;
    public byte M;
    public boolean N;
    public m8 O;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout P;
    public a8[] Q;
    public FrameLayout R;
    public zx3 S;
    public sx5 T;
    public ImageView U;
    public cg8 V;
    public ub W;
    public View X;
    public final TextPaint Y;
    public final RectF Z;
    public Editable a;
    public final Paint a0;
    public final HashMap b;
    public dg8 b0;
    public final ArrayList c;
    public ArrayList d;
    public final qq e;
    public final oz4 f;
    public boolean h;
    public byte n;
    public kf9 r;
    public m82 s;
    public FrameLayout w;
    public TextView x;
    public boolean y;

    public eg8(int i, boolean z, boolean z2, yv1 yv1Var) {
        super(null);
        this.b = new HashMap();
        this.c = new ArrayList();
        this.d = null;
        this.e = new qq((byte) 5);
        this.f = new oz4(new WeakReference(this), new q78((byte) 9));
        this.h = false;
        this.n = (byte) 2;
        this.I = true;
        this.N = true;
        this.Y = new TextPaint(1);
        this.Z = new RectF();
        this.a0 = new Paint(1);
        this.L = yv1Var;
        this.H = i;
        this.J = z;
        this.K = z2;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.X9));
    }

    @Override
    public final View createView(Context context) {
        ArrayList arrayList;
        a aVar = this.actionBar;
        int i = aje.b5;
        cke.h(i, null, aVar);
        a aVar2 = this.actionBar;
        int i2 = aje.d5;
        cke.l(aVar2, 5, i2, null);
        cke.l(this.actionBar, 1, i2, null);
        cke.l(this.actionBar, 3, aje.C5, null);
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setActionBarMenuOnItemClick(new fz5(this, (byte) 20));
        r6 y = this.actionBar.y();
        if (this.I) {
            y.a(2, 2131232517).setContentDescription(ki6.M0(2131745398, null));
        }
        r7 a = y.a(0, 2131231253);
        a.setContentDescription(ki6.M0(2131754834, null));
        a.e(1, 2131232280, ki6.M0(2131747361, null));
        cg8 cg8Var = new cg8(this, context);
        this.V = cg8Var;
        cke.h(i, null, cg8Var);
        this.fragmentView = this.V;
        this.actionBar.setTitle(ki6.M0(2131750364, null));
        kf9 kf9Var = new kf9(context, null);
        this.r = kf9Var;
        kf9Var.setPadding(nm.M(6.0f), nm.M(4.0f), nm.M(6.0f), nm.M(54.0f));
        this.r.setClipToPadding(false);
        this.r.setHorizontalScrollBarEnabled(false);
        this.r.setVerticalScrollBarEnabled(false);
        this.r.setLayoutManager(new tb6(1, false));
        this.r.setDrawingCacheEnabled(false);
        this.V.addView(this.r, nqh.e(-1, -1, 51));
        kf9 kf9Var2 = this.r;
        m82 m82Var = new m82(this, context, (byte) 14);
        this.s = m82Var;
        kf9Var2.setAdapter(m82Var);
        cke.H(this.r, i, null);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-8355712);
        this.x.setTextSize(1, 20.0f);
        this.x.setGravity(17);
        this.x.setVisibility(8);
        this.x.setText(ki6.M0(2131747749, null));
        this.V.addView(this.x, nqh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.x.setOnTouchListener(new q52((byte) 14));
        FrameLayout frameLayout = new FrameLayout(context);
        this.w = frameLayout;
        frameLayout.setVisibility(8);
        this.V.addView(this.w, nqh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        radialProgressView.setProgressColor(-11371101);
        this.w.addView(radialProgressView, nqh.e(-2, -2, 17));
        View view = new View(context);
        this.X = view;
        view.setBackgroundResource(2131231247);
        this.X.setTranslationY(nm.M(48.0f));
        this.V.addView(this.X, nqh.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.R = frameLayout2;
        cke.h(i, null, frameLayout2);
        this.R.setVisibility(4);
        this.R.setTranslationY(nm.M(48.0f));
        this.V.addView(this.R, nqh.e(-1, 48, 83));
        this.R.setOnTouchListener(new q52((byte) 15));
        zx3 zx3Var = this.S;
        if (zx3Var != null) {
            zx3Var.q();
        }
        this.S = new zx3(context, this.V, null, 1, false, null);
        this.S.setFilters(new InputFilter[]{new InputFilter.LengthFilter(gj7.w1(b6f.w0).J0())});
        this.S.setHint(ki6.M0(2131754447, null));
        nx3 editText = this.S.getEditText();
        editText.setMaxLines(1);
        editText.setSingleLine(true);
        this.R.addView(this.S, nqh.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
        Editable editable = this.a;
        if (editable != null) {
            this.S.setText(editable);
        }
        sx5 sx5Var = new sx5((byte) 10, context, this);
        this.T = sx5Var;
        sx5Var.setFocusable(true);
        this.T.setFocusableInTouchMode(true);
        this.T.setVisibility(4);
        this.T.setScaleX(0.2f);
        this.T.setScaleY(0.2f);
        this.T.setAlpha(0.0f);
        this.V.addView(this.T, nqh.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        this.U = new ImageView(context);
        this.U.setBackgroundDrawable(aje.g0(nm.M(56.0f), aje.v0(null, aje.M5, false), aje.v0(null, aje.N5, false)));
        this.U.setImageResource(2131230880);
        this.U.setImportantForAccessibility(2);
        cke.s(this.U, aje.O5, null, PorterDuff.Mode.MULTIPLY);
        this.U.setScaleType(ImageView.ScaleType.CENTER);
        this.U.setOutlineProvider(new hk((byte) 7));
        this.T.addView(this.U, nqh.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
        this.U.setOnClickListener(new hq6(this, (byte) 17));
        this.U.setOnLongClickListener(new ku(this, (byte) 9));
        TextPaint textPaint = this.Y;
        textPaint.setTextSize(nm.M(12.0f));
        textPaint.setTypeface(nm.o());
        ub ubVar = new ub((byte) 26, context, this);
        this.W = ubVar;
        ubVar.setAlpha(0.0f);
        this.W.setScaleX(0.2f);
        this.W.setScaleY(0.2f);
        this.V.addView(this.W, nqh.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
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
        if (i == yv7.s) {
            removeSelfFromStack(true);
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.r, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.R9));
        return arrayList;
    }

    public final void h0(lu6 lu6Var) {
        if (lu6Var != null) {
            sh8 sh8Var = new sh8(0, lu6Var, this.b, this.c, this.H, this.K, this.L, false);
            Editable text = this.S.getText();
            this.a = text;
            sh8Var.d = text;
            zx3 zx3Var = sh8Var.h0;
            if (zx3Var != null) {
                zx3Var.setText(text);
            }
            sh8Var.w0 = new bf3(this, (byte) 29);
            sh8Var.s0(this.M, this.N);
            presentFragment(sh8Var);
            return;
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        boolean z = this.J;
        byte b = this.H;
        boolean z2 = this.K;
        if (z) {
            ai8 ai8Var = new ai8(hashMap, arrayList, b, z2, this.L);
            Editable text2 = this.S.getText();
            this.a = text2;
            sh8 sh8Var2 = ai8Var.a;
            if (sh8Var2 != null) {
                sh8Var2.d = text2;
                zx3 zx3Var2 = sh8Var2.h0;
                if (zx3Var2 != null) {
                    zx3Var2.setText(text2);
                }
            }
            bg8 bg8Var = new bg8(this, hashMap, arrayList, (byte) 1);
            sh8Var2.w0 = bg8Var;
            sh8 sh8Var3 = ai8Var.b;
            sh8Var3.w0 = bg8Var;
            sh8Var2.x0 = new f98(ai8Var, (byte) 4);
            sh8Var3.x0 = new mk4(ai8Var);
            byte b2 = this.M;
            boolean z3 = this.N;
            sh8Var2.s0(b2, z3);
            sh8Var3.s0(b2, z3);
            presentFragment(ai8Var);
            return;
        }
        sh8 sh8Var4 = new sh8(0, lu6Var, hashMap, arrayList, b, z2, this.L, false);
        Editable text3 = this.S.getText();
        this.a = text3;
        sh8Var4.d = text3;
        zx3 zx3Var3 = sh8Var4.h0;
        if (zx3Var3 != null) {
            zx3Var3.setText(text3);
        }
        sh8Var4.w0 = new bg8(this, hashMap, arrayList, (byte) 0);
        sh8Var4.s0(this.M, this.N);
        presentFragment(sh8Var4);
    }

    public final void i0(HashMap hashMap, ArrayList arrayList, boolean z, int i) {
        if (!hashMap.isEmpty() && this.b0 != null && !this.y) {
            this.y = true;
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                Object obj = hashMap.get(arrayList.get(i2));
                ?? obj2 = new Object();
                arrayList2.add(obj2);
                String str = null;
                if (obj instanceof uu6) {
                    uu6 uu6Var = (uu6) obj;
                    String str2 = uu6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = uu6Var.I;
                    }
                    obj2.e = uu6Var.c;
                    obj2.f = uu6Var.g;
                    obj2.k = uu6Var.s;
                    obj2.o = uu6Var.b;
                    CharSequence charSequence = uu6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = uu6Var.n;
                    obj2.j = uu6Var.r;
                    obj2.h = uu6Var.x;
                } else if (obj instanceof yu6) {
                    yu6 yu6Var = (yu6) obj;
                    String str3 = yu6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = yu6Var;
                    }
                    obj2.e = yu6Var.c;
                    obj2.f = yu6Var.g;
                    obj2.k = yu6Var.s;
                    CharSequence charSequence2 = yu6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = yu6Var.n;
                    obj2.j = yu6Var.r;
                    obj2.h = yu6Var.x;
                    frb frbVar = yu6Var.N;
                    if (frbVar != null && yu6Var.H) {
                        obj2.m = frbVar;
                        obj2.n = yu6Var.O;
                    }
                    System.currentTimeMillis();
                }
            }
            this.b0.m(arrayList2);
        }
    }

    public final void j0(boolean z) {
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
            nm.x1(this.S.getEditText());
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
        sx5 sx5Var = this.T;
        float f5 = 0.2f;
        float f6 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.2f;
        }
        sx5Var.setScaleX(f);
        sx5 sx5Var2 = this.T;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.2f;
        }
        sx5Var2.setScaleY(f2);
        sx5 sx5Var3 = this.T;
        float f7 = 0.0f;
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        sx5Var3.setAlpha(f3);
        ub ubVar = this.W;
        if (z) {
            f4 = 1.0f;
        } else {
            f4 = 0.2f;
        }
        ubVar.setScaleX(f4);
        ub ubVar2 = this.W;
        if (z) {
            f5 = 1.0f;
        }
        ubVar2.setScaleY(f5);
        ub ubVar3 = this.W;
        if (!z) {
            f6 = 0.0f;
        }
        ubVar3.setAlpha(f6);
        FrameLayout frameLayout3 = this.R;
        if (z) {
            M = 0.0f;
        } else {
            M = nm.M(48.0f);
        }
        frameLayout3.setTranslationY(M);
        View view = this.X;
        if (!z) {
            f7 = nm.M(48.0f);
        }
        view.setTranslationY(f7);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        zx3 zx3Var = this.S;
        if (zx3Var != null && zx3Var.e) {
            if (z) {
                zx3Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        kf9 kf9Var = this.r;
        if (kf9Var != null) {
            kf9Var.getViewTreeObserver().addOnPreDrawListener(new hb(this, (byte) 7));
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        ArrayList arrayList;
        rz4 a = rz4.a();
        ArrayList arrayList2 = a.c;
        oz4 oz4Var = this.f;
        if (!arrayList2.contains(oz4Var)) {
            arrayList2.add(oz4Var);
        }
        nz4 nz4Var = a.d;
        boolean z = false;
        ag8 ag8Var = new ag8(this, (byte) 0);
        qq qqVar = this.e;
        qqVar.s(nz4Var, ag8Var);
        if (((nz4) qqVar.b) != null) {
            byte b = this.H;
            if (b != 1 && b != 2 && b != 10 && this.I) {
                arrayList = (ArrayList) qqVar.d;
            } else {
                arrayList = (ArrayList) qqVar.e;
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
        yv7.f(this.currentAccount).b(this, yv7.s);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        zx3 zx3Var = this.S;
        if (zx3Var != null) {
            zx3Var.q();
        }
        rz4.a().c(this.f);
        yv7.f(this.currentAccount).n(this, yv7.s);
        super.onFragmentDestroy();
    }

    @Override
    public final void onResume() {
        super.onResume();
        m82 m82Var = this.s;
        if (m82Var != null) {
            m82Var.f();
        }
        zx3 zx3Var = this.S;
        if (zx3Var != null) {
            zx3Var.v();
        }
        kf9 kf9Var = this.r;
        if (kf9Var != null) {
            kf9Var.getViewTreeObserver().addOnPreDrawListener(new hb(this, (byte) 7));
        }
    }
}
