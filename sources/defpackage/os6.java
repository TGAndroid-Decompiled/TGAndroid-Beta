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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
public final class os6 extends h6b {
    public boolean H;
    public int I;
    public int J;
    public final xu6 K;
    public final wa8[] a;
    public final EditTextBoldCursor[] b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final ImageView f;
    public String h;
    public String n;
    public String r;
    public TL_account.Password s;
    public Bundle w;
    public boolean x;
    public final boolean y;

    public os6(xu6 xu6Var, Context context, int i) {
        super(context);
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        this.K = xu6Var;
        this.y = i;
        setOrientation(1);
        if (i == 1) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        this.b = new EditTextBoldCursor[i2];
        this.a = new wa8[i2];
        TextView textView = new TextView(context);
        this.c = textView;
        float f = 18.0f;
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(an.o());
        float f2 = 2.0f;
        textView.setLineSpacing(an.M(2.0f), 1.0f);
        textView.setGravity(49);
        textView.setText(qo6.M0(2131745078, null));
        if (an.Q1()) {
            i3 = 16;
        } else {
            i3 = 72;
        }
        addView(textView, tzg.t(-2, -2, 1, 8, i3, 8, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity(1);
        textView2.setLineSpacing(an.M(2.0f), 1.0f);
        addView(textView2, tzg.t(-2, -2, 1, 8, 6, 8, 16));
        final int i6 = 0;
        while (i6 < this.b.length) {
            wa8 wa8Var = new wa8(context, null);
            this.a[i6] = wa8Var;
            if (i == 0) {
                if (i6 == 0) {
                    i4 = 2131746774;
                } else {
                    i4 = 2131746772;
                }
            } else {
                i4 = 2131747007;
            }
            wa8Var.setText(qo6.M0(i4, null));
            this.b[i6] = new EditTextBoldCursor(context);
            this.b[i6].setCursorSize(an.M(20.0f));
            this.b[i6].setCursorWidth(1.5f);
            this.b[i6].setImeOptions(268435461);
            this.b[i6].setTextSize(1, f);
            this.b[i6].setMaxLines(1);
            this.b[i6].setBackground(null);
            int M = an.M(16.0f);
            this.b[i6].setPadding(M, M, M, M);
            if (i == 0) {
                this.b[i6].setInputType(129);
                this.b[i6].setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
            this.b[i6].setTypeface(Typeface.DEFAULT);
            EditTextBoldCursor editTextBoldCursor = this.b[i6];
            if (qo6.a0) {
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
            editTextBoldCursor2.addTextChangedListener(new s02(this, z));
            float f3 = f2;
            this.b[i6].setOnFocusChangeListener(new lv0(wa8Var, (byte) 7));
            if (z) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                linearLayout.setGravity(16);
                linearLayout.addView(this.b[i6], tzg.l(1.0f, 0, -2));
                ImageView imageView = new ImageView(context);
                this.f = imageView;
                imageView.setImageResource(2131232239);
                an.Y3(imageView, true, 0.1f, true, false);
                imageView.setOnClickListener(new View.OnClickListener(this) {
                    public final os6 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        int i7;
                        int i8;
                        byte b = r2;
                        os6 os6Var = this.b;
                        switch (b) {
                            case 0:
                                ImageView imageView2 = os6Var.f;
                                EditTextBoldCursor[] editTextBoldCursorArr = os6Var.b;
                                os6Var.H = !os6Var.H;
                                for (int i9 = 0; i9 < editTextBoldCursorArr.length; i9++) {
                                    int selectionStart = editTextBoldCursorArr[i9].getSelectionStart();
                                    int selectionEnd = editTextBoldCursorArr[i9].getSelectionEnd();
                                    EditTextBoldCursor editTextBoldCursor3 = editTextBoldCursorArr[i9];
                                    if (os6Var.H) {
                                        i8 = 144;
                                    } else {
                                        i8 = 128;
                                    }
                                    editTextBoldCursor3.setInputType(i8 | 1);
                                    editTextBoldCursorArr[i9].setSelection(selectionStart, selectionEnd);
                                }
                                imageView2.setTag(Boolean.valueOf(os6Var.H));
                                if (os6Var.H) {
                                    i7 = ord.f6;
                                } else {
                                    i7 = ord.B6;
                                }
                                qsd.s(imageView2, i7, null, PorterDuff.Mode.SRC_ATOP);
                                return;
                            default:
                                if (!os6Var.y) {
                                    os6Var.n(null, null);
                                    return;
                                } else {
                                    os6Var.n(os6Var.n, null);
                                    return;
                                }
                        }
                    }
                });
                linearLayout.addView(imageView, tzg.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
                wa8Var.addView(linearLayout, tzg.c(-2.0f, -1));
            } else {
                wa8Var.addView(this.b[i6], tzg.c(-2.0f, -1));
            }
            wa8Var.e(this.b[i6]);
            addView(wa8Var, tzg.t(-1, -2, 1, 16, 16, 16, 0));
            this.b[i6].setOnEditorActionListener(new TextView.OnEditorActionListener() {
                @Override
                public final boolean onEditorAction(TextView textView3, int i7, KeyEvent keyEvent) {
                    os6 os6Var = os6.this;
                    if (i6 == 0) {
                        EditTextBoldCursor[] editTextBoldCursorArr = os6Var.b;
                        if (editTextBoldCursorArr.length == 2) {
                            editTextBoldCursorArr[1].requestFocus();
                            return true;
                        }
                    }
                    if (i7 == 5) {
                        os6Var.h(null);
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
            textView3.setText(qo6.M0(2131746773, "PleaseEnterNewFirstPasswordLogin"));
        } else {
            textView3.setText(qo6.M0(2131747005, "PasswordHintTextLogin"));
        }
        TextView textView4 = new TextView(context);
        this.e = textView4;
        textView4.setGravity(19);
        textView4.setTextSize(1, 15.0f);
        textView4.setLineSpacing(an.M(f4), 1.0f);
        textView4.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        textView4.setText(qo6.M0(2131742163, null));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(textView4, tzg.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout, tzg.r(-1, -1, 80));
        sh8.o(textView4);
        textView4.setOnClickListener(new View.OnClickListener(this) {
            public final os6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                int i7;
                int i8;
                byte b = r2;
                os6 os6Var = this.b;
                switch (b) {
                    case 0:
                        ImageView imageView2 = os6Var.f;
                        EditTextBoldCursor[] editTextBoldCursorArr = os6Var.b;
                        os6Var.H = !os6Var.H;
                        for (int i9 = 0; i9 < editTextBoldCursorArr.length; i9++) {
                            int selectionStart = editTextBoldCursorArr[i9].getSelectionStart();
                            int selectionEnd = editTextBoldCursorArr[i9].getSelectionEnd();
                            EditTextBoldCursor editTextBoldCursor3 = editTextBoldCursorArr[i9];
                            if (os6Var.H) {
                                i8 = 144;
                            } else {
                                i8 = 128;
                            }
                            editTextBoldCursor3.setInputType(i8 | 1);
                            editTextBoldCursorArr[i9].setSelection(selectionStart, selectionEnd);
                        }
                        imageView2.setTag(Boolean.valueOf(os6Var.H));
                        if (os6Var.H) {
                            i7 = ord.f6;
                        } else {
                            i7 = ord.B6;
                        }
                        qsd.s(imageView2, i7, null, PorterDuff.Mode.SRC_ATOP);
                        return;
                    default:
                        if (!os6Var.y) {
                            os6Var.n(null, null);
                            return;
                        } else {
                            os6Var.n(os6Var.n, null);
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
        return qo6.M0(2131747900, "NewPassword");
    }

    @Override
    public final void h(String str) {
        if (!this.x) {
            EditTextBoldCursor[] editTextBoldCursorArr = this.b;
            String obj = editTextBoldCursorArr[0].getText().toString();
            int length = obj.length();
            xu6 xu6Var = this.K;
            if (length == 0) {
                if (xu6Var.getParentActivity() != null) {
                    try {
                        editTextBoldCursorArr[0].performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    an.E3(editTextBoldCursorArr[0]);
                }
            } else if (!this.y) {
                if (!obj.equals(editTextBoldCursorArr[1].getText().toString())) {
                    if (xu6Var.getParentActivity() == null) {
                        return;
                    }
                    try {
                        editTextBoldCursorArr[1].performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                    an.E3(editTextBoldCursorArr[1]);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("emailCode", this.h);
                bundle.putString("new_password", obj);
                bundle.putString("password", this.r);
                xu6Var.a2(10, true, bundle, false);
            } else {
                this.x = true;
                xu6Var.R1(0, true);
                n(this.n, obj);
            }
        }
    }

    @Override
    public final void j() {
        an.i3(new m46(this, (byte) 16), xu6.G0);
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
            SerializedData serializedData = new SerializedData(Utilities.v(string));
            TL_account.Password TLdeserialize = TL_account.Password.TLdeserialize(serializedData, serializedData.readInt32(false), false);
            this.s = TLdeserialize;
            TwoStepVerificationActivity.n0(TLdeserialize);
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
            TL_account.passwordInputSettings passwordinputsettings = new TL_account.passwordInputSettings();
            tLMethod.new_settings = passwordinputsettings;
            passwordinputsettings.flags |= 1;
            if (str2 != null) {
                str3 = str2;
            } else {
                str3 = "";
            }
            passwordinputsettings.hint = str3;
            passwordinputsettings.new_algo = this.s.new_algo;
        }
        Utilities.e.b(new oi5((Object) this, str, (Serializable) str2, (Object) tLMethod, (byte) 15));
    }

    @Override
    public final void updateColors() {
        EditTextBoldCursor[] editTextBoldCursorArr;
        int i;
        this.c.setTextColor(ord.v0(null, ord.A6, false));
        this.d.setTextColor(ord.v0(null, ord.x6, false));
        for (EditTextBoldCursor editTextBoldCursor : this.b) {
            editTextBoldCursor.setTextColor(ord.v0(null, ord.A6, false));
            editTextBoldCursor.setCursorColor(ord.v0(null, ord.f6, false));
        }
        for (wa8 wa8Var : this.a) {
            wa8Var.f();
        }
        this.e.setTextColor(ord.v0(null, ord.k6, false));
        ImageView imageView = this.f;
        if (imageView != null) {
            if (this.H) {
                i = ord.f6;
            } else {
                i = ord.B6;
            }
            int v0 = ord.v0(null, i, false);
            xu6.B1(imageView, v0, this.I, PorterDuff.Mode.SRC_ATOP);
            this.I = v0;
            int themedColor = this.K.getThemedColor(ord.c6);
            xu6.C1(imageView, themedColor, this.J);
            this.J = themedColor;
        }
    }
}
