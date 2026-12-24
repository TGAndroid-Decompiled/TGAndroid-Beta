package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Bundle;
import android.telephony.PhoneNumberUtils;
import android.telephony.TelephonyManager;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Log;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ViewSwitcher;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import j$.util.Collection;
import j$.util.Comparator$CC;
import j$.util.Objects;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.b;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_sendChangePhoneCode;
import org.telegram.tlgen.TLMethod_auth_initPasskeyLogin;
import org.telegram.tlgen.TLMethod_auth_sendCode;
import org.telegram.tlgen.TLMethod_help_getAppConfig;
import org.telegram.tlgen.TLMethod_help_getCountriesList;
import org.telegram.tlgen.TLMethod_help_getNearestDc;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxSquare;
import org.telegram.ui.LaunchActivity;
public final class bp6 extends uya implements AdapterView.OnItemSelectedListener, tw7 {
    public static final int k0 = 0;
    public final dj2 E;
    public byte F;
    public u03 G;
    public final ArrayList H;
    public final HashMap I;
    public final HashMap J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public int P;
    public long Q;
    public Toast R;
    public String S;
    public int T;
    public String U;
    public boolean V;
    public boolean W;
    public final zo6 a;
    public boolean a0;
    public final zo6 b;
    public boolean b0;
    public final TextView c;
    public boolean c0;
    public final lzb d;
    public CancellationTokenSource d0;
    public final n48 e;
    public de e0;
    public final n48 f;
    public de f0;
    public boolean g0;
    public final TextView h;
    public boolean h0;
    public qf7 i0;
    public final cp6 j0;
    public final ud6 n;
    public final View r;
    public final ImageView s;
    public int w;
    public int x;
    public final dj2 y;

