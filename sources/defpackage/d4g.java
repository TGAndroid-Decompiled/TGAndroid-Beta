package defpackage;

import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Wallet.WalletEngine2;
public final class d4g extends FrameLayout {
    public final Rect H;
    public final Rect I;
    public final int[] J;
    public final int[] K;
    public final l95 L;
    public final ne M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public final TextView[] R;
    public final EditText a;
    public final TextView b;
    public final TextView c;
    public final ImageView d;
    public final wue e;
    public Runnable f;
    public Runnable h;
    public Runnable n;
    public Runnable r;
    public PopupWindow s;
    public boolean w;
    public LinearLayout x;
    public ImageView y;

    public d4g(int i, wue wueVar, Context context, boolean z) {
        super(context);
        float f;
        this.H = new Rect();
        this.I = new Rect();
        this.J = new int[2];
        this.K = new int[2];
        this.L = new l95(this, (byte) 4);
        this.M = new ne(this, (byte) 4);
        this.R = new TextView[3];
        this.e = wueVar;
        int M = pm.M(16.0f);
        int i2 = ave.U6;
        Drawable Z = ave.Z(M, ave.q1(0.5f, ave.u0(i2, wueVar)));
        xve K = bwe.K(0.5f, i2);
        setBackground(Z);
        bwe.j(this, Z, K, null, wueVar);
        setPadding(pm.M(20.0f), 0, pm.M(11.0f), 0);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(15.0f);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        textView.setText((i + 1) + ".");
        bwe.X(textView, ave.u6, wueVar);
        addView(textView, g2i.d(22, -2.0f, 16, 0.0f, 0.0f, 8.0f, 0.0f));
        setClipChildren(false);
        EditText editText = new EditText(context);
        this.a = editText;
        editText.setTextSize(16.0f);
        editText.setGravity(16);
        editText.setBackground(null);
        editText.setPadding(0, pm.M(15.0f), 0, pm.M(15.0f));
        editText.setIncludeFontPadding(false);
        editText.setSingleLine(true);
        editText.setImeOptions(5);
        editText.setTypeface(Typeface.DEFAULT);
        bwe.D(editText, ave.t6, wueVar);
        bwe.X(editText, ave.A6, wueVar);
        editText.setHint("");
        editText.setOnFocusChangeListener(new au0(this, (byte) 21));
        editText.addTextChangedListener(new yhb(this, (byte) 13));
        if (z) {
            f = 64.0f;
        } else {
            f = 8.0f;
        }
        addView(editText, g2i.d(-1, -1.0f, 16, 30.0f, 0.0f, f, 0.0f));
        editText.setOnEditorActionListener(new lef(this, (byte) 5));
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, g2i.e(-2, -2, 21));
        if (z) {
            TextView textView2 = new TextView(context);
            this.c = textView2;
            textView2.setTextSize(14.0f);
            textView2.setTypeface(pm.o());
            textView2.setGravity(17);
            qp8.y(textView2, ave.k6, wueVar, null, 2131742441);
            textView2.setPadding(pm.M(12.0f), pm.M(6.0f), pm.M(12.0f), pm.M(6.0f));
            int M2 = pm.M(28.0f);
            int i3 = ave.X5;
            ShapeDrawable Z2 = ave.Z(M2, ave.u0(i3, wueVar));
            xve M3 = bwe.M(i3);
            textView2.setBackground(Z2);
            bwe.j(textView2, Z2, M3, null, wueVar);
            textView2.setOnClickListener(new View.OnClickListener(this) {
                public final d4g b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    CharSequence text;
                    byte b = r2;
                    d4g d4gVar = this.b;
                    switch (b) {
                        case 0:
                            EditText editText2 = d4gVar.a;
                            try {
                                ClipboardManager clipboardManager = (ClipboardManager) d4gVar.getContext().getSystemService("clipboard");
                                if (clipboardManager != null && clipboardManager.hasPrimaryClip() && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() > 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                                    editText2.setText(text.toString().trim());
                                    editText2.setSelection(editText2.getText().length());
                                    Runnable runnable = d4gVar.h;
                                    if (runnable != null) {
                                        runnable.run();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            } catch (Exception unused) {
                                return;
                            }
                        default:
                            EditText editText3 = d4gVar.a;
                            editText3.setText("");
                            editText3.setSelection(0);
                            return;
                    }
                }
            });
            frameLayout.addView(textView2, g2i.e(-2, -2, 17));
        } else {
            this.c = null;
        }
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        bwe.s(imageView, ave.s6, wueVar, PorterDuff.Mode.SRC_IN);
        imageView.setImageResource(2131231250);
        int i4 = ave.c6;
        rq9 d0 = ave.d0(ave.u0(i4, wueVar), 3, -1);
        xve M4 = bwe.M(i4);
        imageView.setBackground(d0);
        bwe.j(imageView, d0, null, M4, wueVar);
        imageView.setVisibility(8);
        imageView.setFocusable(false);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final d4g b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                CharSequence text;
                byte b = r2;
                d4g d4gVar = this.b;
                switch (b) {
                    case 0:
                        EditText editText2 = d4gVar.a;
                        try {
                            ClipboardManager clipboardManager = (ClipboardManager) d4gVar.getContext().getSystemService("clipboard");
                            if (clipboardManager != null && clipboardManager.hasPrimaryClip() && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() > 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                                editText2.setText(text.toString().trim());
                                editText2.setSelection(editText2.getText().length());
                                Runnable runnable = d4gVar.h;
                                if (runnable != null) {
                                    runnable.run();
                                    return;
                                }
                                return;
                            }
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    default:
                        EditText editText3 = d4gVar.a;
                        editText3.setText("");
                        editText3.setSelection(0);
                        return;
                }
            }
        });
        frameLayout.addView(imageView, g2i.e(28, 28, 17));
        e();
        d();
    }

    public final void a() {
        PopupWindow popupWindow = this.s;
        if (popupWindow != null && popupWindow.isShowing()) {
            this.s.dismiss();
        }
    }

    public final boolean b() {
        String lowerCase = this.a.getText().toString().trim().toLowerCase();
        if (lowerCase.isEmpty()) {
            return true;
        }
        for (String str : WalletEngine2.getMnemonicWordlist()) {
            if (str.equals(lowerCase)) {
                return true;
            }
        }
        return false;
    }

    public final void c() {
        int i;
        int height;
        float f;
        Rect rect = this.H;
        getWindowVisibleDisplayFrame(rect);
        int[] iArr = this.J;
        getLocationOnScreen(iArr);
        int[] iArr2 = this.K;
        getLocationInWindow(iArr2);
        Rect rect2 = this.I;
        if (!getLocalVisibleRect(rect2)) {
            a();
            return;
        }
        rect2.offset(iArr[0], iArr[1]);
        if (!Rect.intersects(rect2, rect)) {
            a();
            return;
        }
        LinearLayout linearLayout = (LinearLayout) this.s.getContentView();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(Math.min(pm.M(260.0f), rect.width()), Integer.MIN_VALUE), 0);
        int measuredWidth = linearLayout.getMeasuredWidth();
        int measuredHeight = linearLayout.getMeasuredHeight();
        int M = pm.M(9.0f);
        if (getHeight() + iArr[1] + M + measuredHeight > rect.bottom) {
            i = 1;
        } else {
            i = 0;
        }
        if (i != 0 && (iArr[1] - M) - measuredHeight < rect.top) {
            a();
            return;
        }
        if (linearLayout.indexOfChild(this.y) != i) {
            linearLayout.removeView(this.y);
            linearLayout.addView(this.y, i);
            ImageView imageView = this.y;
            if (i != 0) {
                f = 180.0f;
            } else {
                f = 0.0f;
            }
            imageView.setRotation(f);
        }
        int max = Math.max(rect.left, Math.min(((getWidth() - measuredWidth) / 2) + iArr[0], rect.right - measuredWidth));
        if (i != 0) {
            height = (iArr[1] - M) - measuredHeight;
        } else {
            height = getHeight() + iArr[1] + M;
        }
        int i2 = (max + iArr2[0]) - iArr[0];
        int i3 = (height + iArr2[1]) - iArr[1];
        if (this.s.isShowing()) {
            if (this.N != i2 || this.O != i3 || this.P != measuredWidth || this.Q != measuredHeight) {
                this.s.update(i2, i3, measuredWidth, measuredHeight);
            }
        } else {
            this.s.setWidth(measuredWidth);
            this.s.setHeight(measuredHeight);
            this.s.showAtLocation(this, 51, i2, i3);
            getViewTreeObserver().addOnGlobalLayoutListener(this.L);
            getViewTreeObserver().addOnScrollChangedListener(this.M);
        }
        this.N = i2;
        this.O = i3;
        this.P = measuredWidth;
        this.Q = measuredHeight;
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d4g.d():void");
    }

    public final void e() {
        boolean z;
        int i;
        if (!this.w && this.a.getText().length() <= 0) {
            z = false;
        } else {
            z = true;
        }
        if (this.w) {
            i = ave.k7;
        } else if (z) {
            i = ave.A6;
        } else {
            i = ave.u6;
        }
        bwe.X(this.b, i, this.e);
    }

    public final void f(String str) {
        String[] mnemonicWordlist;
        ShapeDrawable shapeDrawable;
        int i;
        if (this.a.hasFocus() && !TextUtils.isEmpty(str) && str.length() >= 1 && WalletEngine2.getMnemonicWordlist().length != 0) {
            ArrayList arrayList = new ArrayList();
            for (String str2 : WalletEngine2.getMnemonicWordlist()) {
                if (str2.startsWith(str) && !str2.equals(str)) {
                    arrayList.add(str2);
                    if (arrayList.size() >= 3) {
                        break;
                    }
                }
            }
            if (arrayList.isEmpty()) {
                a();
                return;
            }
            Context context = getContext();
            PopupWindow popupWindow = this.s;
            TextView[] textViewArr = this.R;
            if (popupWindow == null) {
                PopupWindow popupWindow2 = new PopupWindow(context);
                this.s = popupWindow2;
                popupWindow2.setOutsideTouchable(false);
                this.s.setFocusable(false);
                this.s.setInputMethodMode(1);
                this.s.setBackgroundDrawable(null);
                this.s.setElevation(pm.M(8.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setClipToPadding(false);
                ImageView imageView = new ImageView(context);
                this.y = imageView;
                imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                this.y.setColorFilter(new PorterDuffColorFilter(-872415232, PorterDuff.Mode.SRC_IN));
                this.y.setImageResource(2131232881);
                linearLayout.addView(this.y, g2i.t(18, 9, 1, 0, 0, 0, 0));
                LinearLayout linearLayout2 = new LinearLayout(context);
                this.x = linearLayout2;
                linearLayout2.setOrientation(0);
                this.x.setGravity(16);
                this.x.setPadding(pm.M(3.0f), pm.M(3.0f), pm.M(3.0f), pm.M(3.0f));
                this.x.setClipToPadding(false);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(-872415232);
                gradientDrawable.setCornerRadius(pm.M(8.0f));
                this.x.setBackground(gradientDrawable);
                for (int i2 = 0; i2 < 3; i2++) {
                    TextView textView = new TextView(context);
                    textView.setTextSize(14.0f);
                    textView.setTypeface(pm.r1("fonts/rmedium.ttf"));
                    textView.setGravity(17);
                    textView.setIncludeFontPadding(false);
                    textView.setSingleLine(true);
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setMaxWidth(pm.M(140.0f));
                    textView.setPadding(pm.M(14.0f), pm.M(9.0f), pm.M(14.0f), pm.M(9.0f));
                    textView.setVisibility(8);
                    textView.setOnClickListener(new c4g(this, i2, (byte) 0));
                    textViewArr[i2] = textView;
                    LinearLayout linearLayout3 = this.x;
                    if (i2 == 0) {
                        i = 0;
                    } else {
                        i = 12;
                    }
                    linearLayout3.addView(textView, g2i.t(-2, -2, 16, i, 0, 0, 0));
                }
                linearLayout.addView(this.x, g2i.o(-2, -2));
                this.s.setContentView(linearLayout);
                this.s.setWidth(-2);
                this.s.setHeight(-2);
                this.s.setOnDismissListener(new a7(this, (byte) 7));
            }
            for (int i3 = 0; i3 < 3; i3++) {
                TextView textView2 = textViewArr[i3];
                if (i3 < arrayList.size()) {
                    String str3 = (String) arrayList.get(i3);
                    SpannableString spannableString = new SpannableString(str3);
                    int min = Math.min(str.length(), str3.length());
                    spannableString.setSpan(new ForegroundColorSpan(-4539718), 0, min, 33);
                    spannableString.setSpan(new ForegroundColorSpan(-1), min, str3.length(), 33);
                    textView2.setText(spannableString);
                    if (i3 == 0) {
                        shapeDrawable = ave.Z(pm.M(5.0f), 452984831);
                    } else {
                        shapeDrawable = null;
                    }
                    textView2.setBackground(shapeDrawable);
                    textView2.setVisibility(0);
                } else {
                    textView2.setText("");
                    textView2.setBackground(null);
                    textView2.setVisibility(8);
                }
            }
            c();
            return;
        }
        a();
    }

    public String getWord() {
        return this.a.getText().toString().trim();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(pm.M(256.0f), View.MeasureSpec.getSize(i)), View.MeasureSpec.getMode(i)), i2);
    }

    public void setError(boolean z) {
        if (this.w != z) {
            this.w = z;
            ImageView imageView = this.d;
            EditText editText = this.a;
            wue wueVar = this.e;
            if (z) {
                int M = pm.M(16.0f);
                int i = ave.l7;
                ShapeDrawable Z = ave.Z(M, ave.q1(0.24f, ave.u0(i, wueVar)));
                xve K = bwe.K(0.24f, i);
                setBackground(Z);
                bwe.j(this, Z, K, null, wueVar);
                int i2 = ave.k7;
                bwe.X(this.b, i2, wueVar);
                bwe.X(editText, i2, wueVar);
                if (imageView != null) {
                    bwe.s(imageView, i2, wueVar, PorterDuff.Mode.SRC_IN);
                }
                pm.G3(this);
            } else {
                int M2 = pm.M(16.0f);
                int i3 = ave.U6;
                ShapeDrawable Z2 = ave.Z(M2, ave.q1(0.5f, ave.u0(i3, wueVar)));
                xve K2 = bwe.K(0.5f, i3);
                setBackground(Z2);
                bwe.j(this, Z2, K2, null, wueVar);
                bwe.X(editText, ave.A6, wueVar);
                if (imageView != null) {
                    bwe.s(imageView, ave.s6, wueVar, PorterDuff.Mode.SRC_IN);
                }
                e();
                d();
            }
            Runnable runnable = this.n;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public void setOnErrorClearListener(Runnable runnable) {
        this.n = runnable;
    }

    public void setOnNextListener(Runnable runnable) {
        this.r = runnable;
    }

    public void setOnPasteListener(Runnable runnable) {
        this.h = runnable;
    }

    public void setOnTextChangedListener(Runnable runnable) {
        this.f = runnable;
    }

    public void setText(String str) {
        EditText editText = this.a;
        editText.setText(str);
        editText.setSelection(str.length());
        setError(false);
        e();
        d();
        a();
    }
}
