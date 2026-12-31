package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.Serializable;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
public final class jj6 extends iqa {
    public boolean H;
    public int I;
    public int J;
    public final tl6 K;
    public final m08[] a;
    public final EditTextBoldCursor[] b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final ImageView f;
    public String h;
    public String n;
    public String r;
    public led s;
    public Bundle w;
    public boolean x;
    public final boolean y;

    public jj6(tl6 tl6Var, Context context, int i) {
        super(context);
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        this.K = tl6Var;
        this.y = i;
        setOrientation(1);
        if (i == 1) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        this.b = new EditTextBoldCursor[i2];
        this.a = new m08[i2];
        TextView textView = new TextView(context);
        this.c = textView;
        float f = 18.0f;
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(pm.o());
        float f2 = 2.0f;
        textView.setLineSpacing(pm.M(2.0f), 1.0f);
        textView.setGravity(49);
        textView.setText(rf6.M0(2131745045, null));
        if (pm.Q1()) {
            i3 = 16;
        } else {
            i3 = 72;
        }
        addView(textView, g2i.t(-2, -2, 1, 8, i3, 8, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity(1);
        textView2.setLineSpacing(pm.M(2.0f), 1.0f);
        addView(textView2, g2i.t(-2, -2, 1, 8, 6, 8, 16));
        final int i6 = 0;
        while (i6 < this.b.length) {
            m08 m08Var = new m08(context, null);
            this.a[i6] = m08Var;
            if (i == 0) {
                if (i6 == 0) {
                    i4 = 2131746741;
                } else {
                    i4 = 2131746739;
                }
            } else {
                i4 = 2131746974;
            }
            m08Var.setText(rf6.M0(i4, null));
            this.b[i6] = new EditTextBoldCursor(context);
            this.b[i6].setCursorSize(pm.M(20.0f));
            this.b[i6].setCursorWidth(1.5f);
            this.b[i6].setImeOptions(268435461);
            this.b[i6].setTextSize(1, f);
            this.b[i6].setMaxLines(1);
            this.b[i6].setBackground(null);
            int M = pm.M(16.0f);
            this.b[i6].setPadding(M, M, M, M);
            if (i == 0) {
                this.b[i6].setInputType(129);
                this.b[i6].setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
            this.b[i6].setTypeface(Typeface.DEFAULT);
            EditTextBoldCursor editTextBoldCursor = this.b[i6];
            if (rf6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            editTextBoldCursor.setGravity(i5);
            EditTextBoldCursor editTextBoldCursor2 = this.b[i6];
            if (i6 == 0 && i == 0) {
                z = true;
            } else {
                z = false;
            }
            editTextBoldCursor2.addTextChangedListener(new xx1(this, z));
            float f3 = f2;
            this.b[i6].setOnFocusChangeListener(new au0(m08Var, (byte) 7));
            if (z) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                linearLayout.setGravity(16);
                linearLayout.addView(this.b[i6], g2i.l(1.0f, 0, -2));
                ImageView imageView = new ImageView(context);
                this.f = imageView;
                imageView.setImageResource(2131232239);
                pm.Y3(imageView, true, 0.1f, true, false);
                imageView.setOnClickListener(new View.OnClickListener(this) {
                    public final jj6 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        int i7;
                        int i8;
                        byte b = r2;
                        jj6 jj6Var = this.b;
                        switch (b) {
                            case 0:
                                ImageView imageView2 = jj6Var.f;
                                EditTextBoldCursor[] editTextBoldCursorArr = jj6Var.b;
                                jj6Var.H = !jj6Var.H;
                                for (int i9 = 0; i9 < editTextBoldCursorArr.length; i9++) {
                                    int selectionStart = editTextBoldCursorArr[i9].getSelectionStart();
                                    int selectionEnd = editTextBoldCursorArr[i9].getSelectionEnd();
                                    EditTextBoldCursor editTextBoldCursor3 = editTextBoldCursorArr[i9];
                                    if (jj6Var.H) {
                                        i8 = 144;
                                    } else {
                                        i8 = 128;
                                    }
                                    editTextBoldCursor3.setInputType(i8 | 1);
                                    editTextBoldCursorArr[i9].setSelection(selectionStart, selectionEnd);
                                }
                                imageView2.setTag(Boolean.valueOf(jj6Var.H));
                                if (jj6Var.H) {
                                    i7 = ave.f6;
                                } else {
                                    i7 = ave.B6;
                                }
                                bwe.s(imageView2, i7, null, PorterDuff.Mode.SRC_ATOP);
                                return;
                            default:
                                if (!jj6Var.y) {
                                    jj6Var.n(null, null);
                                    return;
                                } else {
                                    jj6Var.n(jj6Var.n, null);
                                    return;
                                }
                        }
                    }
                });
                linearLayout.addView(imageView, g2i.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
                m08Var.addView(linearLayout, g2i.c(-2.0f, -1));
            } else {
                m08Var.addView(this.b[i6], g2i.c(-2.0f, -1));
            }
            m08Var.e(this.b[i6]);
            addView(m08Var, g2i.t(-1, -2, 1, 16, 16, 16, 0));
            this.b[i6].setOnEditorActionListener(new TextView.OnEditorActionListener() {
                @Override
                public final boolean onEditorAction(TextView textView3, int i7, KeyEvent keyEvent) {
                    jj6 jj6Var = jj6.this;
                    if (i6 == 0) {
                        EditTextBoldCursor[] editTextBoldCursorArr = jj6Var.b;
                        if (editTextBoldCursorArr.length == 2) {
                            editTextBoldCursorArr[1].requestFocus();
                            return true;
                        }
                    }
                    if (i7 == 5) {
                        jj6Var.h(null);
                        return true;
                    }
                    return false;
                }
            });
            i6++;
            f2 = f3;
            f = 18.0f;
        }
        float f4 = f2;
        TextView textView3 = this.d;
        if (i == 0) {
            textView3.setText(rf6.M0(2131746740, "PleaseEnterNewFirstPasswordLogin"));
        } else {
            textView3.setText(rf6.M0(2131746972, "PasswordHintTextLogin"));
        }
        TextView textView4 = new TextView(context);
        this.e = textView4;
        textView4.setGravity(19);
        textView4.setTextSize(1, 15.0f);
        textView4.setLineSpacing(pm.M(f4), 1.0f);
        textView4.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        textView4.setText(rf6.M0(2131742126, null));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(textView4, g2i.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout, g2i.r(-1, -1, 80));
        c27.r(textView4);
        textView4.setOnClickListener(new View.OnClickListener(this) {
            public final jj6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                int i7;
                int i8;
                byte b = r2;
                jj6 jj6Var = this.b;
                switch (b) {
                    case 0:
                        ImageView imageView2 = jj6Var.f;
                        EditTextBoldCursor[] editTextBoldCursorArr = jj6Var.b;
                        jj6Var.H = !jj6Var.H;
                        for (int i9 = 0; i9 < editTextBoldCursorArr.length; i9++) {
                            int selectionStart = editTextBoldCursorArr[i9].getSelectionStart();
                            int selectionEnd = editTextBoldCursorArr[i9].getSelectionEnd();
                            EditTextBoldCursor editTextBoldCursor3 = editTextBoldCursorArr[i9];
                            if (jj6Var.H) {
                                i8 = 144;
                            } else {
                                i8 = 128;
                            }
                            editTextBoldCursor3.setInputType(i8 | 1);
                            editTextBoldCursorArr[i9].setSelection(selectionStart, selectionEnd);
                        }
                        imageView2.setTag(Boolean.valueOf(jj6Var.H));
                        if (jj6Var.H) {
                            i7 = ave.f6;
                        } else {
                            i7 = ave.B6;
                        }
                        bwe.s(imageView2, i7, null, PorterDuff.Mode.SRC_ATOP);
                        return;
                    default:
                        if (!jj6Var.y) {
                            jj6Var.n(null, null);
                            return;
                        } else {
                            jj6Var.n(jj6Var.n, null);
                            return;
                        }
                }
            }
        });
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c(boolean z) {
        this.K.O1(true, true);
        this.w = null;
        this.x = false;
        return true;
    }

    @Override
    public final void d() {
        this.x = false;
    }

    @Override
    public String getHeaderName() {
        return rf6.M0(2131747867, "NewPassword");
    }

    @Override
    public final void h(String str) {
        if (!this.x) {
            EditTextBoldCursor[] editTextBoldCursorArr = this.b;
            String obj = editTextBoldCursorArr[0].getText().toString();
            int length = obj.length();
            tl6 tl6Var = this.K;
            if (length == 0) {
                if (tl6Var.getParentActivity() != null) {
                    try {
                        editTextBoldCursorArr[0].performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    pm.E3(editTextBoldCursorArr[0]);
                }
            } else if (!this.y) {
                if (!obj.equals(editTextBoldCursorArr[1].getText().toString())) {
                    if (tl6Var.getParentActivity() == null) {
                        return;
                    }
                    try {
                        editTextBoldCursorArr[1].performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                    pm.E3(editTextBoldCursorArr[1]);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("emailCode", this.h);
                bundle.putString("new_password", obj);
                bundle.putString("password", this.r);
                tl6Var.a2(10, true, bundle, false);
            } else {
                this.x = true;
                tl6Var.R1(0, true);
                n(this.n, obj);
            }
        }
    }

    @Override
    public final void j() {
        pm.i3(new zv5(this, (byte) 17), tl6.G0);
    }

    @Override
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("recoveryview_params" + (this.y ? 1 : 0));
        this.w = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override
    public final void l(Bundle bundle) {
        if (this.w != null) {
            bundle.putBundle("recoveryview_params" + (this.y ? 1 : 0), this.w);
        }
    }

    @Override
    public final void m(Bundle bundle, boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        if (bundle == null) {
            return;
        }
        int i = 0;
        while (true) {
            editTextBoldCursorArr = this.b;
            if (i >= editTextBoldCursorArr.length) {
                break;
            }
            editTextBoldCursorArr[i].setText("");
            i++;
        }
        this.w = bundle;
        this.h = bundle.getString("emailCode");
        String string = this.w.getString("password");
        this.r = string;
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.w(string));
            led a = led.a(serializedData, serializedData.readInt32(false), false);
            this.s = a;
            TwoStepVerificationActivity.m0(a);
        }
        this.n = this.w.getString("new_password");
        this.K.d2(editTextBoldCursorArr[0]);
        editTextBoldCursorArr[0].requestFocus();
    }

    public final void n(String str, String str2) {
        String str3;
        ?? tLMethod = new TLMethod();
        tLMethod.code = this.h;
        if (!TextUtils.isEmpty(str)) {
            ?? tLObject = new TLObject();
            tLMethod.new_settings = tLObject;
            tLObject.flags |= 1;
            if (str2 != null) {
                str3 = str2;
            } else {
                str3 = "";
            }
            tLObject.hint = str3;
            tLObject.new_algo = this.s.new_algo;
        }
        Utilities.e.b(new tb5((Object) this, str, (Serializable) str2, (Object) tLMethod, (byte) 16));
    }

    @Override
    public final void updateColors() {
        EditTextBoldCursor[] editTextBoldCursorArr;
        int i;
        this.c.setTextColor(ave.v0(null, ave.A6, false));
        this.d.setTextColor(ave.v0(null, ave.x6, false));
        for (EditTextBoldCursor editTextBoldCursor : this.b) {
            editTextBoldCursor.setTextColor(ave.v0(null, ave.A6, false));
            editTextBoldCursor.setCursorColor(ave.v0(null, ave.f6, false));
        }
        for (m08 m08Var : this.a) {
            m08Var.f();
        }
        this.e.setTextColor(ave.v0(null, ave.k6, false));
        ImageView imageView = this.f;
        if (imageView != null) {
            if (this.H) {
                i = ave.f6;
            } else {
                i = ave.B6;
            }
            int v0 = ave.v0(null, i, false);
            tl6.B1(imageView, v0, this.I, PorterDuff.Mode.SRC_ATOP);
            this.I = v0;
            int themedColor = this.K.getThemedColor(ave.c6);
            tl6.C1(imageView, themedColor, this.J);
            this.J = themedColor;
        }
    }
}
