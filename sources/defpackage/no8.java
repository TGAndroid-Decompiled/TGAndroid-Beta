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
public final class no8 extends e implements a38 {
    public final byte H;
    public boolean I;
    public final boolean J;
    public final boolean K;
    public final rx1 L;
    public byte M;
    public boolean N;
    public o8 O;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout P;
    public c8[] Q;
    public FrameLayout R;
    public b14 S;
    public af6 T;
    public ImageView U;
    public lo8 V;
    public wb W;
    public View X;
    public final TextPaint Y;
    public final RectF Z;
    public Editable a;
    public final Paint a0;
    public final HashMap b;
    public mo8 b0;
    public final ArrayList c;
    public ArrayList d;
    public final dr e;
    public final p35 f;
    public boolean h;
    public byte n;
    public oo9 r;
    public ma2 s;
    public FrameLayout w;
    public TextView x;
    public boolean y;

    public no8(int i, boolean z, boolean z2, rx1 rx1Var) {
        super(null);
        this.b = new HashMap();
        this.c = new ArrayList();
        this.d = null;
        this.e = new dr((byte) 5);
        this.f = new p35(new WeakReference(this), new lf8((byte) 9));
        this.h = false;
        this.n = (byte) 2;
        this.I = true;
        this.N = true;
        this.Y = new TextPaint(1);
        this.Z = new RectF();
        this.a0 = new Paint(1);
        this.L = rx1Var;
        this.H = i;
        this.J = z;
        this.K = z2;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.X9));
    }

    @Override
    public final View createView(Context context) {
        ArrayList arrayList;
        a aVar = this.actionBar;
        int i = ord.b5;
        qsd.h(i, null, aVar);
        a aVar2 = this.actionBar;
        int i2 = ord.d5;
        qsd.l(aVar2, 5, i2, null);
        qsd.l(this.actionBar, 1, i2, null);
        qsd.l(this.actionBar, 3, ord.C5, null);
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setActionBarMenuOnItemClick(new t46(this, (byte) 19));
        s6 y = this.actionBar.y();
        if (this.I) {
            y.a(2, 2131232517).setContentDescription(qo6.M0(2131745398, null));
        }
        t7 a = y.a(0, 2131231253);
        a.setContentDescription(qo6.M0(2131754834, null));
        a.e(1, 2131232280, qo6.M0(2131747361, null));
        lo8 lo8Var = new lo8(this, context);
        this.V = lo8Var;
        qsd.h(i, null, lo8Var);
        this.fragmentView = this.V;
        this.actionBar.setTitle(qo6.M0(2131750364, null));
        oo9 oo9Var = new oo9(context, null);
        this.r = oo9Var;
        oo9Var.setPadding(an.M(6.0f), an.M(4.0f), an.M(6.0f), an.M(54.0f));
        this.r.setClipToPadding(false);
        this.r.setHorizontalScrollBarEnabled(false);
        this.r.setVerticalScrollBarEnabled(false);
        this.r.setLayoutManager(new xh6(1, false));
        this.r.setDrawingCacheEnabled(false);
        this.V.addView(this.r, tzg.e(-1, -1, 51));
        oo9 oo9Var2 = this.r;
        ma2 ma2Var = new ma2(this, context, (byte) 9);
        this.s = ma2Var;
        oo9Var2.setAdapter(ma2Var);
        qsd.H(this.r, i, null);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-8355712);
        this.x.setTextSize(1, 20.0f);
        this.x.setGravity(17);
        this.x.setVisibility(8);
        this.x.setText(qo6.M0(2131747749, null));
        this.V.addView(this.x, tzg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.x.setOnTouchListener(new q72((byte) 14));
        FrameLayout frameLayout = new FrameLayout(context);
        this.w = frameLayout;
        frameLayout.setVisibility(8);
        this.V.addView(this.w, tzg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        radialProgressView.setProgressColor(-11371101);
        this.w.addView(radialProgressView, tzg.e(-2, -2, 17));
        View view = new View(context);
        this.X = view;
        view.setBackgroundResource(2131231247);
        this.X.setTranslationY(an.M(48.0f));
        this.V.addView(this.X, tzg.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.R = frameLayout2;
        qsd.h(i, null, frameLayout2);
        this.R.setVisibility(4);
        this.R.setTranslationY(an.M(48.0f));
        this.V.addView(this.R, tzg.e(-1, 48, 83));
        this.R.setOnTouchListener(new q72((byte) 15));
        b14 b14Var = this.S;
        if (b14Var != null) {
            b14Var.q();
        }
        this.S = new b14(context, this.V, null, 1, false, null);
        this.S.setFilters(new InputFilter[]{new InputFilter.LengthFilter(kq7.w1(mfe.w0).J0())});
        this.S.setHint(qo6.M0(2131754447, null));
        o04 editText = this.S.getEditText();
        editText.setMaxLines(1);
        editText.setSingleLine(true);
        this.R.addView(this.S, tzg.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
        Editable editable = this.a;
        if (editable != null) {
            this.S.setText(editable);
        }
        af6 af6Var = new af6((byte) 7, context, this);
        this.T = af6Var;
        af6Var.setFocusable(true);
        this.T.setFocusableInTouchMode(true);
        this.T.setVisibility(4);
        this.T.setScaleX(0.2f);
        this.T.setScaleY(0.2f);
        this.T.setAlpha(0.0f);
        this.V.addView(this.T, tzg.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        this.U = new ImageView(context);
        this.U.setBackgroundDrawable(ord.g0(an.M(56.0f), ord.v0(null, ord.M5, false), ord.v0(null, ord.N5, false)));
        this.U.setImageResource(2131230880);
        this.U.setImportantForAccessibility(2);
        qsd.s(this.U, ord.O5, null, PorterDuff.Mode.MULTIPLY);
        this.U.setScaleType(ImageView.ScaleType.CENTER);
        this.U.setOutlineProvider(new sk((byte) 6));
        this.T.addView(this.U, tzg.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
        this.U.setOnClickListener(new pw6(this, (byte) 17));
        this.U.setOnLongClickListener(new yu(this, (byte) 9));
        TextPaint textPaint = this.Y;
        textPaint.setTextSize(an.M(12.0f));
        textPaint.setTypeface(an.o());
        wb wbVar = new wb((byte) 25, context, this);
        this.W = wbVar;
        wbVar.setAlpha(0.0f);
        this.W.setScaleX(0.2f);
        this.W.setScaleY(0.2f);
        this.V.addView(this.W, tzg.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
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
        if (i == e38.s) {
            removeSelfFromStack(true);
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ssd(this.r, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.R9));
        return arrayList;
    }

    public final void h0(j17 j17Var) {
        if (j17Var != null) {
            bq8 bq8Var = new bq8(0, j17Var, this.b, this.c, this.H, this.K, this.L, false);
            Editable text = this.S.getText();
            this.a = text;
            bq8Var.d = text;
            b14 b14Var = bq8Var.h0;
            if (b14Var != null) {
                b14Var.setText(text);
            }
            bq8Var.w0 = new kc5(this, (byte) 17);
            bq8Var.s0(this.M, this.N);
            presentFragment(bq8Var);
            return;
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        boolean z = this.J;
        byte b = this.H;
        boolean z2 = this.K;
        if (z) {
            jq8 jq8Var = new jq8(hashMap, arrayList, b, z2, this.L);
            Editable text2 = this.S.getText();
            this.a = text2;
            bq8 bq8Var2 = jq8Var.a;
            if (bq8Var2 != null) {
                bq8Var2.d = text2;
                b14 b14Var2 = bq8Var2.h0;
                if (b14Var2 != null) {
                    b14Var2.setText(text2);
                }
            }
            ko8 ko8Var = new ko8(this, hashMap, arrayList, (byte) 1);
            bq8Var2.w0 = ko8Var;
            bq8 bq8Var3 = jq8Var.b;
            bq8Var3.w0 = ko8Var;
            bq8Var2.x0 = new zl8(jq8Var, (byte) 2);
            bq8Var3.x0 = new bl3(jq8Var, (byte) 29);
            byte b2 = this.M;
            boolean z3 = this.N;
            bq8Var2.s0(b2, z3);
            bq8Var3.s0(b2, z3);
            presentFragment(jq8Var);
            return;
        }
        bq8 bq8Var4 = new bq8(0, j17Var, hashMap, arrayList, b, z2, this.L, false);
        Editable text3 = this.S.getText();
        this.a = text3;
        bq8Var4.d = text3;
        b14 b14Var3 = bq8Var4.h0;
        if (b14Var3 != null) {
            b14Var3.setText(text3);
        }
        bq8Var4.w0 = new ko8(this, hashMap, arrayList, (byte) 0);
        bq8Var4.s0(this.M, this.N);
        presentFragment(bq8Var4);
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
                if (obj instanceof t17) {
                    t17 t17Var = (t17) obj;
                    String str2 = t17Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = t17Var.I;
                    }
                    obj2.e = t17Var.c;
                    obj2.f = t17Var.g;
                    obj2.k = t17Var.s;
                    obj2.o = t17Var.b;
                    CharSequence charSequence = t17Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = t17Var.n;
                    obj2.j = t17Var.r;
                    obj2.h = t17Var.x;
                } else if (obj instanceof x17) {
                    x17 x17Var = (x17) obj;
                    String str3 = x17Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = x17Var;
                    }
                    obj2.e = x17Var.c;
                    obj2.f = x17Var.g;
                    obj2.k = x17Var.s;
                    CharSequence charSequence2 = x17Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = x17Var.n;
                    obj2.j = x17Var.r;
                    obj2.h = x17Var.x;
                    TLRPC.BotInlineResult botInlineResult = x17Var.N;
                    if (botInlineResult != null && x17Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = x17Var.O;
                    }
                    System.currentTimeMillis();
                }
            }
            this.b0.h(arrayList2);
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
            an.x1(this.S.getEditText());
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
        af6 af6Var = this.T;
        float f5 = 0.2f;
        float f6 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.2f;
        }
        af6Var.setScaleX(f);
        af6 af6Var2 = this.T;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.2f;
        }
        af6Var2.setScaleY(f2);
        af6 af6Var3 = this.T;
        float f7 = 0.0f;
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        af6Var3.setAlpha(f3);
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
            M = an.M(48.0f);
        }
        frameLayout3.setTranslationY(M);
        View view = this.X;
        if (!z) {
            f7 = an.M(48.0f);
        }
        view.setTranslationY(f7);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        b14 b14Var = this.S;
        if (b14Var != null && b14Var.e) {
            if (z) {
                b14Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        oo9 oo9Var = this.r;
        if (oo9Var != null) {
            oo9Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 7));
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        ArrayList arrayList;
        s35 a = s35.a();
        ArrayList arrayList2 = a.c;
        p35 p35Var = this.f;
        if (!arrayList2.contains(p35Var)) {
            arrayList2.add(p35Var);
        }
        o35 o35Var = a.d;
        boolean z = false;
        jo8 jo8Var = new jo8(this, (byte) 0);
        dr drVar = this.e;
        drVar.q(o35Var, jo8Var);
        if (((o35) drVar.b) != null) {
            byte b = this.H;
            if (b != 1 && b != 2 && b != 10 && this.I) {
                arrayList = (ArrayList) drVar.d;
            } else {
                arrayList = (ArrayList) drVar.e;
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
        e38.f(this.currentAccount).b(this, e38.s);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        b14 b14Var = this.S;
        if (b14Var != null) {
            b14Var.q();
        }
        s35.a().c(this.f);
        e38.f(this.currentAccount).n(this, e38.s);
        super.onFragmentDestroy();
    }

    @Override
    public final void onResume() {
        super.onResume();
        ma2 ma2Var = this.s;
        if (ma2Var != null) {
            ma2Var.f();
        }
        b14 b14Var = this.S;
        if (b14Var != null) {
            b14Var.v();
        }
        oo9 oo9Var = this.r;
        if (oo9Var != null) {
            oo9Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 7));
        }
    }
}
