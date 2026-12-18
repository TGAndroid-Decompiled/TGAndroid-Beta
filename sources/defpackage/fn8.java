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
public final class fn8 extends e implements r18 {
    public final byte H;
    public boolean I;
    public final boolean J;
    public final boolean K;
    public final zw1 L;
    public byte M;
    public boolean N;
    public o8 O;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout P;
    public c8[] Q;
    public FrameLayout R;
    public yz3 S;
    public la6 T;
    public ImageView U;
    public dn8 V;
    public wb W;
    public View X;
    public final TextPaint Y;
    public final RectF Z;
    public Editable a;
    public final Paint a0;
    public final HashMap b;
    public en8 b0;
    public final ArrayList c;
    public ArrayList d;
    public final fq e;
    public final q25 f;
    public boolean h;
    public byte n;
    public bn9 r;
    public w92 s;
    public FrameLayout w;
    public TextView x;
    public boolean y;

    public fn8(int i, boolean z, boolean z2, zw1 zw1Var) {
        super(null);
        this.b = new HashMap();
        this.c = new ArrayList();
        this.d = null;
        this.e = new fq((byte) 4);
        this.f = new q25(new WeakReference(this), new ce8((byte) 9));
        this.h = false;
        this.n = (byte) 2;
        this.I = true;
        this.N = true;
        this.Y = new TextPaint(1);
        this.Z = new RectF();
        this.a0 = new Paint(1);
        this.L = zw1Var;
        this.H = i;
        this.J = z;
        this.K = z2;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.X9));
    }

    @Override
    public final View createView(Context context) {
        ArrayList arrayList;
        a aVar = this.actionBar;
        int i = j6c.b5;
        m7c.h(i, null, aVar);
        a aVar2 = this.actionBar;
        int i2 = j6c.d5;
        m7c.l(aVar2, 5, i2, null);
        m7c.l(this.actionBar, 1, i2, null);
        m7c.l(this.actionBar, 3, j6c.C5, null);
        this.actionBar.setBackButtonImage(2131231248);
        this.actionBar.setActionBarMenuOnItemClick(new t36(this, (byte) 19));
        s6 w = this.actionBar.w();
        if (this.I) {
            w.a(2, 2131232516).setContentDescription(on6.M0(2131745440, null));
        }
        t7 a = w.a(0, 2131231252);
        a.setContentDescription(on6.M0(2131754834, null));
        a.e(1, 2131232279, on6.M0(2131747402, null));
        dn8 dn8Var = new dn8(this, context);
        this.V = dn8Var;
        m7c.h(i, null, dn8Var);
        this.fragmentView = this.V;
        this.actionBar.setTitle(on6.M0(2131750411, null));
        bn9 bn9Var = new bn9(context, null);
        this.r = bn9Var;
        bn9Var.setPadding(cm.M(6.0f), cm.M(4.0f), cm.M(6.0f), cm.M(54.0f));
        this.r.setClipToPadding(false);
        this.r.setHorizontalScrollBarEnabled(false);
        this.r.setVerticalScrollBarEnabled(false);
        this.r.setLayoutManager(new ug6(1, false));
        this.r.setDrawingCacheEnabled(false);
        this.V.addView(this.r, zdf.e(-1, -1, 51));
        bn9 bn9Var2 = this.r;
        w92 w92Var = new w92(this, context, (byte) 9);
        this.s = w92Var;
        bn9Var2.setAdapter(w92Var);
        m7c.H(this.r, i, null);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-8355712);
        this.x.setTextSize(1, 20.0f);
        this.x.setGravity(17);
        this.x.setVisibility(8);
        this.x.setText(on6.M0(2131747790, null));
        this.V.addView(this.x, zdf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.x.setOnTouchListener(new a72((byte) 14));
        FrameLayout frameLayout = new FrameLayout(context);
        this.w = frameLayout;
        frameLayout.setVisibility(8);
        this.V.addView(this.w, zdf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        radialProgressView.setProgressColor(-11371101);
        this.w.addView(radialProgressView, zdf.e(-2, -2, 17));
        View view = new View(context);
        this.X = view;
        view.setBackgroundResource(2131231246);
        this.X.setTranslationY(cm.M(48.0f));
        this.V.addView(this.X, zdf.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.R = frameLayout2;
        m7c.h(i, null, frameLayout2);
        this.R.setVisibility(4);
        this.R.setTranslationY(cm.M(48.0f));
        this.V.addView(this.R, zdf.e(-1, 48, 83));
        this.R.setOnTouchListener(new a72((byte) 15));
        yz3 yz3Var = this.S;
        if (yz3Var != null) {
            yz3Var.q();
        }
        this.S = new yz3(context, this.V, null, 1, false, null);
        this.S.setFilters(new InputFilter[]{new InputFilter.LengthFilter(ep7.s1(ztc.w0).H0())});
        this.S.setHint(on6.M0(2131754447, null));
        lz3 editText = this.S.getEditText();
        editText.setMaxLines(1);
        editText.setSingleLine(true);
        this.R.addView(this.S, zdf.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
        Editable editable = this.a;
        if (editable != null) {
            this.S.setText(editable);
        }
        la6 la6Var = new la6((byte) 8, context, this);
        this.T = la6Var;
        la6Var.setFocusable(true);
        this.T.setFocusableInTouchMode(true);
        this.T.setVisibility(4);
        this.T.setScaleX(0.2f);
        this.T.setScaleY(0.2f);
        this.T.setAlpha(0.0f);
        this.V.addView(this.T, zdf.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        this.U = new ImageView(context);
        this.U.setBackgroundDrawable(j6c.f0(cm.M(56.0f), j6c.v0(null, j6c.M5, false), j6c.v0(null, j6c.N5, false)));
        this.U.setImageResource(2131230879);
        this.U.setImportantForAccessibility(2);
        m7c.s(this.U, j6c.O5, null, PorterDuff.Mode.MULTIPLY);
        this.U.setScaleType(ImageView.ScaleType.CENTER);
        this.U.setOutlineProvider(new tj((byte) 6));
        this.T.addView(this.U, zdf.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
        this.U.setOnClickListener(new k67(this, (byte) 15));
        this.U.setOnLongClickListener(new au(this, (byte) 9));
        TextPaint textPaint = this.Y;
        textPaint.setTextSize(cm.M(12.0f));
        textPaint.setTypeface(cm.o());
        wb wbVar = new wb((byte) 25, context, this);
        this.W = wbVar;
        wbVar.setAlpha(0.0f);
        this.W.setScaleX(0.2f);
        this.W.setScaleY(0.2f);
        this.V.addView(this.W, zdf.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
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
        if (i == v18.s) {
            removeSelfFromStack(true);
        }
    }

    public final void g0(f07 f07Var) {
        if (f07Var != null) {
            so8 so8Var = new so8(0, f07Var, this.b, this.c, this.H, this.K, this.L, false);
            Editable text = this.S.getText();
            this.a = text;
            so8Var.d = text;
            yz3 yz3Var = so8Var.h0;
            if (yz3Var != null) {
                yz3Var.setText(text);
            }
            so8Var.w0 = new hn4(this, (byte) 25);
            so8Var.r0(this.M, this.N);
            presentFragment(so8Var);
            return;
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        boolean z = this.J;
        byte b = this.H;
        boolean z2 = this.K;
        if (z) {
            ap8 ap8Var = new ap8(hashMap, arrayList, b, z2, this.L);
            Editable text2 = this.S.getText();
            this.a = text2;
            so8 so8Var2 = ap8Var.a;
            if (so8Var2 != null) {
                so8Var2.d = text2;
                yz3 yz3Var2 = so8Var2.h0;
                if (yz3Var2 != null) {
                    yz3Var2.setText(text2);
                }
            }
            cn8 cn8Var = new cn8(this, hashMap, arrayList, (byte) 1);
            so8Var2.w0 = cn8Var;
            so8 so8Var3 = ap8Var.b;
            so8Var3.w0 = cn8Var;
            so8Var2.x0 = new kn4(ap8Var);
            so8Var3.x0 = new kf8(ap8Var, (byte) 3);
            byte b2 = this.M;
            boolean z3 = this.N;
            so8Var2.r0(b2, z3);
            so8Var3.r0(b2, z3);
            presentFragment(ap8Var);
            return;
        }
        so8 so8Var4 = new so8(0, f07Var, hashMap, arrayList, b, z2, this.L, false);
        Editable text3 = this.S.getText();
        this.a = text3;
        so8Var4.d = text3;
        yz3 yz3Var3 = so8Var4.h0;
        if (yz3Var3 != null) {
            yz3Var3.setText(text3);
        }
        so8Var4.w0 = new cn8(this, hashMap, arrayList, (byte) 0);
        so8Var4.r0(this.M, this.N);
        presentFragment(so8Var4);
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o7c(this.r, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.R9));
        return arrayList;
    }

    public final void h0(HashMap hashMap, ArrayList arrayList, boolean z, int i) {
        if (!hashMap.isEmpty() && this.b0 != null && !this.y) {
            this.y = true;
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                Object obj = hashMap.get(arrayList.get(i2));
                ?? obj2 = new Object();
                arrayList2.add(obj2);
                String str = null;
                if (obj instanceof p07) {
                    p07 p07Var = (p07) obj;
                    String str2 = p07Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = p07Var.I;
                    }
                    obj2.e = p07Var.c;
                    obj2.f = p07Var.g;
                    obj2.k = p07Var.s;
                    obj2.o = p07Var.b;
                    CharSequence charSequence = p07Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = p07Var.n;
                    obj2.j = p07Var.r;
                    obj2.h = p07Var.x;
                } else if (obj instanceof t07) {
                    t07 t07Var = (t07) obj;
                    String str3 = t07Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = t07Var;
                    }
                    obj2.e = t07Var.c;
                    obj2.f = t07Var.g;
                    obj2.k = t07Var.s;
                    CharSequence charSequence2 = t07Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = t07Var.n;
                    obj2.j = t07Var.r;
                    obj2.h = t07Var.x;
                    TLRPC.BotInlineResult botInlineResult = t07Var.N;
                    if (botInlineResult != null && t07Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = t07Var.O;
                    }
                    System.currentTimeMillis();
                }
            }
            this.b0.i(arrayList2);
        }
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
            cm.w1(this.S.getEditText());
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
        la6 la6Var = this.T;
        float f5 = 0.2f;
        float f6 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.2f;
        }
        la6Var.setScaleX(f);
        la6 la6Var2 = this.T;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.2f;
        }
        la6Var2.setScaleY(f2);
        la6 la6Var3 = this.T;
        float f7 = 0.0f;
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        la6Var3.setAlpha(f3);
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
            M = cm.M(48.0f);
        }
        frameLayout3.setTranslationY(M);
        View view = this.X;
        if (!z) {
            f7 = cm.M(48.0f);
        }
        view.setTranslationY(f7);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        yz3 yz3Var = this.S;
        if (yz3Var != null && yz3Var.e) {
            if (z) {
                yz3Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        bn9 bn9Var = this.r;
        if (bn9Var != null) {
            bn9Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 7));
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        ArrayList arrayList;
        t25 a = t25.a();
        ArrayList arrayList2 = a.c;
        q25 q25Var = this.f;
        if (!arrayList2.contains(q25Var)) {
            arrayList2.add(q25Var);
        }
        p25 p25Var = a.d;
        boolean z = false;
        bn8 bn8Var = new bn8(this, (byte) 0);
        fq fqVar = this.e;
        fqVar.q(p25Var, bn8Var);
        if (((p25) fqVar.b) != null) {
            byte b = this.H;
            if (b != 1 && b != 2 && b != 10 && this.I) {
                arrayList = (ArrayList) fqVar.d;
            } else {
                arrayList = (ArrayList) fqVar.e;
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
        v18.f(this.currentAccount).b(this, v18.s);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        yz3 yz3Var = this.S;
        if (yz3Var != null) {
            yz3Var.q();
        }
        t25.a().c(this.f);
        v18.f(this.currentAccount).n(this, v18.s);
        super.onFragmentDestroy();
    }

    @Override
    public final void onResume() {
        super.onResume();
        w92 w92Var = this.s;
        if (w92Var != null) {
            w92Var.f();
        }
        yz3 yz3Var = this.S;
        if (yz3Var != null) {
            yz3Var.v();
        }
        bn9 bn9Var = this.r;
        if (bn9Var != null) {
            bn9Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 7));
        }
    }
}
