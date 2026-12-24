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
public final class ro8 extends e implements f38 {
    public final byte H;
    public boolean I;
    public final boolean J;
    public final boolean K;
    public final yx1 L;
    public byte M;
    public boolean N;
    public o8 O;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout P;
    public c8[] Q;
    public FrameLayout R;
    public g14 S;
    public if6 T;
    public ImageView U;
    public po8 V;
    public wb W;
    public View X;
    public final TextPaint Y;
    public final RectF Z;
    public Editable a;
    public final Paint a0;
    public final HashMap b;
    public qo8 b0;
    public final ArrayList c;
    public ArrayList d;
    public final fr e;
    public final u35 f;
    public boolean h;
    public byte n;
    public uo9 r;
    public ta2 s;
    public FrameLayout w;
    public TextView x;
    public boolean y;

    public ro8(int i, boolean z, boolean z2, yx1 yx1Var) {
        super(null);
        this.b = new HashMap();
        this.c = new ArrayList();
        this.d = null;
        this.e = new fr((byte) 5);
        this.f = new u35(new WeakReference(this), new qf8((byte) 9));
        this.h = false;
        this.n = (byte) 2;
        this.I = true;
        this.N = true;
        this.Y = new TextPaint(1);
        this.Z = new RectF();
        this.a0 = new Paint(1);
        this.L = yx1Var;
        this.H = i;
        this.J = z;
        this.K = z2;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.X9));
    }

    @Override
    public final View createView(Context context) {
        ArrayList arrayList;
        a aVar = this.actionBar;
        int i = l8c.b5;
        n9c.h(i, null, aVar);
        a aVar2 = this.actionBar;
        int i2 = l8c.d5;
        n9c.l(aVar2, 5, i2, null);
        n9c.l(this.actionBar, 1, i2, null);
        n9c.l(this.actionBar, 3, l8c.C5, null);
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setActionBarMenuOnItemClick(new b56(this, (byte) 19));
        s6 y = this.actionBar.y();
        if (this.I) {
            y.a(2, 2131232517).setContentDescription(xo6.M0(2131745395, null));
        }
        t7 a = y.a(0, 2131231253);
        a.setContentDescription(xo6.M0(2131754834, null));
        a.e(1, 2131232280, xo6.M0(2131747358, null));
        po8 po8Var = new po8(this, context);
        this.V = po8Var;
        n9c.h(i, null, po8Var);
        this.fragmentView = this.V;
        this.actionBar.setTitle(xo6.M0(2131750365, null));
        uo9 uo9Var = new uo9(context, null);
        this.r = uo9Var;
        uo9Var.setPadding(cn.M(6.0f), cn.M(4.0f), cn.M(6.0f), cn.M(54.0f));
        this.r.setClipToPadding(false);
        this.r.setHorizontalScrollBarEnabled(false);
        this.r.setVerticalScrollBarEnabled(false);
        this.r.setLayoutManager(new di6(1, false));
        this.r.setDrawingCacheEnabled(false);
        this.V.addView(this.r, mgf.e(-1, -1, 51));
        uo9 uo9Var2 = this.r;
        ta2 ta2Var = new ta2(this, context, (byte) 9);
        this.s = ta2Var;
        uo9Var2.setAdapter(ta2Var);
        n9c.H(this.r, i, null);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-8355712);
        this.x.setTextSize(1, 20.0f);
        this.x.setGravity(17);
        this.x.setVisibility(8);
        this.x.setText(xo6.M0(2131747746, null));
        this.V.addView(this.x, mgf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.x.setOnTouchListener(new x72((byte) 14));
        FrameLayout frameLayout = new FrameLayout(context);
        this.w = frameLayout;
        frameLayout.setVisibility(8);
        this.V.addView(this.w, mgf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        radialProgressView.setProgressColor(-11371101);
        this.w.addView(radialProgressView, mgf.e(-2, -2, 17));
        View view = new View(context);
        this.X = view;
        view.setBackgroundResource(2131231247);
        this.X.setTranslationY(cn.M(48.0f));
        this.V.addView(this.X, mgf.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.R = frameLayout2;
        n9c.h(i, null, frameLayout2);
        this.R.setVisibility(4);
        this.R.setTranslationY(cn.M(48.0f));
        this.V.addView(this.R, mgf.e(-1, 48, 83));
        this.R.setOnTouchListener(new x72((byte) 15));
        g14 g14Var = this.S;
        if (g14Var != null) {
            g14Var.q();
        }
        this.S = new g14(context, this.V, null, 1, false, null);
        this.S.setFilters(new InputFilter[]{new InputFilter.LengthFilter(pq7.v1(hwc.w0).I0())});
        this.S.setHint(xo6.M0(2131754447, null));
        t04 editText = this.S.getEditText();
        editText.setMaxLines(1);
        editText.setSingleLine(true);
        this.R.addView(this.S, mgf.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
        Editable editable = this.a;
        if (editable != null) {
            this.S.setText(editable);
        }
        if6 if6Var = new if6((byte) 7, context, this);
        this.T = if6Var;
        if6Var.setFocusable(true);
        this.T.setFocusableInTouchMode(true);
        this.T.setVisibility(4);
        this.T.setScaleX(0.2f);
        this.T.setScaleY(0.2f);
        this.T.setAlpha(0.0f);
        this.V.addView(this.T, mgf.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        this.U = new ImageView(context);
        this.U.setBackgroundDrawable(l8c.g0(cn.M(56.0f), l8c.v0(null, l8c.M5, false), l8c.v0(null, l8c.N5, false)));
        this.U.setImageResource(2131230880);
        this.U.setImportantForAccessibility(2);
        n9c.s(this.U, l8c.O5, null, PorterDuff.Mode.MULTIPLY);
        this.U.setScaleType(ImageView.ScaleType.CENTER);
        this.U.setOutlineProvider(new tk((byte) 6));
        this.T.addView(this.U, mgf.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
        this.U.setOnClickListener(new jx6(this, (byte) 16));
        this.U.setOnLongClickListener(new av(this, (byte) 9));
        TextPaint textPaint = this.Y;
        textPaint.setTextSize(cn.M(12.0f));
        textPaint.setTypeface(cn.o());
        wb wbVar = new wb((byte) 25, context, this);
        this.W = wbVar;
        wbVar.setAlpha(0.0f);
        this.W.setScaleX(0.2f);
        this.W.setScaleY(0.2f);
        this.V.addView(this.W, mgf.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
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
        if (i == j38.s) {
            removeSelfFromStack(true);
        }
    }

    public final void g0(q17 q17Var) {
        if (q17Var != null) {
            gq8 gq8Var = new gq8(0, q17Var, this.b, this.c, this.H, this.K, this.L, false);
            Editable text = this.S.getText();
            this.a = text;
            gq8Var.d = text;
            g14 g14Var = gq8Var.h0;
            if (g14Var != null) {
                g14Var.setText(text);
            }
            gq8Var.w0 = new lo4(this, (byte) 26);
            gq8Var.r0(this.M, this.N);
            presentFragment(gq8Var);
            return;
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        boolean z = this.J;
        byte b = this.H;
        boolean z2 = this.K;
        if (z) {
            oq8 oq8Var = new oq8(hashMap, arrayList, b, z2, this.L);
            Editable text2 = this.S.getText();
            this.a = text2;
            gq8 gq8Var2 = oq8Var.a;
            if (gq8Var2 != null) {
                gq8Var2.d = text2;
                g14 g14Var2 = gq8Var2.h0;
                if (g14Var2 != null) {
                    g14Var2.setText(text2);
                }
            }
            oo8 oo8Var = new oo8(this, hashMap, arrayList, (byte) 1);
            gq8Var2.w0 = oo8Var;
            gq8 gq8Var3 = oq8Var.b;
            gq8Var3.w0 = oo8Var;
            gq8Var2.x0 = new oo4(oq8Var, (byte) 26);
            gq8Var3.x0 = new zp8(oq8Var, (byte) 1);
            byte b2 = this.M;
            boolean z3 = this.N;
            gq8Var2.r0(b2, z3);
            gq8Var3.r0(b2, z3);
            presentFragment(oq8Var);
            return;
        }
        gq8 gq8Var4 = new gq8(0, q17Var, hashMap, arrayList, b, z2, this.L, false);
        Editable text3 = this.S.getText();
        this.a = text3;
        gq8Var4.d = text3;
        g14 g14Var3 = gq8Var4.h0;
        if (g14Var3 != null) {
            g14Var3.setText(text3);
        }
        gq8Var4.w0 = new oo8(this, hashMap, arrayList, (byte) 0);
        gq8Var4.r0(this.M, this.N);
        presentFragment(gq8Var4);
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new p9c(this.r, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.R9));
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
                if (obj instanceof a27) {
                    a27 a27Var = (a27) obj;
                    String str2 = a27Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = a27Var.I;
                    }
                    obj2.e = a27Var.c;
                    obj2.f = a27Var.g;
                    obj2.k = a27Var.s;
                    obj2.o = a27Var.b;
                    CharSequence charSequence = a27Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = a27Var.n;
                    obj2.j = a27Var.r;
                    obj2.h = a27Var.x;
                } else if (obj instanceof e27) {
                    e27 e27Var = (e27) obj;
                    String str3 = e27Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = e27Var;
                    }
                    obj2.e = e27Var.c;
                    obj2.f = e27Var.g;
                    obj2.k = e27Var.s;
                    CharSequence charSequence2 = e27Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = e27Var.n;
                    obj2.j = e27Var.r;
                    obj2.h = e27Var.x;
                    TLRPC.BotInlineResult botInlineResult = e27Var.N;
                    if (botInlineResult != null && e27Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = e27Var.O;
                    }
                    System.currentTimeMillis();
                }
            }
            this.b0.k(arrayList2);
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
            cn.x1(this.S.getEditText());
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
        if6 if6Var = this.T;
        float f5 = 0.2f;
        float f6 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.2f;
        }
        if6Var.setScaleX(f);
        if6 if6Var2 = this.T;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.2f;
        }
        if6Var2.setScaleY(f2);
        if6 if6Var3 = this.T;
        float f7 = 0.0f;
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        if6Var3.setAlpha(f3);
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
            M = cn.M(48.0f);
        }
        frameLayout3.setTranslationY(M);
        View view = this.X;
        if (!z) {
            f7 = cn.M(48.0f);
        }
        view.setTranslationY(f7);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        g14 g14Var = this.S;
        if (g14Var != null && g14Var.e) {
            if (z) {
                g14Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        uo9 uo9Var = this.r;
        if (uo9Var != null) {
            uo9Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 7));
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        ArrayList arrayList;
        x35 a = x35.a();
        ArrayList arrayList2 = a.c;
        u35 u35Var = this.f;
        if (!arrayList2.contains(u35Var)) {
            arrayList2.add(u35Var);
        }
        t35 t35Var = a.d;
        boolean z = false;
        no8 no8Var = new no8(this, (byte) 0);
        fr frVar = this.e;
        frVar.q(t35Var, no8Var);
        if (((t35) frVar.b) != null) {
            byte b = this.H;
            if (b != 1 && b != 2 && b != 10 && this.I) {
                arrayList = (ArrayList) frVar.d;
            } else {
                arrayList = (ArrayList) frVar.e;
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
        j38.f(this.currentAccount).b(this, j38.s);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        g14 g14Var = this.S;
        if (g14Var != null) {
            g14Var.q();
        }
        x35.a().c(this.f);
        j38.f(this.currentAccount).n(this, j38.s);
        super.onFragmentDestroy();
    }

    @Override
    public final void onResume() {
        super.onResume();
        ta2 ta2Var = this.s;
        if (ta2Var != null) {
            ta2Var.f();
        }
        g14 g14Var = this.S;
        if (g14Var != null) {
            g14Var.v();
        }
        uo9 uo9Var = this.r;
        if (uo9Var != null) {
            uo9Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 7));
        }
    }
}
