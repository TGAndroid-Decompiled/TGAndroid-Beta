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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_auth_recoverPassword;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
public final class sm6 extends uya {
    public boolean E;
    public int F;
    public int G;
    public final cp6 H;
    public final n48[] a;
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

    public sm6(cp6 cp6Var, Context context, int i) {
        super(context);
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        this.H = cp6Var;
        this.y = i;
        setOrientation(1);
        if (i == 1) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        this.b = new EditTextBoldCursor[i2];
        this.a = new n48[i2];
        TextView textView = new TextView(context);
        this.c = textView;
        float f = 18.0f;
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(bm.o());
        float f2 = 2.0f;
        textView.setLineSpacing(bm.M(2.0f), 1.0f);
        textView.setGravity(49);
        textView.setText(wi6.M0(2131745106, null));
        if (bm.Q1()) {
            i3 = 16;
        } else {
            i3 = 72;
        }
        addView(textView, o6f.t(-2, -2, 1, 8, i3, 8, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity(1);
        textView2.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(textView2, o6f.t(-2, -2, 1, 8, 6, 8, 16));
        final int i6 = 0;
        while (i6 < this.b.length) {
            n48 n48Var = new n48(context, null);
            this.a[i6] = n48Var;
            if (i == 0) {
                if (i6 == 0) {
                    i4 = 2131746802;
                } else {
                    i4 = 2131746800;
                }
            } else {
                i4 = 2131747035;
            }
            n48Var.setText(wi6.M0(i4, null));
            this.b[i6] = new EditTextBoldCursor(context);
            this.b[i6].setCursorSize(bm.M(20.0f));
            this.b[i6].setCursorWidth(1.5f);
            this.b[i6].setImeOptions(268435461);
            this.b[i6].setTextSize(1, f);
            this.b[i6].setMaxLines(1);
            this.b[i6].setBackground(null);
            int M = bm.M(16.0f);
            this.b[i6].setPadding(M, M, M, M);
            if (i == 0) {
                this.b[i6].setInputType(129);
                this.b[i6].setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
            this.b[i6].setTypeface(Typeface.DEFAULT);
            EditTextBoldCursor editTextBoldCursor = this.b[i6];
            if (wi6.a0) {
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
            editTextBoldCursor2.addTextChangedListener(new wy1(this, z));
            float f3 = f2;
            this.b[i6].setOnFocusChangeListener(new yt0(n48Var, (byte) 7));
            if (z) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                linearLayout.setGravity(16);
                linearLayout.addView(this.b[i6], o6f.l(1.0f, 0, -2));
                ImageView imageView = new ImageView(context);
                this.f = imageView;
                imageView.setImageResource(2131232238);
                bm.X3(imageView, true, 0.1f, true, false);
                imageView.setOnClickListener(new View.OnClickListener(this) {
                    public final sm6 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        int i7;
                        int i8;
                        byte b = r2;
                        sm6 sm6Var = this.b;
                        switch (b) {
                            case 0:
                                ImageView imageView2 = sm6Var.f;
                                EditTextBoldCursor[] editTextBoldCursorArr = sm6Var.b;
                                sm6Var.E = !sm6Var.E;
                                for (int i9 = 0; i9 < editTextBoldCursorArr.length; i9++) {
                                    int selectionStart = editTextBoldCursorArr[i9].getSelectionStart();
                                    int selectionEnd = editTextBoldCursorArr[i9].getSelectionEnd();
                                    EditTextBoldCursor editTextBoldCursor3 = editTextBoldCursorArr[i9];
                                    if (sm6Var.E) {
                                        i8 = 144;
                                    } else {
                                        i8 = 128;
                                    }
                                    editTextBoldCursor3.setInputType(i8 | 1);
                                    editTextBoldCursorArr[i9].setSelection(selectionStart, selectionEnd);
                                }
                                imageView2.setTag(Boolean.valueOf(sm6Var.E));
                                if (sm6Var.E) {
                                    i7 = p0c.f6;
                                } else {
                                    i7 = p0c.B6;
                                }
                                r1c.s(imageView2, i7, null, PorterDuff.Mode.SRC_ATOP);
                                return;
                            default:
                                if (!sm6Var.y) {
                                    sm6Var.n(null, null);
                                    return;
                                } else {
                                    sm6Var.n(sm6Var.n, null);
                                    return;
                                }
                        }
                    }
                });
                linearLayout.addView(imageView, o6f.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
                n48Var.addView(linearLayout, o6f.c(-2.0f, -1));
            } else {
                n48Var.addView(this.b[i6], o6f.c(-2.0f, -1));
            }
            n48Var.e(this.b[i6]);
            addView(n48Var, o6f.t(-1, -2, 1, 16, 16, 16, 0));
            this.b[i6].setOnEditorActionListener(new TextView.OnEditorActionListener() {
                @Override
                public final boolean onEditorAction(TextView textView3, int i7, KeyEvent keyEvent) {
                    sm6 sm6Var = sm6.this;
                    if (i6 == 0) {
                        EditTextBoldCursor[] editTextBoldCursorArr = sm6Var.b;
                        if (editTextBoldCursorArr.length == 2) {
                            editTextBoldCursorArr[1].requestFocus();
                            return true;
                        }
                    }
                    if (i7 == 5) {
                        sm6Var.h(null);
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
            textView3.setText(wi6.M0(2131746801, "PleaseEnterNewFirstPasswordLogin"));
        } else {
            textView3.setText(wi6.M0(2131747033, "PasswordHintTextLogin"));
        }
        TextView textView4 = new TextView(context);
        this.e = textView4;
        textView4.setGravity(19);
        textView4.setTextSize(1, 15.0f);
        textView4.setLineSpacing(bm.M(f4), 1.0f);
        textView4.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        textView4.setText(wi6.M0(2131742191, null));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(textView4, o6f.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout, o6f.r(-1, -1, 80));
        on9.b(textView4);
        textView4.setOnClickListener(new View.OnClickListener(this) {
            public final sm6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                int i7;
                int i8;
                byte b = r2;
                sm6 sm6Var = this.b;
                switch (b) {
                    case 0:
                        ImageView imageView2 = sm6Var.f;
                        EditTextBoldCursor[] editTextBoldCursorArr = sm6Var.b;
                        sm6Var.E = !sm6Var.E;
                        for (int i9 = 0; i9 < editTextBoldCursorArr.length; i9++) {
                            int selectionStart = editTextBoldCursorArr[i9].getSelectionStart();
                            int selectionEnd = editTextBoldCursorArr[i9].getSelectionEnd();
                            EditTextBoldCursor editTextBoldCursor3 = editTextBoldCursorArr[i9];
                            if (sm6Var.E) {
                                i8 = 144;
                            } else {
                                i8 = 128;
                            }
                            editTextBoldCursor3.setInputType(i8 | 1);
                            editTextBoldCursorArr[i9].setSelection(selectionStart, selectionEnd);
                        }
                        imageView2.setTag(Boolean.valueOf(sm6Var.E));
                        if (sm6Var.E) {
                            i7 = p0c.f6;
                        } else {
                            i7 = p0c.B6;
                        }
                        r1c.s(imageView2, i7, null, PorterDuff.Mode.SRC_ATOP);
                        return;
                    default:
                        if (!sm6Var.y) {
                            sm6Var.n(null, null);
                            return;
                        } else {
                            sm6Var.n(sm6Var.n, null);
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
        this.H.H1(true, true);
        this.w = null;
        this.x = false;
        return true;
    }

    @Override
    public final void e() {
        this.x = false;
    }

    @Override
    public String getHeaderName() {
        return wi6.M0(2131747928, "NewPassword");
    }

    @Override
    public final void h(String str) {
        if (!this.x) {
            EditTextBoldCursor[] editTextBoldCursorArr = this.b;
            String obj = editTextBoldCursorArr[0].getText().toString();
            int length = obj.length();
            cp6 cp6Var = this.H;
            if (length == 0) {
                if (cp6Var.getParentActivity() != null) {
                    try {
                        editTextBoldCursorArr[0].performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    bm.D3(editTextBoldCursorArr[0]);
                }
            } else if (!this.y) {
                if (!obj.equals(editTextBoldCursorArr[1].getText().toString())) {
                    if (cp6Var.getParentActivity() == null) {
                        return;
                    }
                    try {
                        editTextBoldCursorArr[1].performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                    bm.D3(editTextBoldCursorArr[1]);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("emailCode", this.h);
                bundle.putString("new_password", obj);
                bundle.putString("password", this.r);
                cp6Var.T1(10, true, bundle, false);
            } else {
                this.x = true;
                cp6Var.K1(0, true);
                n(this.n, obj);
            }
        }
    }

    @Override
    public final void j() {
        bm.h3(new v86(this, (byte) 10), cp6.D0);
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
            TwoStepVerificationActivity.f0(TLdeserialize);
        }
        this.n = this.w.getString("new_password");
        this.H.W1(editTextBoldCursorArr[0]);
        editTextBoldCursorArr[0].requestFocus();
    }

    public final void n(String str, String str2) {
        String str3;
        TLMethod_auth_recoverPassword tLMethod_auth_recoverPassword = new TLMethod_auth_recoverPassword();
        tLMethod_auth_recoverPassword.code = this.h;
        if (!TextUtils.isEmpty(str)) {
            TL_account.passwordInputSettings passwordinputsettings = new TL_account.passwordInputSettings();
            tLMethod_auth_recoverPassword.new_settings = passwordinputsettings;
            passwordinputsettings.flags |= 1;
            if (str2 != null) {
                str3 = str2;
            } else {
                str3 = "";
            }
            passwordinputsettings.hint = str3;
            passwordinputsettings.new_algo = this.s.new_algo;
        }
        Utilities.e.b(new hd5((Object) this, str, (Serializable) str2, (Object) tLMethod_auth_recoverPassword, (byte) 15));
    }

    @Override
    public final void updateColors() {
        EditTextBoldCursor[] editTextBoldCursorArr;
        int i;
        this.c.setTextColor(p0c.v0(null, p0c.A6, false));
        this.d.setTextColor(p0c.v0(null, p0c.x6, false));
        for (EditTextBoldCursor editTextBoldCursor : this.b) {
            editTextBoldCursor.setTextColor(p0c.v0(null, p0c.A6, false));
            editTextBoldCursor.setCursorColor(p0c.v0(null, p0c.f6, false));
        }
        for (n48 n48Var : this.a) {
            n48Var.f();
        }
        this.e.setTextColor(p0c.v0(null, p0c.k6, false));
        ImageView imageView = this.f;
        if (imageView != null) {
            if (this.E) {
                i = p0c.f6;
            } else {
                i = p0c.B6;
            }
            int v0 = p0c.v0(null, i, false);
            cp6.u1(imageView, v0, this.F, PorterDuff.Mode.SRC_ATOP);
            this.F = v0;
            int themedColor = this.H.getThemedColor(p0c.c6);
            cp6.v1(imageView, themedColor, this.G);
            this.G = themedColor;
        }
    }
}
