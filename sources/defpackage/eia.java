package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.LaunchActivity;
public abstract class eia extends Dialog {
    public final int H;
    public final int I;
    public final int J;
    public final int[] K;
    public boolean L;
    public float M;
    public boolean N;
    public ValueAnimator O;
    public float P;
    public boolean Q;
    public ValueAnimator R;
    public boolean S;
    public final iia T;
    public final rha a;
    public final ImageReceiver b;
    public final Rect c;
    public final Rect d;
    public final Rect e;
    public final yha f;
    public final View h;
    public Bitmap n;
    public Paint r;
    public final la6 s;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout w;
    public jz0 x;
    public boolean y;

    public eia(iia iiaVar, Context context, yha yhaVar, View view, rha rhaVar, f6c f6cVar) {
        super(context);
        boolean z;
        qy5 b;
        String str;
        ColorFilter colorFilter;
        this.T = iiaVar;
        Rect rect = new Rect();
        this.c = rect;
        Rect rect2 = new Rect();
        this.d = rect2;
        Rect rect3 = new Rect();
        this.e = rect3;
        int[] iArr = new int[2];
        this.K = iArr;
        this.L = false;
        this.S = false;
        this.a = rhaVar;
        this.f = yhaVar;
        this.h = view;
        final xga xgaVar = (xga) this;
        la6 la6Var = new la6((byte) 22, context, xgaVar);
        this.s = la6Var;
        setContentView(la6Var, new ViewGroup.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(new l69((byte) 5, context, xgaVar), zdf.t(160, 160, 17, 0, 0, 0, 16));
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232595, 0, f6cVar, context);
        this.w = actionBarPopupWindow$ActionBarPopupWindowLayout;
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, zdf.t(-2, -2, 17, 0, 0, 0, 0));
        t7.c(true, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, on6.M0(2131745130, null), false, f6cVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                xga xgaVar2 = xgaVar;
                switch (b2) {
                    case 0:
                        xgaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        xgaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        xgaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        xgaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, on6.M0(2131745128, null), false, f6cVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                xga xgaVar2 = xgaVar;
                switch (b2) {
                    case 0:
                        xgaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        xgaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        xgaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        xgaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, on6.M0(2131745127, null), false, f6cVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                xga xgaVar2 = xgaVar;
                switch (b2) {
                    case 0:
                        xgaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        xgaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        xgaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        xgaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, on6.M0(2131745129, null), false, f6cVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                xga xgaVar2 = xgaVar;
                switch (b2) {
                    case 0:
                        xgaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        xgaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        xgaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        xgaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        t7.c(false, true, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, on6.M0(2131745125, null), false, f6cVar).setOnClickListener(new g59(xgaVar, context, (byte) 9));
        la6Var.addView(linearLayout, zdf.e(-2, -2, 17));
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(2131755178);
            window.setBackgroundDrawable(null);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.gravity = 51;
            attributes.dimAmount = 0.0f;
            attributes.flags = (attributes.flags & (-3)) | (-2147286784);
            la6Var.setOnApplyWindowInsetsListener(new vt(xgaVar));
            attributes.flags |= 1024;
            z = true;
            la6Var.setFitsSystemWindows(true);
            la6Var.setSystemUiVisibility(1284);
            attributes.height = -1;
            if (Build.VERSION.SDK_INT >= 28) {
                attributes.layoutInDisplayCutoutMode = 1;
            }
            window.setAttributes(attributes);
        } else {
            z = true;
        }
        rhaVar.b = z;
        f();
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b = imageReceiver;
        imageReceiver.o0(la6Var);
        imageReceiver.l0(7);
        TLRPC.Document document = rhaVar.d;
        if (document == null) {
            Drawable drawable = rhaVar.H;
            if (drawable instanceof rm) {
                document = ((rm) drawable).e;
            }
        }
        if (document != null) {
            oyb d = av3.d(document.thumbs, j6c.g6, 0.2f, false);
            TLRPC.PhotoSize x = kj4.x(document.thumbs, 90, false, null, false);
            if ("video/webm".equals(document.mime_type)) {
                b = qy5.b(document);
                if (d != null) {
                    d.d = 512;
                    d.e = 512;
                }
                str = "160_160_g";
            } else {
                if (d != null && ug7.P2(document, false)) {
                    d.d = 512;
                    d.e = 512;
                }
                b = qy5.b(document);
                str = "160_160";
            }
            TLRPC.Document document2 = document;
            imageReceiver.X(b, str, qy5.c(x, document), "160_160", null, null, d, document.size, null, document2, 1);
            if ((rhaVar.H instanceof rm) && (ug7.G4(document2) || ((rm) rhaVar.H).c())) {
                if (!ug7.G4(document2)) {
                    rm rmVar = (rm) rhaVar.H;
                    SparseArray sparseArray = rm.r;
                    if (rmVar == null || !rmVar.k()) {
                        colorFilter = j6c.l0(f6cVar);
                        imageReceiver.r1 = colorFilter;
                    }
                }
                colorFilter = iiaVar.o1;
                imageReceiver.r1 = colorFilter;
            }
        }
        rhaVar.getLocationOnScreen(iArr);
        rect.left = rhaVar.getPaddingLeft() + iArr[0];
        rect.top = rhaVar.getPaddingTop() + iArr[1];
        rect.right = (rhaVar.getWidth() + iArr[0]) - rhaVar.getPaddingRight();
        rect.bottom = (rhaVar.getHeight() + iArr[1]) - rhaVar.getPaddingBottom();
        cm.Z1(rect, rect2, this.M, rect3);
        view.getLocationOnScreen(iArr);
        this.H = iArr[0];
        int i = iArr[1];
        this.I = i;
        this.J = view.getHeight() + i;
    }

    public static WindowInsets e(View view, WindowInsets windowInsets) {
        view.requestLayout();
        if (Build.VERSION.SDK_INT >= 30) {
            return WindowInsets.CONSUMED;
        }
        return windowInsets.consumeSystemWindowInsets();
    }

    public final void a(boolean z) {
        float f;
        ValueAnimator valueAnimator = this.R;
        if (valueAnimator != null) {
            if (this.Q == z) {
                return;
            }
            valueAnimator.cancel();
        }
        this.Q = z;
        float f2 = this.P;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.R = ofFloat;
        ofFloat.addUpdateListener(new vha(this, (byte) 1));
        this.R.addListener(new ro4((byte) 29, this, z));
        ValueAnimator valueAnimator2 = this.R;
        if (z) {
            valueAnimator2.setDuration(360L);
            this.R.setInterpolator(i83.h);
        } else {
            valueAnimator2.setDuration(240L);
            this.R.setInterpolator(i83.g);
        }
        this.R.start();
    }

    public final void b(final boolean z, cia ciaVar, final cia ciaVar2, final boolean z2) {
        float f;
        rha rhaVar = this.a;
        if (rhaVar == null) {
            if (ciaVar != null) {
                ciaVar.run();
                return;
            }
            return;
        }
        ValueAnimator valueAnimator = this.O;
        if (valueAnimator != null) {
            if (this.N == z) {
                return;
            }
            valueAnimator.cancel();
        }
        this.N = z;
        if (z) {
            rhaVar.b = true;
        }
        final boolean[] zArr = new boolean[1];
        float f2 = this.M;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.O = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                cia ciaVar3;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                eia eiaVar = eia.this;
                eiaVar.M = floatValue;
                cm.Z1(eiaVar.c, eiaVar.d, floatValue, eiaVar.e);
                eiaVar.s.invalidate();
                boolean z3 = z;
                if (!z3) {
                    eiaVar.w.setAlpha(eiaVar.M);
                }
                if (eiaVar.M < 0.025f && !z3) {
                    if (z2) {
                        eiaVar.a.b = false;
                        eiaVar.T.l0.invalidate();
                    }
                    v18.e().k(v18.m1, 4);
                }
                if (eiaVar.M < 0.5f && !z3 && (ciaVar3 = ciaVar2) != null) {
                    boolean[] zArr2 = zArr;
                    if (!zArr2[0]) {
                        zArr2[0] = true;
                        ciaVar3.run();
                    }
                }
            }
        });
        this.O.addListener(new dia(this, z, ciaVar2, zArr, z2, ciaVar));
        this.O.setDuration(420L);
        this.O.setInterpolator(i83.h);
        this.O.start();
    }

