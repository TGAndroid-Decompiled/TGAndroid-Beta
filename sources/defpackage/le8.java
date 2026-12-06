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
public final class le8 extends e implements ut7 {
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
    public tw3 P;
    public p66 Q;
    public ImageView R;
    public je8 S;
    public vb T;
    public View U;
    public final TextPaint V;
    public final RectF W;
    public final Paint X;
    public ke8 Y;
    public Editable a;
    public final HashMap b;
    public final ArrayList c;
    public ArrayList d;
    public final wp e;
    public final ux4 f;
    public boolean h;
    public byte n;
    public ce9 r;
    public v30 s;
    public FrameLayout w;
    public TextView x;
    public boolean y;

    public le8(int i, boolean z, boolean z2, gw1 gw1Var) {
        super(null);
        this.b = new HashMap();
        this.c = new ArrayList();
        this.d = null;
        this.e = new wp((byte) 4);
        this.f = new ux4(new WeakReference(this), new hb8((byte) 3));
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

    public final void Z(ss6 ss6Var) {
        if (ss6Var != null) {
            zf8 zf8Var = new zf8(0, ss6Var, this.b, this.c, this.E, this.H, this.I, false);
            Editable text = this.P.getText();
            this.a = text;
            zf8Var.d = text;
            tw3 tw3Var = zf8Var.e0;
            if (tw3Var != null) {
                tw3Var.setText(text);
            }
            zf8Var.t0 = new ad3(this, (byte) 28);
            zf8Var.k0(this.J, this.K);
            presentFragment(zf8Var);
            return;
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        boolean z = this.G;
        byte b = this.E;
        boolean z2 = this.H;
        if (z) {
            hg8 hg8Var = new hg8(hashMap, arrayList, b, z2, this.I);
            Editable text2 = this.P.getText();
            this.a = text2;
            zf8 zf8Var2 = hg8Var.a;
            if (zf8Var2 != null) {
                zf8Var2.d = text2;
                tw3 tw3Var2 = zf8Var2.e0;
                if (tw3Var2 != null) {
                    tw3Var2.setText(text2);
                }
            }
            ie8 ie8Var = new ie8(this, hashMap, arrayList, (byte) 1);
            zf8Var2.t0 = ie8Var;
            zf8 zf8Var3 = hg8Var.b;
            zf8Var3.t0 = ie8Var;
            zf8Var2.u0 = new kt4(hg8Var, (byte) 23);
            zf8Var3.u0 = new xu4(hg8Var, (byte) 22);
            byte b2 = this.J;
            boolean z3 = this.K;
            zf8Var2.k0(b2, z3);
            zf8Var3.k0(b2, z3);
            presentFragment(hg8Var);
            return;
        }
        zf8 zf8Var4 = new zf8(0, ss6Var, hashMap, arrayList, b, z2, this.I, false);
        Editable text3 = this.P.getText();
        this.a = text3;
        zf8Var4.d = text3;
        tw3 tw3Var3 = zf8Var4.e0;
        if (tw3Var3 != null) {
            tw3Var3.setText(text3);
        }
        zf8Var4.t0 = new ie8(this, hashMap, arrayList, (byte) 0);
        zf8Var4.k0(this.J, this.K);
        presentFragment(zf8Var4);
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
                if (obj instanceof ct6) {
                    ct6 ct6Var = (ct6) obj;
                    String str2 = ct6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = ct6Var.I;
                    }
                    obj2.e = ct6Var.c;
                    obj2.f = ct6Var.g;
                    obj2.k = ct6Var.s;
                    obj2.o = ct6Var.b;
                    CharSequence charSequence = ct6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = ct6Var.n;
                    obj2.j = ct6Var.r;
                    obj2.h = ct6Var.x;
                } else if (obj instanceof gt6) {
                    gt6 gt6Var = (gt6) obj;
                    String str3 = gt6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = gt6Var;
                    }
                    obj2.e = gt6Var.c;
                    obj2.f = gt6Var.g;
                    obj2.k = gt6Var.s;
                    CharSequence charSequence2 = gt6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = gt6Var.n;
                    obj2.j = gt6Var.r;
                    obj2.h = gt6Var.x;
                    TLRPC.BotInlineResult botInlineResult = gt6Var.N;
                    if (botInlineResult != null && gt6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = gt6Var.O;
                    }
                    System.currentTimeMillis();
                }
            }
            this.Y.h(arrayList2);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.da));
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
            ul.v1(this.P.getEditText());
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
        p66 p66Var = this.Q;
        float f5 = 0.2f;
        float f6 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.2f;
        }
        p66Var.setScaleX(f);
        p66 p66Var2 = this.Q;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.2f;
        }
        p66Var2.setScaleY(f2);
        p66 p66Var3 = this.Q;
        float f7 = 0.0f;
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        p66Var3.setAlpha(f3);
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
            M = ul.M(48.0f);
        }
        frameLayout3.setTranslationY(M);
        View view = this.U;
        if (!z) {
            f7 = ul.M(48.0f);
        }
        view.setTranslationY(f7);
    }

    @Override
    public final View createView(Context context) {
        ArrayList arrayList;
        a aVar = this.actionBar;
        int i = svb.h5;
        qwb.h(i, null, aVar);
        a aVar2 = this.actionBar;
        int i2 = svb.j5;
        qwb.l(aVar2, 5, i2, null);
        qwb.l(this.actionBar, 1, i2, null);
        qwb.l(this.actionBar, 3, svb.I5, null);
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setActionBarMenuOnItemClick(new mw5(this, (byte) 18));
        s6 x = this.actionBar.x();
        if (this.F) {
            x.a(2, 2131232510).setContentDescription(fg6.M0(2131745509, null));
        }
        t7 a = x.a(0, 2131231250);
        a.setContentDescription(fg6.M0(2131754834, null));
        a.e(1, 2131232273, fg6.M0(2131747471, null));
        je8 je8Var = new je8(this, context);
        this.S = je8Var;
        qwb.h(i, null, je8Var);
        this.fragmentView = this.S;
        this.actionBar.setTitle(fg6.M0(2131750438, null));
        ce9 ce9Var = new ce9(context, null);
        this.r = ce9Var;
        ce9Var.setPadding(ul.M(6.0f), ul.M(4.0f), ul.M(6.0f), ul.M(54.0f));
        this.r.setClipToPadding(false);
        this.r.setHorizontalScrollBarEnabled(false);
        this.r.setVerticalScrollBarEnabled(false);
        this.r.setLayoutManager(new l96(1, false));
        this.r.setDrawingCacheEnabled(false);
        this.S.addView(this.r, n0f.e(-1, -1, 51));
        ce9 ce9Var2 = this.r;
        v30 v30Var = new v30(this, context, (byte) 10);
        this.s = v30Var;
        ce9Var2.setAdapter(v30Var);
        qwb.H(this.r, i, null);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-8355712);
        this.x.setTextSize(1, 20.0f);
        this.x.setGravity(17);
        this.x.setVisibility(8);
        this.x.setText(fg6.M0(2131747859, null));
        this.S.addView(this.x, n0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.x.setOnTouchListener(new i12((byte) 18));
        FrameLayout frameLayout = new FrameLayout(context);
        this.w = frameLayout;
        frameLayout.setVisibility(8);
        this.S.addView(this.w, n0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        radialProgressView.setProgressColor(-11371101);
        this.w.addView(radialProgressView, n0f.e(-2, -2, 17));
        View view = new View(context);
        this.U = view;
        view.setBackgroundResource(2131231244);
        this.U.setTranslationY(ul.M(48.0f));
        this.S.addView(this.U, n0f.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.O = frameLayout2;
        qwb.h(i, null, frameLayout2);
        this.O.setVisibility(4);
        this.O.setTranslationY(ul.M(48.0f));
        this.S.addView(this.O, n0f.e(-1, 48, 83));
        this.O.setOnTouchListener(new i12((byte) 19));
        tw3 tw3Var = this.P;
        if (tw3Var != null) {
            tw3Var.q();
        }
        this.P = new tw3(context, this.S, null, 1, false, null);
        this.P.setFilters(new InputFilter[]{new InputFilter.LengthFilter(qh7.s1(uic.t0).H0())});
        this.P.setHint(fg6.M0(2131754447, null));
        fw3 editText = this.P.getEditText();
        editText.setMaxLines(1);
        editText.setSingleLine(true);
        this.O.addView(this.P, n0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
        Editable editable = this.a;
        if (editable != null) {
            this.P.setText(editable);
        }
        p66 p66Var = new p66((byte) 7, context, this);
        this.Q = p66Var;
        p66Var.setFocusable(true);
        this.Q.setFocusableInTouchMode(true);
        this.Q.setVisibility(4);
        this.Q.setScaleX(0.2f);
        this.Q.setScaleY(0.2f);
        this.Q.setAlpha(0.0f);
        this.S.addView(this.Q, n0f.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        this.R = new ImageView(context);
        this.R.setBackgroundDrawable(svb.h0(ul.M(56.0f), svb.x0(null, svb.S5, false), svb.x0(null, svb.T5, false)));
        this.R.setImageResource(2131230879);
        this.R.setImportantForAccessibility(2);
        qwb.s(this.R, svb.U5, null, PorterDuff.Mode.MULTIPLY);
        this.R.setScaleType(ImageView.ScaleType.CENTER);
        this.R.setOutlineProvider(new mj((byte) 8));
        this.Q.addView(this.R, n0f.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
        this.R.setOnClickListener(new os7(this, (byte) 11));
        this.R.setOnLongClickListener(new rt(this, (byte) 8));
        TextPaint textPaint = this.V;
        textPaint.setTextSize(ul.M(12.0f));
        textPaint.setTypeface(ul.o());
        vb vbVar = new vb((byte) 25, context, this);
        this.T = vbVar;
        vbVar.setAlpha(0.0f);
        this.T.setScaleX(0.2f);
        this.T.setScaleY(0.2f);
        this.S.addView(this.T, n0f.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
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
        if (i == yt7.s) {
            removeSelfFromStack(true);
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new swb(this.r, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.X9));
        return arrayList;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        tw3 tw3Var = this.P;
        if (tw3Var != null && tw3Var.e) {
            if (z) {
                tw3Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ce9 ce9Var = this.r;
        if (ce9Var != null) {
            ce9Var.getViewTreeObserver().addOnPreDrawListener(new ib(this, (byte) 8));
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        ArrayList arrayList;
        xx4 a = xx4.a();
        ArrayList arrayList2 = a.c;
        ux4 ux4Var = this.f;
        if (!arrayList2.contains(ux4Var)) {
            arrayList2.add(ux4Var);
        }
        tx4 tx4Var = a.d;
        boolean z = false;
        he8 he8Var = new he8(this, (byte) 0);
        wp wpVar = this.e;
        wpVar.q(tx4Var, he8Var);
        if (((tx4) wpVar.b) != null) {
            byte b = this.E;
            if (b != 1 && b != 2 && b != 10 && this.F) {
                arrayList = (ArrayList) wpVar.d;
            } else {
                arrayList = (ArrayList) wpVar.e;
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
        yt7.f(this.currentAccount).b(this, yt7.s);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        tw3 tw3Var = this.P;
        if (tw3Var != null) {
            tw3Var.q();
        }
        xx4.a().c(this.f);
        yt7.f(this.currentAccount).n(this, yt7.s);
        super.onFragmentDestroy();
    }

    @Override
    public final void onResume() {
        super.onResume();
        v30 v30Var = this.s;
        if (v30Var != null) {
            v30Var.f();
        }
        tw3 tw3Var = this.P;
        if (tw3Var != null) {
            tw3Var.v();
        }
        ce9 ce9Var = this.r;
        if (ce9Var != null) {
            ce9Var.getViewTreeObserver().addOnPreDrawListener(new ib(this, (byte) 8));
        }
    }
}