    public bp6(cp6 cp6Var, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        this.j0 = cp6Var;
        this.F = (byte) 0;
        this.H = new ArrayList();
        this.I = new HashMap();
        this.J = new HashMap();
        this.K = false;
        this.L = false;
        this.M = false;
        this.N = false;
        this.O = false;
        this.P = 0;
        this.Q = 0L;
        this.T = -1;
        this.g0 = false;
        this.h0 = false;
        setOrientation(1);
        setGravity(17);
        TextView textView = new TextView(context);
        this.c = textView;
        xu2.r(textView, 1, 18.0f);
        if (cp6Var.G == 2) {
            i = 2131752513;
        } else {
            i = 2131742180;
        }
        textView.setText(wi6.M0(i, null));
        textView.setGravity(17);
        textView.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(textView, o6f.d(-1, -2.0f, 1, 32.0f, 0.0f, 32.0f, 0.0f));
        textView.setOnClickListener(new sy5(this, context, (byte) 13));
        ud6 ud6Var = new ud6(context, null);
        this.n = ud6Var;
        if (cp6Var.G == 2) {
            i2 = 2131752514;
        } else {
            i2 = 2131744388;
        }
        ud6Var.setText(wi6.M0(i2, null));
        ud6Var.setTextSize(1, 14.0f);
        ud6Var.setGravity(17);
        ud6Var.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(ud6Var, o6f.t(-1, -2, 1, 32, 8, 32, 0));
        ?? viewSwitcher = new ViewSwitcher(context);
        this.d = viewSwitcher;
        viewSwitcher.setFactory(new in3(context, (byte) 1));
        Animation loadAnimation = AnimationUtils.loadAnimation(context, 2130772019);
        loadAnimation.setInterpolator(fw3.e);
        viewSwitcher.setInAnimation(loadAnimation);
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setImageResource(2131232203);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.addView((View) viewSwitcher, o6f.m(1.0f, 0, -2, 0, 0, 0));
        linearLayout.addView(imageView, o6f.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
        n48 n48Var = new n48(context, null);
        this.e = n48Var;
        n48Var.setText(wi6.M0(2131751710, null));
        n48Var.addView(linearLayout, o6f.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        n48Var.setForceUseCenter(true);
        n48Var.setFocusable(true);
        n48Var.setContentDescription(wi6.M0(2131751710, null));
        n48Var.setOnFocusChangeListener(new yt0(this, (byte) 13));
        addView(n48Var, o6f.k(16.0f, 24.0f, 16.0f, 14.0f, -1, 58));
        n48Var.setOnClickListener(new View.OnClickListener(this) {
            public final bp6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                j41 j41Var;
                String str;
                int i5;
                int i6;
                byte b = r2;
                bp6 bp6Var = this.b;
                switch (b) {
                    case 0:
                        cp6 cp6Var2 = bp6Var.j0;
                        if (cp6Var2.getParentActivity() != null) {
                            boolean z = !cp6Var2.E;
                            cp6Var2.E = z;
                            ((dj2) view).c(z, true);
                            boolean z2 = cp6Var2.E;
                            bm6 bm6Var = cp6Var2.a0;
                            if (z2) {
                                j41Var = new j41(bm6Var, null);
                                str = "SyncContactsOn";
                                i5 = 2131743767;
                                i6 = 2131623992;
                            } else {
                                j41Var = new j41(bm6Var, null);
                                str = "SyncContactsOff";
                                i5 = 2131743768;
                                i6 = 2131623991;
                            }
                            xu2.u(str, i5, j41Var, i6, 36);
                            return;
                        }
                        return;
                    case 1:
                        cp6 cp6Var3 = bp6Var.j0;
                        if (cp6Var3.getParentActivity() != null) {
                            boolean z3 = !cp6Var3.F;
                            cp6Var3.F = z3;
                            ((dj2) view).c(z3, true);
                            if (cp6Var3.getConnectionsManager().isTestBackend() != cp6Var3.F) {
                                cp6Var3.getConnectionsManager().switchBackend(false);
                                pk7 messagesController = cp6Var3.getMessagesController();
                                messagesController.getConnectionsManager().sendRequest(new TLMethod_help_getAppConfig(), new ye7(messagesController, (byte) 24), 10);
                            }
                            bp6Var.r();
                            return;
                        }
                        return;
                    default:
                        y03 y03Var = new y03(bp6Var.H, true);
                        y03Var.r = new vo6(bp6Var);
                        bp6Var.j0.presentFragment(y03Var);
                        return;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        n48 n48Var2 = new n48(context, null);
        this.f = n48Var2;
        n48Var2.addView(linearLayout2, o6f.d(-1, -2.0f, 16, 16.0f, 8.0f, 16.0f, 8.0f));
        n48Var2.setText(wi6.M0(2131746883, null));
        addView(n48Var2, o6f.k(16.0f, 8.0f, 16.0f, 8.0f, -1, 58));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setText("+");
        textView2.setTextSize(1, 16.0f);
        textView2.setFocusable(false);
        linearLayout2.addView(textView2, o6f.o(-2, -2));
        zo6 zo6Var = new zo6(this, context, (byte) 0);
        this.a = zo6Var;
        zo6Var.setInputType(3);
        zo6Var.setCursorSize(bm.M(20.0f));
        zo6Var.setCursorWidth(1.5f);
        zo6Var.setPadding(bm.M(10.0f), 0, 0, 0);
        zo6Var.setTextSize(1, 16.0f);
        zo6Var.setMaxLines(1);
        zo6Var.setGravity(19);
        zo6Var.setImeOptions(268435461);
        zo6Var.setBackground(null);
        zo6Var.setShowSoftInputOnFocus(bm.E1());
        zo6Var.setContentDescription(wi6.M0(2131748409, null));
        linearLayout2.addView(zo6Var, o6f.k(-9.0f, 0.0f, 0.0f, 0.0f, 55, 36));
        zo6Var.addTextChangedListener(new fn6(this, (byte) 2));
        zo6Var.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final bp6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i5, KeyEvent keyEvent) {
                byte b = r2;
                bp6 bp6Var = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 5) {
                            return false;
                        }
                        po6 po6Var = bp6Var.j0.c0;
                        if (po6Var != null) {
                            po6Var.h.callOnClick();
                        } else {
                            bp6Var.h(null);
                        }
                        return true;
                    default:
                        zo6 zo6Var2 = bp6Var.b;
                        if (i5 != 5) {
                            return false;
                        }
                        zo6Var2.requestFocus();
                        zo6Var2.setSelection(zo6Var2.length());
                        return true;
                }
            }
        });
        View view = new View(context);
        this.r = view;
        LinearLayout.LayoutParams k = o6f.k(4.0f, 8.0f, 12.0f, 8.0f, 0, -1);
        k.width = Math.max(2, bm.M(0.5f));
        linearLayout2.addView(view, k);
        zo6 zo6Var2 = new zo6(this, context, (byte) 1);
        this.b = zo6Var2;
        zo6Var2.setInputType(3);
        zo6Var2.setPadding(0, 0, 0, 0);
        zo6Var2.setCursorSize(bm.M(20.0f));
        zo6Var2.setCursorWidth(1.5f);
        zo6Var2.setTextSize(1, 16.0f);
        zo6Var2.setMaxLines(1);
        zo6Var2.setGravity(19);
        zo6Var2.setImeOptions(268435461);
        zo6Var2.setBackground(null);
        zo6Var2.setShowSoftInputOnFocus(bm.E1());
        zo6Var2.setContentDescription(wi6.M0(2131746883, null));
        linearLayout2.addView(zo6Var2, o6f.c(36.0f, -1));
        zo6Var2.addTextChangedListener(new km2(this, (byte) 1));
        zo6Var2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final bp6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i5, KeyEvent keyEvent) {
                byte b = r2;
                bp6 bp6Var = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 5) {
                            return false;
                        }
                        po6 po6Var = bp6Var.j0.c0;
                        if (po6Var != null) {
                            po6Var.h.callOnClick();
                        } else {
                            bp6Var.h(null);
                        }
                        return true;
                    default:
                        zo6 zo6Var22 = bp6Var.b;
                        if (i5 != 5) {
                            return false;
                        }
                        zo6Var22.requestFocus();
                        zo6Var22.setSelection(zo6Var22.length());
                        return true;
                }
            }
        });
        int i5 = 56;
        if (cp6Var.y && cp6Var.G == 0) {
            dj2 dj2Var = new dj2(context, 2);
            this.y = dj2Var;
            dj2Var.e(wi6.M0(2131743775, "SyncContacts"), "", cp6Var.E, false, false);
            if (wi6.a0 && bm.Q1()) {
                i4 = 56;
            } else {
                i4 = 0;
            }
            addView(dj2Var, o6f.t(-2, -1, 51, 16, 0, 16 + i4, 0));
            dj2Var.setOnClickListener(new View.OnClickListener(this) {
                public final bp6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    j41 j41Var;
                    String str;
                    int i52;
                    int i6;
                    byte b = r2;
                    bp6 bp6Var = this.b;
                    switch (b) {
                        case 0:
                            cp6 cp6Var2 = bp6Var.j0;
                            if (cp6Var2.getParentActivity() != null) {
                                boolean z = !cp6Var2.E;
                                cp6Var2.E = z;
                                ((dj2) view2).c(z, true);
                                boolean z2 = cp6Var2.E;
                                bm6 bm6Var = cp6Var2.a0;
                                if (z2) {
                                    j41Var = new j41(bm6Var, null);
                                    str = "SyncContactsOn";
                                    i52 = 2131743767;
                                    i6 = 2131623992;
                                } else {
                                    j41Var = new j41(bm6Var, null);
                                    str = "SyncContactsOff";
                                    i52 = 2131743768;
                                    i6 = 2131623991;
                                }
                                xu2.u(str, i52, j41Var, i6, 36);
                                return;
                            }
                            return;
                        case 1:
                            cp6 cp6Var3 = bp6Var.j0;
                            if (cp6Var3.getParentActivity() != null) {
                                boolean z3 = !cp6Var3.F;
                                cp6Var3.F = z3;
                                ((dj2) view2).c(z3, true);
                                if (cp6Var3.getConnectionsManager().isTestBackend() != cp6Var3.F) {
                                    cp6Var3.getConnectionsManager().switchBackend(false);
                                    pk7 messagesController = cp6Var3.getMessagesController();
                                    messagesController.getConnectionsManager().sendRequest(new TLMethod_help_getAppConfig(), new ye7(messagesController, (byte) 24), 10);
                                }
                                bp6Var.r();
                                return;
                            }
                            return;
                        default:
                            y03 y03Var = new y03(bp6Var.H, true);
                            y03Var.r = new vo6(bp6Var);
                            bp6Var.j0.presentFragment(y03Var);
                            return;
                    }
                }
            });
            i3 = 48;
        } else {
            i3 = 72;
        }
        boolean z = l21.a;
        if (cp6Var.G == 0) {
            dj2 dj2Var2 = new dj2(context, 2);
            this.E = dj2Var2;
            String M0 = wi6.M0(2131751562, null);
            boolean isTestBackend = cp6Var.getConnectionsManager().isTestBackend();
            cp6Var.F = isTestBackend;
            dj2Var2.e(M0, "", isTestBackend, false, false);
            addView(dj2Var2, o6f.t(-2, -1, 51, 16, 0, 16 + ((wi6.a0 && bm.Q1()) ? i5 : 0), 0));
            i3 -= 24;
            dj2Var2.setOnClickListener(new View.OnClickListener(this) {
                public final bp6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    j41 j41Var;
                    String str;
                    int i52;
                    int i6;
                    byte b = r2;
                    bp6 bp6Var = this.b;
                    switch (b) {
                        case 0:
                            cp6 cp6Var2 = bp6Var.j0;
                            if (cp6Var2.getParentActivity() != null) {
                                boolean z2 = !cp6Var2.E;
                                cp6Var2.E = z2;
                                ((dj2) view2).c(z2, true);
                                boolean z22 = cp6Var2.E;
                                bm6 bm6Var = cp6Var2.a0;
                                if (z22) {
                                    j41Var = new j41(bm6Var, null);
                                    str = "SyncContactsOn";
                                    i52 = 2131743767;
                                    i6 = 2131623992;
                                } else {
                                    j41Var = new j41(bm6Var, null);
                                    str = "SyncContactsOff";
                                    i52 = 2131743768;
                                    i6 = 2131623991;
                                }
                                xu2.u(str, i52, j41Var, i6, 36);
                                return;
                            }
                            return;
                        case 1:
                            cp6 cp6Var3 = bp6Var.j0;
                            if (cp6Var3.getParentActivity() != null) {
                                boolean z3 = !cp6Var3.F;
                                cp6Var3.F = z3;
                                ((dj2) view2).c(z3, true);
                                if (cp6Var3.getConnectionsManager().isTestBackend() != cp6Var3.F) {
                                    cp6Var3.getConnectionsManager().switchBackend(false);
                                    pk7 messagesController = cp6Var3.getMessagesController();
                                    messagesController.getConnectionsManager().sendRequest(new TLMethod_help_getAppConfig(), new ye7(messagesController, (byte) 24), 10);
                                }
                                bp6Var.r();
                                return;
                            }
                            return;
                        default:
                            y03 y03Var = new y03(bp6Var.H, true);
                            y03Var.r = new vo6(bp6Var);
                            bp6Var.j0.presentFragment(y03Var);
                            return;
                    }
                }
            });
        }
        if (i3 > 0 && !bm.Q1()) {
            View space = new Space(context);
            space.setMinimumHeight(bm.M(i3));
            addView(space, o6f.o(-2, -2));
        }
        HashMap hashMap = new HashMap();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(getResources().getAssets().open("countries.txt")));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                String[] split = readLine.split(";");
                ?? obj = new Object();
                obj.a = split[2];
                String str = split[0];
                obj.c = str;
                obj.d = split[1];
                if (!TextUtils.equals(str, "FT")) {
                    String i0 = wi6.i0(2131750472, obj.d);
                    if (!TextUtils.isEmpty(i0) && !TextUtils.equals(obj.d, i0)) {
                        obj.b = obj.a;
                        obj.a = i0;
                    }
                }
                this.H.add(0, obj);
                List list = (List) this.I.get(split[0]);
                if (list == null) {
                    HashMap hashMap2 = this.I;
                    String str2 = split[0];
                    ArrayList arrayList = new ArrayList();
                    hashMap2.put(str2, arrayList);
                    list = arrayList;
                }
                list.add(obj);
                if (split.length > 3) {
                    this.J.put(split[0], Collections.singletonList(split[3]));
                }
                hashMap.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            zf4.g(e, true);
        }
        Collections.sort(this.H, Comparator$CC.comparing(new h10((byte) 10)));
        try {
            TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
        ConnectionsManager.getInstance(cp6Var.getAccountInstance().a).sendRequest(new TLMethod_help_getNearestDc(), new oz3(this, hashMap, (byte) 23), 10);
        if (this.a.length() == 0) {
            setCountryButtonText(null);
            this.b.setHintText((String) null);
            this.F = (byte) 1;
        }
        if (this.a.length() != 0) {
            this.b.requestFocus();
            zo6 zo6Var3 = this.b;
            zo6Var3.setSelection(zo6Var3.length());
        } else {
            this.a.requestFocus();
        }
        r();
    }

    public void setCountryButtonText(CharSequence charSequence) {
        int i;
        boolean z;
        float f;
        Context context = a.b;
        if (this.d.getCurrentView().getText() != null && charSequence == null) {
            i = 2130772021;
        } else {
            i = 2130772020;
        }
        Animation loadAnimation = AnimationUtils.loadAnimation(context, i);
        loadAnimation.setInterpolator(fw3.e);
        this.d.setOutAnimation(loadAnimation);
        CharSequence text = this.d.getCurrentView().getText();
        lzb lzbVar = this.d;
        if ((!TextUtils.isEmpty(charSequence) || !TextUtils.isEmpty(text)) && !Objects.equals(text, charSequence)) {
            z = true;
        } else {
            z = false;
        }
        lzbVar.a(charSequence, z, false);
        n48 n48Var = this.e;
        if (charSequence != null) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        n48Var.b(f, f, true);
    }

    @Override
    public final boolean a() {
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        if (i == xw7.q4) {
            this.d.getCurrentView().invalidate();
            return;
        }
        int i5 = xw7.K2;
        if (i == i5) {
            cp6 cp6Var = this.j0;
            i3 = ((e) cp6Var).currentAccount;
            if (i2 == i3 && this.b0) {
                this.b0 = false;
                i4 = ((e) cp6Var).currentAccount;
                xw7.f(i4).n(this, i5);
                if (o()) {
                    s();
                }
            }
        }
    }

    @Override
    public final void e() {
        this.N = false;
    }

    @Override
    public final void f() {
        int i;
        qf7 qf7Var = this.i0;
        if (qf7Var != null) {
            qf7Var.run();
            this.i0 = null;
        }
        this.c0 = true;
        if (this.b0) {
            this.b0 = false;
            i = ((e) this.j0).currentAccount;
            xw7.f(i).n(this, xw7.K2);
        }
        CancellationTokenSource cancellationTokenSource = this.d0;
        if (cancellationTokenSource != null) {
            cancellationTokenSource.cancel();
            this.d0 = null;
        }
        de deVar = this.e0;
        if (deVar != null) {
            deVar.dismiss();
            this.e0 = null;
        }
        de deVar2 = this.f0;
        if (deVar2 != null) {
            deVar2.dismiss();
            this.f0 = null;
        }
    }

    @Override
    public String getHeaderName() {
        return wi6.M0(2131742170, "YourPhone");
    }

    @Override
    public final void h(String str) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        int i;
        int i2;
        TL_account.inputSimStatus inputsimstatus;
        TLMethod_auth_sendCode tLMethod_auth_sendCode;
        int i3;
        boolean z8;
        if (this.j0.getParentActivity() != null && !this.N && !this.j0.u0) {
            boolean z9 = l21.a;
            zf4.b("sim status = " + ((TelephonyManager) a.b.getSystemService("phone")).getSimState());
            if (this.a.length() != 0 && this.b.length() != 0) {
                String str2 = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
                if (!this.O) {
                    Point point = bm.q;
                    if (point.x > point.y && !this.j0.A1() && this.j0.T.J() > bm.M(20.0f)) {
                        cp6 cp6Var = this.j0;
                        cp6Var.U = new qo6(this, (byte) 1);
                        bm.x1(cp6Var.fragmentView);
                        return;
                    }
                    cp6 cp6Var2 = this.j0;
                    Context context = this.j0.fragmentView.getContext();
                    cp6 cp6Var3 = this.j0;
                    cp6Var2.c0 = new po6(context, (ViewGroup) cp6Var3.fragmentView, cp6Var3.O, str2, new en4(this, (byte) 11));
                    po6 po6Var = this.j0.c0;
                    po6Var.getClass();
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
                    duration.addListener(new oo6(po6Var, (byte) 0));
                    duration.addUpdateListener(new lo6(po6Var, (byte) 1));
                    duration.setInterpolator(a73.f);
                    duration.start();
                    return;
                }
                this.O = false;
                po6 po6Var2 = this.j0.c0;
                if (po6Var2 != null) {
                    int i4 = po6.G;
                    po6Var2.a();
                }
                boolean P1 = bm.P1();
                if (P1) {
                    if (this.j0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (this.j0.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    int i5 = Build.VERSION.SDK_INT;
                    if (i5 >= 28 && this.j0.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") != 0) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    if (i5 >= 26 && this.j0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") != 0) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    cp6 cp6Var4 = this.j0;
                    z = P1;
                    if (cp6Var4.w) {
                        cp6Var4.r.clear();
                        if (!z3) {
                            this.j0.r.add("android.permission.READ_PHONE_STATE");
                        }
                        if (!z4) {
                            this.j0.r.add("android.permission.CALL_PHONE");
                        }
                        if (!z5) {
                            this.j0.r.add("android.permission.READ_CALL_LOG");
                        }
                        if (!z8 && i5 >= 26) {
                            this.j0.r.add("android.permission.READ_PHONE_NUMBERS");
                        }
                        if (!this.j0.r.isEmpty()) {
                            SharedPreferences e1 = pk7.e1();
                            if (!e1.getBoolean("firstlogin", true) && !this.j0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !this.j0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                                try {
                                    this.j0.getParentActivity().requestPermissions((String[]) this.j0.r.toArray(new String[0]), 6);
                                    return;
                                } catch (Exception e) {
                                    zf4.g(e, true);
                                    return;
                                }
                            }
                            e1.edit().putBoolean("firstlogin", false).commit();
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.j0.getParentActivity());
                            alertDialog$Builder.j(wi6.M0(2131751727, "Continue"), null);
                            int i6 = 2131623958;
                            if (!z3 && (!z4 || !z5)) {
                                alertDialog$Builder.a.U = wi6.M0(2131754259, "AllowReadCallAndLog");
                            } else if (z4 && z5) {
                                alertDialog$Builder.a.U = wi6.M0(2131754260, "AllowReadCall");
                                i6 = 2131624069;
                            } else {
                                alertDialog$Builder.a.U = wi6.M0(2131754258, "AllowReadCallLog");
                            }
                            int i7 = p0c.F5;
                            alertDialog$Builder.l(i6, 46, p0c.v0(null, i7, false), null);
                            alertDialog$Builder.m(i7, null);
                            cp6 cp6Var5 = this.j0;
                            cp6Var5.h = cp6Var5.showDialog(alertDialog$Builder.a);
                            this.O = true;
                            return;
                        }
                    }
                    z2 = true;
                } else {
                    z = P1;
                    z2 = true;
                    z3 = true;
                    z4 = true;
                    z5 = true;
                }
                if (this.F == z2) {
                    this.j0.I1(wi6.M0(2131745660, null), wi6.M0(2131752090, "ChooseCountry"));
                    this.j0.H1(false, z2);
                    return;
                }
                String str3 = "";
                String i8 = mh8.i("" + ((Object) this.a.getText()) + ((Object) this.b.getText()), false);
                cp6 cp6Var6 = this.j0;
                if (cp6Var6.G == 0 && (cp6Var6.getParentActivity() instanceof LaunchActivity)) {
                    for (int i9 = 0; i9 < 4; i9++) {
                        znc h = znc.h(i9);
                        if (h.o() && PhoneNumberUtils.compare(i8, h.f().phone)) {
                            boolean isTestBackend = ConnectionsManager.getInstance(i9).isTestBackend();
                            cp6 cp6Var7 = this.j0;
                            if (isTestBackend == cp6Var7.F) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(cp6Var7.getParentActivity());
                                alertDialog$Builder2.a.S = wi6.M0(2131689472, null);
                                alertDialog$Builder2.a.U = wi6.M0(2131754704, "AccountAlreadyLoggedIn");
                                alertDialog$Builder2.j(wi6.M0(2131754689, "AccountSwitch"), new qh(this, i9, (byte) 11));
                                alertDialog$Builder2.g(wi6.M0(2131747424, "OK"), null);
                                this.j0.showDialog(alertDialog$Builder2.a);
                                this.j0.H1(false, true);
                                return;
                            }
                        }
                    }
                }
                ArrayList arrayList = null;
                TLRPC.TL_codeSettings tL_codeSettings = new TLRPC.TL_codeSettings();
                if (z && z3 && z4 && z5) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                tL_codeSettings.allow_flashcall = z6;
                if (z && z3) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                tL_codeSettings.allow_missed_call = z7;
                boolean hasServices = b.b.hasServices();
                tL_codeSettings.allow_firebase = hasServices;
                tL_codeSettings.allow_app_hash = hasServices;
                if (this.j0.o0 || TextUtils.isEmpty(l21.f)) {
                    tL_codeSettings.allow_firebase = false;
                }
                ArrayList b = z50.b();
                if (b != null) {
                    for (int i10 = 0; i10 < b.size(); i10++) {
                        if (((TLRPC.TL_auth_authorization) b.get(i10)).future_auth_token != null) {
                            if (tL_codeSettings.logout_tokens == null) {
                                tL_codeSettings.logout_tokens = new ArrayList<>();
                            }
                            boolean z10 = l21.a;
                            zf4.b("login token to check ".concat(new String(((TLRPC.TL_auth_authorization) b.get(i10)).future_auth_token, StandardCharsets.UTF_8)));
                            tL_codeSettings.logout_tokens.add(((TLRPC.TL_auth_authorization) b.get(i10)).future_auth_token);
                            if (tL_codeSettings.logout_tokens.size() >= 20) {
                                break;
                            }
                        }
                    }
                }
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("saved_tokens", 0);
                int i11 = sharedPreferences.getInt("count", 0);
                if (i11 != 0) {
                    arrayList = new ArrayList();
                    int i12 = 0;
                    while (i12 < i11) {
                        SharedPreferences sharedPreferences2 = sharedPreferences;
                        SerializedData serializedData = new SerializedData(Utilities.v(sharedPreferences.getString("log_out_token_" + i12, str3)));
                        String str4 = str3;
                        TLRPC.TL_auth_loggedOut TLdeserialize = TLRPC.TL_auth_loggedOut.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                        if (TLdeserialize != null) {
                            arrayList.add(TLdeserialize);
                        }
                        i12++;
                        sharedPreferences = sharedPreferences2;
                        str3 = str4;
                    }
                }
                if (arrayList != null) {
                    for (int i13 = 0; i13 < arrayList.size(); i13++) {
                        ArrayList<byte[]> arrayList2 = tL_codeSettings.logout_tokens;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList<>();
                            tL_codeSettings.logout_tokens = arrayList2;
                        }
                        arrayList2.add(((TLRPC.TL_auth_loggedOut) arrayList.get(i13)).future_auth_token);
                        if (tL_codeSettings.logout_tokens.size() >= 20) {
                            break;
                        }
                    }
                    SharedPreferences sharedPreferences3 = a.b.getSharedPreferences("saved_tokens", 0);
                    ArrayList arrayList3 = new ArrayList();
                    sharedPreferences3.edit().clear().apply();
                    System.currentTimeMillis();
                    for (int i14 = 0; i14 < Math.min(20, arrayList.size()); i14++) {
                        arrayList3.add((TLRPC.TL_auth_loggedOut) arrayList.get(i14));
                    }
                    if (arrayList3.size() > 0) {
                        SharedPreferences.Editor edit = sharedPreferences3.edit();
                        edit.putInt("count", arrayList3.size());
                        for (int i15 = 0; i15 < arrayList3.size(); i15++) {
                            SerializedData serializedData2 = new SerializedData(((TLRPC.TL_auth_loggedOut) arrayList3.get(i15)).getObjectSize());
                            ((TLRPC.TL_auth_loggedOut) arrayList3.get(i15)).serializeToStream(serializedData2);
                            edit.putString("log_out_token_" + i15, Utilities.f(serializedData2.toByteArray()));
                        }
                        edit.apply();
                    }
                }
                if (tL_codeSettings.logout_tokens != null) {
                    tL_codeSettings.flags |= 64;
                }
                SharedPreferences sharedPreferences4 = a.b.getSharedPreferences("mainconfig", 0);
                sharedPreferences4.edit().remove("sms_hash_code").apply();
                if (tL_codeSettings.allow_app_hash) {
                    SharedPreferences.Editor edit2 = sharedPreferences4.edit();
                    a.t();
                    edit2.putString("sms_hash", "O2P2z+/jBpJ").apply();
                } else {
                    sharedPreferences4.edit().remove("sms_hash").apply();
                }
                if (tL_codeSettings.allow_flashcall) {
                    try {
                        HashSet z1 = this.j0.z1();
                        if (!z1.isEmpty()) {
                            tL_codeSettings.unknown_number = false;
                            tL_codeSettings.current_number = Collection.EL.stream(z1).anyMatch(new n66(i8, (byte) 1));
                        } else {
                            tL_codeSettings.unknown_number = true;
                            if (znc.c() > 0) {
                                tL_codeSettings.allow_flashcall = false;
                            } else {
                                tL_codeSettings.current_number = false;
                            }
                        }
                    } catch (Exception e2) {
                        tL_codeSettings.unknown_number = true;
                        zf4.g(e2, true);
                    }
                }
                cp6 cp6Var8 = this.j0;
                if (cp6Var8.G != 2) {
                    i = ((e) cp6Var8).currentAccount;
                    ConnectionsManager.getInstance(i).cleanup(false);
                    TLMethod_auth_sendCode tLMethod_auth_sendCode2 = new TLMethod_auth_sendCode();
                    tLMethod_auth_sendCode2.api_hash = l21.e;
                    tLMethod_auth_sendCode2.api_id = l21.d;
                    tLMethod_auth_sendCode2.phone_number = i8;
                    i2 = ((e) this.j0).currentAccount;
                    swa n = swa.n(i2);
                    if (i8.equals(this.U) || n.q(i8)) {
                        int i16 = -1;
                        wwa d = xwa.d(-1, a.b, i8);
                        if (!d.b && (inputsimstatus = d.a) != null) {
                            inputsimstatus.fresh = true;
                        } else {
                            Context context2 = a.b;
                            TL_account.inputSimStatus inputsimstatus2 = new TL_account.inputSimStatus();
                            inputsimstatus2.status = new TL_account.simMatchStatusUnsupported();
                            inputsimstatus2.env = xwa.e(context2);
                            inputsimstatus2.active_subscription_count = 0;
                            inputsimstatus2.flags |= 16;
                            inputsimstatus = inputsimstatus2;
                        }
                        inputsimstatus.trigger = "login";
                        inputsimstatus.seq = Math.max(System.currentTimeMillis(), n.K + 1);
                        inputsimstatus.check_date = (int) (System.currentTimeMillis() / 1000);
                        n.K = inputsimstatus.seq;
                        TL_account.inputSimStatus inputsimstatus3 = d.a;
                        if (inputsimstatus3 != null && (inputsimstatus3.flags & 2) != 0) {
                            i16 = inputsimstatus3.matched_subscription_id;
                        }
                        n.L = i16;
                        n.M = i8;
                        n.v("login snapshot: ".concat(swa.f(inputsimstatus)));
                        tL_codeSettings.sim_status = inputsimstatus;
                    }
                    tLMethod_auth_sendCode2.settings = tL_codeSettings;
                    tLMethod_auth_sendCode = tLMethod_auth_sendCode2;
                } else {
                    TLMethod_account_sendChangePhoneCode tLMethod_account_sendChangePhoneCode = new TLMethod_account_sendChangePhoneCode();
                    tLMethod_account_sendChangePhoneCode.phone_number = i8;
                    tLMethod_account_sendChangePhoneCode.settings = tL_codeSettings;
                    tLMethod_auth_sendCode = tLMethod_account_sendChangePhoneCode;
                }
                TLMethod_auth_sendCode tLMethod_auth_sendCode3 = tLMethod_auth_sendCode;
                Bundle bundle = new Bundle();
                bundle.putString("phone", "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText()));
                try {
                    bundle.putString("ephone", "+" + mh8.i(this.a.getText().toString(), false) + " " + mh8.i(this.b.getText().toString(), false));
                } catch (Exception e3) {
                    zf4.g(e3, true);
                    bundle.putString("ephone", "+" + i8);
                }
                bundle.putString("phoneFormated", i8);
                u03 u03Var = this.G;
                if (u03Var != null) {
                    bundle.putString("country", u03Var.c);
                }
                this.N = true;
                ue3 ue3Var = new ue3((byte) 16, false);
                ue3Var.d = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
                ue3Var.b = this.G;
                ue3Var.c = (List) this.J.get(this.a.getText().toString());
                i3 = ((e) this.j0).currentAccount;
                this.j0.K1(ConnectionsManager.getInstance(i3).sendRequest(tLMethod_auth_sendCode3, new to0(this, bundle, i8, ue3Var, tL_codeSettings, tLMethod_auth_sendCode3, (byte) 2), 27), true);
                return;
            }
            cp6.N1(this.f, false);
        }
    }

    @Override
    public final void j() {
        p();
        dj2 dj2Var = this.y;
        if (dj2Var != null) {
            dj2Var.c(this.j0.E, false);
        }
        bm.h3(new qo6(this, (byte) 0), cp6.D0);
    }

    @Override
    public final void k(Bundle bundle) {
        String string = bundle.getString("phoneview_code");
        if (string != null) {
            this.a.setText(string);
        }
        String string2 = bundle.getString("phoneview_phone");
        if (string2 != null) {
            this.b.setText(string2);
        }
    }

    @Override
    public final void l(Bundle bundle) {
        String obj = this.a.getText().toString();
        if (obj.length() != 0) {
            bundle.putString("phoneview_code", obj);
        }
        String obj2 = this.b.getText().toString();
        if (obj2.length() != 0) {
            bundle.putString("phoneview_phone", obj2);
        }
    }

    public final boolean o() {
        cp6 cp6Var = this.j0;
        Activity parentActivity = cp6Var.getParentActivity();
        if (!this.c0 && !this.N && cp6Var.a == 0 && parentActivity != null && !parentActivity.isFinishing()) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw7.e().b(this, xw7.q4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.e().n(this, xw7.q4);
    }

    @Override
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (this.K) {
            this.K = false;
            return;
        }
        this.L = true;
        this.a.setText(((u03) this.H.get(i)).c);
        this.L = false;
    }

    public final void p() {
        boolean z;
        boolean z2;
        boolean z3;
        u03 u03Var;
        if (!this.W && this.j0.G == 0) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
                if (bm.P1()) {
                    if (this.j0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 26 && this.j0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") != 0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    cp6 cp6Var = this.j0;
                    if (cp6Var.x && (!z || !z2)) {
                        cp6Var.s.clear();
                        if (!z) {
                            this.j0.s.add("android.permission.READ_PHONE_STATE");
                        }
                        if (!z2 && i >= 26) {
                            this.j0.s.add("android.permission.READ_PHONE_NUMBERS");
                        }
                        if (!this.j0.s.isEmpty()) {
                            this.j0.e0 = true;
                            new n86(this, new ArrayList(this.j0.s), (byte) 29).run();
                            return;
                        }
                        return;
                    }
                    this.W = true;
                    if (!cp6Var.y && z && z2) {
                        this.a.setAlpha(0.0f);
                        this.b.setAlpha(0.0f);
                        String i2 = mh8.i(telephonyManager.getLine1Number(), false);
                        if (!TextUtils.isEmpty(i2)) {
                            int i3 = 4;
                            String str = null;
                            if (i2.length() > 4) {
                                while (true) {
                                    if (i3 >= 1) {
                                        String substring = i2.substring(0, i3);
                                        List list = (List) this.I.get(substring);
                                        if (list == null) {
                                            u03Var = null;
                                        } else if (list.size() > 1) {
                                            String string = pk7.e1().getString("phone_code_last_matched_" + substring, null);
                                            u03Var = (u03) list.get(list.size() - 1);
                                            if (string != null) {
                                                ArrayList arrayList = this.H;
                                                int size = arrayList.size();
                                                int i4 = 0;
                                                while (true) {
                                                    if (i4 >= size) {
                                                        break;
                                                    }
                                                    Object obj = arrayList.get(i4);
                                                    i4++;
                                                    u03 u03Var2 = (u03) obj;
                                                    if (Objects.equals(u03Var2.d, string)) {
                                                        u03Var = u03Var2;
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            u03Var = (u03) list.get(0);
                                        }
                                        if (u03Var != null) {
                                            str = i2.substring(i3);
                                            this.a.setText(substring);
                                            z3 = true;
                                            break;
                                        }
                                        i3--;
                                    } else {
                                        z3 = false;
                                        break;
                                    }
                                }
                                if (!z3) {
                                    str = i2.substring(1);
                                    this.a.setText(i2.substring(0, 1));
                                }
                            }
                            if (str != null) {
                                this.b.requestFocus();
                                this.b.setText(str);
                                zo6 zo6Var = this.b;
                                zo6Var.setSelection(zo6Var.length());
                            }
                        }
                        if (this.b.length() > 0) {
                            AnimatorSet duration = new AnimatorSet().setDuration(300L);
                            zo6 zo6Var2 = this.a;
                            Property property = View.ALPHA;
                            duration.playTogether(ObjectAnimator.ofFloat(zo6Var2, property, 1.0f), ObjectAnimator.ofFloat(this.b, property, 1.0f));
                            duration.start();
                            this.O = true;
                            return;
                        }
                        this.a.setAlpha(1.0f);
                        this.b.setAlpha(1.0f);
                    }
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    public final void q() {
        String str;
        int i;
        String str2 = this.S;
        zo6 zo6Var = this.b;
        if (zo6Var.getText() == null) {
            str = "";
        } else {
            str = zo6Var.getText().toString().replace(" ", "");
        }
        HashMap hashMap = this.J;
        String str3 = null;
        if (hashMap.get(str2) != null && !((List) hashMap.get(str2)).isEmpty()) {
            List list = (List) hashMap.get(str2);
            if (!str.isEmpty()) {
                i = 0;
                while (i < list.size()) {
                    if (str.startsWith(((String) list.get(i)).replace(" ", "").replace("X", "").replace("0", ""))) {
                        break;
                    }
                    i++;
                }
            }
            i = -1;
            if (i == -1) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    String str4 = (String) list.get(i2);
                    if (str4.startsWith("X") || str4.startsWith("0")) {
                        i = i2;
                        break;
                    }
                }
                if (i == -1) {
                    i = 0;
                }
            }
            if (this.T != i) {
                String str5 = (String) ((List) hashMap.get(str2)).get(i);
                int selectionStart = zo6Var.getSelectionStart();
                int selectionEnd = zo6Var.getSelectionEnd();
                if (str5 != null) {
                    str3 = str5.replace('X', '0');
                }
                zo6Var.setHintText(str3);
                zo6Var.setSelection(Math.max(0, Math.min(zo6Var.length(), selectionStart)), Math.max(0, Math.min(zo6Var.length(), selectionEnd)));
                this.T = i;
            }
        } else if (this.T != -1) {
            int selectionStart2 = zo6Var.getSelectionStart();
            int selectionEnd2 = zo6Var.getSelectionEnd();
            zo6Var.setHintText((String) null);
            zo6Var.setSelection(selectionStart2, selectionEnd2);
            this.T = -1;
        }
    }

    public final void r() {
        String country;
        TLMethod_help_getCountriesList tLMethod_help_getCountriesList = new TLMethod_help_getCountriesList();
        if (wi6.D0().B != null) {
            country = wi6.D0().B.c();
        } else {
            country = Locale.getDefault().getCountry();
        }
        tLMethod_help_getCountriesList.lang_code = country;
        this.j0.getConnectionsManager().sendRequest(tLMethod_help_getCountriesList, new uo6(this, (byte) 0), 10);
    }

    public final void s() {
        int i;
        int i2;
        int i3;
        cp6 cp6Var = this.j0;
        if (cp6Var.G == 0 && !this.a0 && !this.c0 && !cp6Var.e0) {
            i = ((e) cp6Var).currentAccount;
            pk7 u1 = pk7.u1(i);
            if (!u1.F3) {
                if (!this.b0) {
                    this.b0 = true;
                    i2 = ((e) cp6Var).currentAccount;
                    xw7.f(i2).a(this, xw7.K2);
                    i3 = ((e) cp6Var).currentAccount;
                    ConnectionsManager.getInstance(i3).updateDcSettings();
                    return;
                }
                return;
            }
            this.a0 = true;
            boolean z = l21.j;
            if (z && u1.G3) {
                zh3 zh3Var = new zh3(this, (byte) 27);
                if (!z) {
                    zh3Var.a(Collections.EMPTY_LIST);
                    return;
                }
                tm4 tm4Var = xm4.a;
                if (tm4Var == null) {
                    Object b = dm4.c().b(tm4.class);
                    b.getClass();
                    tm4Var = (tm4) b;
                    xm4.a = tm4Var;
                }
                ljd.b.a("Getting Verification Support Info for all SIM slots", new Object[0]);
                sjd sjdVar = new sjd(do2.b(0, 1));
                gid gidVar = ((ljd) tm4Var).a;
                vi0 vi0Var = gid.l;
                Log.i(vi0Var.b, vi0Var.b("Requesting verification support info.", new Object[0]));
                kwb b2 = lwb.b();
                b2.c = new vb4[]{axd.a};
                b2.a = new oed(sjdVar, (byte) 7);
                b2.d = (char) 37303;
                Task e = gidVar.e(0, b2.a());
                e.getClass();
                Task continueWithTask = e.continueWithTask(new Object());
                continueWithTask.getClass();
                continueWithTask.addOnSuccessListener(new tc((byte) 0), new um4(zh3Var)).addOnFailureListener(new tc((byte) 0), new um4(zh3Var));
                return;
            }
            t(false);
        }
    }

    public final void t(final boolean z) {
        boolean z2;
        final int i;
        qf7 qf7Var;
        cp6 cp6Var = this.j0;
        if (cp6Var.G == 0 && Build.VERSION.SDK_INT >= 28 && (z2 = l21.i) && !this.h0) {
            if (z || !this.g0) {
                this.h0 = true;
                this.g0 = true;
                final Context context = getContext();
                i = ((e) cp6Var).currentAccount;
                final to6 to6Var = new to6(this, (byte) 0);
                if (!z2) {
                    qf7Var = null;
                } else {
                    context.getClass();
                    final x43 x43Var = new x43(context, (byte) 0);
                    final boolean[] zArr = new boolean[1];
                    TLMethod_auth_initPasskeyLogin tLMethod_auth_initPasskeyLogin = new TLMethod_auth_initPasskeyLogin();
                    tLMethod_auth_initPasskeyLogin.api_id = l21.d;
                    tLMethod_auth_initPasskeyLogin.api_hash = l21.e;
                    final Runnable[] runnableArr = {new nv2(i, ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod_auth_initPasskeyLogin, new tc((byte) 0), new vpc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            x98.b(zArr, to6Var, z, x43Var, context, i, runnableArr, (TL_account.passkeyLoginOptions) obj, (TLRPC.TL_error) obj2);
                        }
                    }, 8), (byte) 6)};
                    qf7Var = new qf7(zArr, runnableArr, (byte) 2);
                }
                this.i0 = qf7Var;
            }
        }
    }

    public final void u(String str, u03 u03Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = wi6.E0(u03Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new t03((byte) 4), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) u03Var.a);
        setCountryButtonText(sy3.m(spannableStringBuilder, this.d.getCurrentView().getPaint().getFontMetricsInt(), false, null, 0));
        this.S = str;
        this.T = -1;
        q();
    }

    @Override
    public final void updateColors() {
        this.c.setTextColor(p0c.v0(null, p0c.A6, false));
        int v0 = p0c.v0(null, p0c.x6, false);
        ud6 ud6Var = this.n;
        ud6Var.setTextColor(v0);
        ud6Var.setLinkTextColor(p0c.v0(null, p0c.Rc, false));
        int i = 0;
        while (true) {
            lzb lzbVar = this.d;
            if (i >= lzbVar.getChildCount()) {
                break;
            }
            TextView textView = (TextView) lzbVar.getChildAt(i);
            textView.setTextColor(p0c.v0(null, p0c.A6, false));
            textView.setHintTextColor(p0c.v0(null, p0c.B6, false));
            i++;
        }
        int i2 = p0c.B6;
        int v02 = p0c.v0(null, i2, false);
        int i3 = this.w;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        ImageView imageView = this.s;
        cp6.u1(imageView, v02, i3, mode);
        this.w = v02;
        int themedColor = this.j0.getThemedColor(p0c.c6);
        cp6.v1(imageView, themedColor, this.x);
        this.x = themedColor;
        int i4 = p0c.A6;
        this.h.setTextColor(p0c.v0(null, i4, false));
        int v03 = p0c.v0(null, i4, false);
        zo6 zo6Var = this.a;
        zo6Var.setTextColor(v03);
        int i5 = p0c.f6;
        zo6Var.setCursorColor(p0c.v0(null, i5, false));
        this.r.setBackgroundColor(p0c.v0(null, p0c.e6, false));
        int v04 = p0c.v0(null, i4, false);
        zo6 zo6Var2 = this.b;
        zo6Var2.setTextColor(v04);
        zo6Var2.setHintTextColor(p0c.v0(null, i2, false));
        zo6Var2.setCursorColor(p0c.v0(null, i5, false));
        dj2 dj2Var = this.y;
        if (dj2Var != null) {
            int i6 = p0c.S6;
            int i7 = p0c.Q6;
            int i8 = p0c.R6;
            CheckBoxSquare checkBoxSquare = dj2Var.n;
            if (checkBoxSquare != null) {
                checkBoxSquare.s = i6;
                checkBoxSquare.w = i7;
                checkBoxSquare.x = i8;
                checkBoxSquare.invalidate();
            }
            dj2Var.g();
        }
        dj2 dj2Var2 = this.E;
        if (dj2Var2 != null) {
            int i9 = p0c.S6;
            int i10 = p0c.Q6;
            int i11 = p0c.R6;
            CheckBoxSquare checkBoxSquare2 = dj2Var2.n;
            if (checkBoxSquare2 != null) {
                checkBoxSquare2.s = i9;
                checkBoxSquare2.w = i10;
                checkBoxSquare2.x = i11;
                checkBoxSquare2.invalidate();
            }
            dj2Var2.g();
        }
        this.f.f();
        this.e.f();
    }

    @Override
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