    public final void c(java.lang.Integer r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eia.c(java.lang.Integer):void");
    }

    public final void d(Integer num) {
        yha yhaVar;
        xga xgaVar = (xga) this;
        if (num != null && (yhaVar = xgaVar.W.e.Y1) != null) {
            yhaVar.run();
        }
        try {
            super.dismiss();
        } catch (Exception unused) {
        }
    }

    @Override
    public void dismiss() {
        if (this.S) {
            return;
        }
        c(null);
        this.S = true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (!dispatchTouchEvent && motionEvent.getAction() == 0) {
            dismiss();
            return false;
        }
        return dispatchTouchEvent;
    }

    public final void f() {
        Activity activity;
        int[] iArr;
        Context context = getContext();
        while (true) {
            if (context instanceof ContextWrapper) {
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            } else {
                activity = null;
                break;
            }
        }
        if (activity == null) {
            return;
        }
        View decorView = activity.getWindow().getDecorView();
        int measuredWidth = (int) (decorView.getMeasuredWidth() / 12.0f);
        int measuredHeight = (int) (decorView.getMeasuredHeight() / 12.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.083333336f, 0.083333336f);
        canvas.drawColor(j6c.v0(null, j6c.X5, false));
        decorView.draw(canvas);
        if (activity instanceof LaunchActivity) {
            LaunchActivity launchActivity = (LaunchActivity) activity;
            if (launchActivity.N().getLastFragment().getVisibleDialog() != null) {
                launchActivity.N().getLastFragment().getVisibleDialog().getWindow().getDecorView().draw(canvas);
            }
        }
        View view = this.h;
        if (view != null) {
            view.getLocationOnScreen(this.K);
            canvas.save();
            canvas.translate(iArr[0], iArr[1]);
            view.draw(canvas);
            canvas.restore();
        }
        Utilities.stackBlurBitmap(createBitmap, Math.max(10, Math.max(measuredWidth, measuredHeight) / 180));
        this.r = new Paint(1);
        this.n = createBitmap;
    }

    @Override
    public final void show() {
        super.show();
        v18.e().k(v18.l1, 4);
        b(true, null, null, true);
        a(true);
    }
}
