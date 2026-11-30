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
public abstract class b5a extends Dialog {
    public final int E;
    public final int F;
    public final int G;
    public final int[] H;
    public boolean I;
    public float J;
    public boolean K;
    public ValueAnimator L;
    public float M;
    public boolean N;
    public ValueAnimator O;
    public boolean P;
    public final f5a Q;
    public final o4a a;
    public final ImageReceiver b;
    public final Rect c;
    public final Rect d;
    public final Rect e;
    public final u4a f;
    public final View h;
    public Bitmap n;
    public Paint r;
    public final i46 s;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout w;
    public nx0 x;
    public boolean y;

    public b5a(f5a f5aVar, Context context, u4a u4aVar, View view, o4a o4aVar, trb trbVar) {
        super(context);
        boolean z;
        mp5 b;
        String str;
        ColorFilter colorFilter;
        this.Q = f5aVar;
        Rect rect = new Rect();
        this.c = rect;
        Rect rect2 = new Rect();
        this.d = rect2;
        Rect rect3 = new Rect();
        this.e = rect3;
        int[] iArr = new int[2];
        this.H = iArr;
        this.I = false;
        this.P = false;
        this.a = o4aVar;
        this.f = u4aVar;
        this.h = view;
        final u3a u3aVar = (u3a) this;
        i46 i46Var = new i46((byte) 21, context, u3aVar);
        this.s = i46Var;
        setContentView(i46Var, new ViewGroup.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(new eu8((byte) 4, context, u3aVar), rwe.t(160, 160, 17, 0, 0, 0, 16));
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232584, 0, trbVar, context);
        this.w = actionBarPopupWindow$ActionBarPopupWindowLayout;
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, rwe.t(-2, -2, 17, 0, 0, 0, 0));
        r7.c(true, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, xd6.M0(2131745252, null), false, trbVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                u3a u3aVar2 = u3aVar;
                switch (b2) {
                    case 0:
                        u3aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        u3aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        u3aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        u3aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, xd6.M0(2131745250, null), false, trbVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                u3a u3aVar2 = u3aVar;
                switch (b2) {
                    case 0:
                        u3aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        u3aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        u3aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        u3aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, xd6.M0(2131745249, null), false, trbVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                u3a u3aVar2 = u3aVar;
                switch (b2) {
                    case 0:
                        u3aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        u3aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        u3aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        u3aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, xd6.M0(2131745251, null), false, trbVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                u3a u3aVar2 = u3aVar;
                switch (b2) {
                    case 0:
                        u3aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        u3aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        u3aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        u3aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        r7.c(false, true, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, xd6.M0(2131745247, null), false, trbVar).setOnClickListener(new b19(u3aVar, context, (byte) 7));
        i46Var.addView(linearLayout, rwe.e(-2, -2, 17));
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(2131755178);
            window.setBackgroundDrawable(null);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.gravity = 51;
            attributes.dimAmount = 0.0f;
            attributes.flags = (attributes.flags & (-3)) | (-2147286784);
            i46Var.setOnApplyWindowInsetsListener(new ts(u3aVar));
            attributes.flags |= 1024;
            z = true;
            i46Var.setFitsSystemWindows(true);
            i46Var.setSystemUiVisibility(1284);
            attributes.height = -1;
            if (Build.VERSION.SDK_INT >= 28) {
                attributes.layoutInDisplayCutoutMode = 1;
            }
            window.setAttributes(attributes);
        } else {
            z = true;
        }
        o4aVar.b = z;
        f();
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b = imageReceiver;
        imageReceiver.p0(i46Var);
        imageReceiver.m0(7);
        TLRPC.Document document = o4aVar.d;
        if (document == null) {
            Drawable drawable = o4aVar.F;
            if (drawable instanceof wl) {
                document = ((wl) drawable).e;
            }
        }
        if (document != null) {
            dkb d = yp3.d(document.thumbs, xrb.m6, 0.2f, false);
            TLRPC.PhotoSize x = zc4.x(document.thumbs, 90, false, null, false);
            if ("video/webm".equals(document.mime_type)) {
                b = mp5.b(document);
                if (d != null) {
                    d.e = 512;
                    d.f = 512;
                }
                str = "160_160_g";
            } else {
                if (d != null && a77.K2(document, false)) {
                    d.e = 512;
                    d.f = 512;
                }
                b = mp5.b(document);
                str = "160_160";
            }
            TLRPC.Document document2 = document;
            imageReceiver.Y(b, str, mp5.c(x, document), "160_160", null, null, d, document.size, null, document2, 1);
            if ((o4aVar.F instanceof wl) && (a77.B4(document2) || ((wl) o4aVar.F).c())) {
                if (!a77.B4(document2)) {
                    wl wlVar = (wl) o4aVar.F;
                    SparseArray sparseArray = wl.r;
                    if (wlVar == null || !wlVar.k()) {
                        colorFilter = xrb.n0(trbVar);
                        imageReceiver.p1 = colorFilter;
                    }
                }
                colorFilter = f5aVar.l1;
                imageReceiver.p1 = colorFilter;
            }
        }
        o4aVar.getLocationOnScreen(iArr);
        rect.left = o4aVar.getPaddingLeft() + iArr[0];
        rect.top = o4aVar.getPaddingTop() + iArr[1];
        rect.right = (o4aVar.getWidth() + iArr[0]) - o4aVar.getPaddingRight();
        rect.bottom = (o4aVar.getHeight() + iArr[1]) - o4aVar.getPaddingBottom();
        hl.X1(rect, rect2, this.J, rect3);
        view.getLocationOnScreen(iArr);
        this.E = iArr[0];
        int i = iArr[1];
        this.F = i;
        this.G = view.getHeight() + i;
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
        ValueAnimator valueAnimator = this.O;
        if (valueAnimator != null) {
            if (this.N == z) {
                return;
            }
            valueAnimator.cancel();
        }
        this.N = z;
        float f2 = this.M;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.O = ofFloat;
        ofFloat.addUpdateListener(new q79(this, (byte) 19));
        this.O.addListener(new a5a((byte) 0, this, z));
        ValueAnimator valueAnimator2 = this.O;
        if (z) {
            valueAnimator2.setDuration(360L);
            this.O.setInterpolator(v43.h);
        } else {
            valueAnimator2.setDuration(240L);
            this.O.setInterpolator(v43.g);
        }
        this.O.start();
    }

    public final void b(final boolean z, y4a y4aVar, final y4a y4aVar2, final boolean z2) {
        float f;
        o4a o4aVar = this.a;
        if (o4aVar == null) {
            if (y4aVar != null) {
                y4aVar.run();
                return;
            }
            return;
        }
        ValueAnimator valueAnimator = this.L;
        if (valueAnimator != null) {
            if (this.K == z) {
                return;
            }
            valueAnimator.cancel();
        }
        this.K = z;
        if (z) {
            o4aVar.b = true;
        }
        final boolean[] zArr = new boolean[1];
        float f2 = this.J;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.L = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                y4a y4aVar3;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                b5a b5aVar = b5a.this;
                b5aVar.J = floatValue;
                hl.X1(b5aVar.c, b5aVar.d, floatValue, b5aVar.e);
                b5aVar.s.invalidate();
                boolean z3 = z;
                if (!z3) {
                    b5aVar.w.setAlpha(b5aVar.J);
                }
                if (b5aVar.J < 0.025f && !z3) {
                    if (z2) {
                        b5aVar.a.b = false;
                        b5aVar.Q.i0.invalidate();
                    }
                    lq7.e().k(lq7.k1, 4);
                }
                if (b5aVar.J < 0.5f && !z3 && (y4aVar3 = y4aVar2) != null) {
                    boolean[] zArr2 = zArr;
                    if (!zArr2[0]) {
                        zArr2[0] = true;
                        y4aVar3.run();
                    }
                }
            }
        });
        this.L.addListener(new z4a(this, z, y4aVar2, zArr, z2, y4aVar));
        this.L.setDuration(420L);
        this.L.setInterpolator(v43.h);
        this.L.start();
    }

    public final void c(java.lang.Integer r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b5a.c(java.lang.Integer):void");
    }

    public final void d(Integer num) {
        u4a u4aVar;
        u3a u3aVar = (u3a) this;
        if (num != null && (u4aVar = u3aVar.T.e.V1) != null) {
            u4aVar.run();
        }
        try {
            super.dismiss();
        } catch (Exception unused) {
        }
    }

    @Override
    public void dismiss() {
        if (this.P) {
            return;
        }
        c(null);
        this.P = true;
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
        canvas.drawColor(xrb.w0(null, xrb.d6, false));
        decorView.draw(canvas);
        if (activity instanceof LaunchActivity) {
            LaunchActivity launchActivity = (LaunchActivity) activity;
            if (launchActivity.N().getLastFragment().getVisibleDialog() != null) {
                launchActivity.N().getLastFragment().getVisibleDialog().getWindow().getDecorView().draw(canvas);
            }
        }
        View view = this.h;
        if (view != null) {
            view.getLocationOnScreen(this.H);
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
        lq7.e().k(lq7.j1, 4);
        b(true, null, null, true);
        a(true);
    }
}
