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
public final class av6 extends p5b implements AdapterView.OnItemSelectedListener, r28 {
    public static final int n0 = 0;
    public final hl2 H;
    public byte I;
    public c33 J;
    public final ArrayList K;
    public final HashMap L;
    public final HashMap M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public int S;
    public long T;
    public Toast U;
    public String V;
    public int W;
    public final yu6 a;
    public String a0;
    public final yu6 b;
    public boolean b0;
    public final TextView c;
    public boolean c0;
    public final a6c d;
    public boolean d0;
    public final da8 e;
    public boolean e0;
    public final da8 f;
    public boolean f0;
    public CancellationTokenSource g0;
    public final TextView h;
    public ef h0;
    public ef i0;
    public boolean j0;
    public boolean k0;
    public bl7 l0;
    public final bv6 m0;
    public final tj6 n;
    public final View r;
    public final ImageView s;
    public int w;
    public int x;
    public final hl2 y;

    public av6(bv6 bv6Var, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        this.m0 = bv6Var;
        this.I = (byte) 0;
        this.K = new ArrayList();
        this.L = new HashMap();
        this.M = new HashMap();
        this.N = false;
        this.O = false;
        this.P = false;
        this.Q = false;
        this.R = false;
        this.S = 0;
        this.T = 0L;
        this.W = -1;
        this.j0 = false;
        this.k0 = false;
        setOrientation(1);
        setGravity(17);
        TextView textView = new TextView(context);
        this.c = textView;
        yw2.t(textView, 1, 18.0f);
        if (bv6Var.J == 2) {
            i = 2131752481;
        } else {
            i = 2131742152;
        }
        textView.setText(uo6.M0(i, null));
        textView.setGravity(17);
        textView.setLineSpacing(cn.M(2.0f), 1.0f);
        addView(textView, eff.d(-1, -2.0f, 1, 32.0f, 0.0f, 32.0f, 0.0f));
        textView.setOnClickListener(new o46(this, context, (byte) 13));
        tj6 tj6Var = new tj6(context, null);
        this.n = tj6Var;
        if (bv6Var.J == 2) {
            i2 = 2131752482;
        } else {
            i2 = 2131744360;
        }
        tj6Var.setText(uo6.M0(i2, null));
        tj6Var.setTextSize(1, 14.0f);
        tj6Var.setGravity(17);
        tj6Var.setLineSpacing(cn.M(2.0f), 1.0f);
        addView(tj6Var, eff.t(-1, -2, 1, 32, 8, 32, 0));
        ?? viewSwitcher = new ViewSwitcher(context);
        this.d = viewSwitcher;
        viewSwitcher.setFactory(new zq3(context, (byte) 1));
        Animation loadAnimation = AnimationUtils.loadAnimation(context, 2130772019);
        loadAnimation.setInterpolator(xz3.e);
        viewSwitcher.setInAnimation(loadAnimation);
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setImageResource(2131232204);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.addView((View) viewSwitcher, eff.m(1.0f, 0, -2, 0, 0, 0));
        linearLayout.addView(imageView, eff.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
        da8 da8Var = new da8(context, null);
        this.e = da8Var;
        da8Var.setText(uo6.M0(2131751677, null));
        da8Var.addView(linearLayout, eff.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        da8Var.setForceUseCenter(true);
        da8Var.setFocusable(true);
        da8Var.setContentDescription(uo6.M0(2131751677, null));
        da8Var.setOnFocusChangeListener(new pv0(this, (byte) 13));
        addView(da8Var, eff.k(16.0f, 24.0f, 16.0f, 14.0f, -1, 58));
        da8Var.setOnClickListener(new View.OnClickListener(this) {
            public final av6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                b61 b61Var;
                String str;
                int i5;
                int i6;
                byte b = r2;
                av6 av6Var = this.b;
                switch (b) {
                    case 0:
                        bv6 bv6Var2 = av6Var.m0;
                        if (bv6Var2.getParentActivity() != null) {
                            boolean z = !bv6Var2.H;
                            bv6Var2.H = z;
                            ((hl2) view).c(z, true);
                            boolean z2 = bv6Var2.H;
                            ff6 ff6Var = bv6Var2.d0;
                            if (z2) {
                                b61Var = new b61(ff6Var, null);
                                str = "SyncContactsOn";
                                i5 = 2131743739;
                                i6 = 2131623992;
                            } else {
                                b61Var = new b61(ff6Var, null);
                                str = "SyncContactsOff";
                                i5 = 2131743740;
                                i6 = 2131623991;
                            }
                            yw2.v(str, i5, b61Var, i6, 36);
                            return;
                        }
                        return;
                    case 1:
                        bv6 bv6Var3 = av6Var.m0;
                        if (bv6Var3.getParentActivity() != null) {
                            boolean z3 = !bv6Var3.I;
                            bv6Var3.I = z3;
                            ((hl2) view).c(z3, true);
                            if (bv6Var3.getConnectionsManager().isTestBackend() != bv6Var3.I) {
                                bv6Var3.getConnectionsManager().switchBackend(false);
                                cq7 messagesController = bv6Var3.getMessagesController();
                                messagesController.getConnectionsManager().sendRequest(new TLMethod_help_getAppConfig(), new kk7(messagesController, (byte) 24), 10);
                            }
                            av6Var.r();
                            return;
                        }
                        return;
                    default:
                        g33 g33Var = new g33(av6Var.K, true);
                        g33Var.r = new wu6(av6Var);
                        av6Var.m0.presentFragment(g33Var);
                        return;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        da8 da8Var2 = new da8(context, null);
        this.f = da8Var2;
        da8Var2.addView(linearLayout2, eff.d(-1, -2.0f, 16, 16.0f, 8.0f, 16.0f, 8.0f));
        da8Var2.setText(uo6.M0(2131746855, null));
        addView(da8Var2, eff.k(16.0f, 8.0f, 16.0f, 8.0f, -1, 58));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setText("+");
        textView2.setTextSize(1, 16.0f);
        textView2.setFocusable(false);
        linearLayout2.addView(textView2, eff.o(-2, -2));
        yu6 yu6Var = new yu6(this, context, (byte) 0);
        this.a = yu6Var;
        yu6Var.setInputType(3);
        yu6Var.setCursorSize(cn.M(20.0f));
        yu6Var.setCursorWidth(1.5f);
        yu6Var.setPadding(cn.M(10.0f), 0, 0, 0);
        yu6Var.setTextSize(1, 16.0f);
        yu6Var.setMaxLines(1);
        yu6Var.setGravity(19);
        yu6Var.setImeOptions(268435461);
        yu6Var.setBackground(null);
        yu6Var.setShowSoftInputOnFocus(cn.E1());
        yu6Var.setContentDescription(uo6.M0(2131748379, null));
        linearLayout2.addView(yu6Var, eff.k(-9.0f, 0.0f, 0.0f, 0.0f, 55, 36));
        yu6Var.addTextChangedListener(new ms6(this, (byte) 3));
        yu6Var.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final av6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i5, KeyEvent keyEvent) {
                byte b = r2;
                av6 av6Var = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 5) {
                            return false;
                        }
                        pu6 pu6Var = av6Var.m0.f0;
                        if (pu6Var != null) {
                            pu6Var.h.callOnClick();
                        } else {
                            av6Var.h(null);
                        }
                        return true;
                    default:
                        yu6 yu6Var2 = av6Var.b;
                        if (i5 != 5) {
                            return false;
                        }
                        yu6Var2.requestFocus();
                        yu6Var2.setSelection(yu6Var2.length());
                        return true;
                }
            }
        });
        View view = new View(context);
        this.r = view;
        LinearLayout.LayoutParams k = eff.k(4.0f, 8.0f, 12.0f, 8.0f, 0, -1);
        k.width = Math.max(2, cn.M(0.5f));
        linearLayout2.addView(view, k);
        yu6 yu6Var2 = new yu6(this, context, (byte) 1);
        this.b = yu6Var2;
        yu6Var2.setInputType(3);
        yu6Var2.setPadding(0, 0, 0, 0);
        yu6Var2.setCursorSize(cn.M(20.0f));
        yu6Var2.setCursorWidth(1.5f);
        yu6Var2.setTextSize(1, 16.0f);
        yu6Var2.setMaxLines(1);
        yu6Var2.setGravity(19);
        yu6Var2.setImeOptions(268435461);
        yu6Var2.setBackground(null);
        yu6Var2.setShowSoftInputOnFocus(cn.E1());
        yu6Var2.setContentDescription(uo6.M0(2131746855, null));
        linearLayout2.addView(yu6Var2, eff.c(36.0f, -1));
        yu6Var2.addTextChangedListener(new oo2(this, (byte) 1));
        yu6Var2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final av6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i5, KeyEvent keyEvent) {
                byte b = r2;
                av6 av6Var = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 5) {
                            return false;
                        }
                        pu6 pu6Var = av6Var.m0.f0;
                        if (pu6Var != null) {
                            pu6Var.h.callOnClick();
                        } else {
                            av6Var.h(null);
                        }
                        return true;
                    default:
                        yu6 yu6Var22 = av6Var.b;
                        if (i5 != 5) {
                            return false;
                        }
                        yu6Var22.requestFocus();
                        yu6Var22.setSelection(yu6Var22.length());
                        return true;
                }
            }
        });
        int i5 = 56;
        if (bv6Var.y && bv6Var.J == 0) {
            hl2 hl2Var = new hl2(context, 2);
            this.y = hl2Var;
            hl2Var.e(uo6.M0(2131743747, "SyncContacts"), "", bv6Var.H, false, false);
            if (uo6.a0 && cn.Q1()) {
                i4 = 56;
            } else {
                i4 = 0;
            }
            addView(hl2Var, eff.t(-2, -1, 51, 16, 0, 16 + i4, 0));
            hl2Var.setOnClickListener(new View.OnClickListener(this) {
                public final av6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    b61 b61Var;
                    String str;
                    int i52;
                    int i6;
                    byte b = r2;
                    av6 av6Var = this.b;
                    switch (b) {
                        case 0:
                            bv6 bv6Var2 = av6Var.m0;
                            if (bv6Var2.getParentActivity() != null) {
                                boolean z = !bv6Var2.H;
                                bv6Var2.H = z;
                                ((hl2) view2).c(z, true);
                                boolean z2 = bv6Var2.H;
                                ff6 ff6Var = bv6Var2.d0;
                                if (z2) {
                                    b61Var = new b61(ff6Var, null);
                                    str = "SyncContactsOn";
                                    i52 = 2131743739;
                                    i6 = 2131623992;
                                } else {
                                    b61Var = new b61(ff6Var, null);
                                    str = "SyncContactsOff";
                                    i52 = 2131743740;
                                    i6 = 2131623991;
                                }
                                yw2.v(str, i52, b61Var, i6, 36);
                                return;
                            }
                            return;
                        case 1:
                            bv6 bv6Var3 = av6Var.m0;
                            if (bv6Var3.getParentActivity() != null) {
                                boolean z3 = !bv6Var3.I;
                                bv6Var3.I = z3;
                                ((hl2) view2).c(z3, true);
                                if (bv6Var3.getConnectionsManager().isTestBackend() != bv6Var3.I) {
                                    bv6Var3.getConnectionsManager().switchBackend(false);
                                    cq7 messagesController = bv6Var3.getMessagesController();
                                    messagesController.getConnectionsManager().sendRequest(new TLMethod_help_getAppConfig(), new kk7(messagesController, (byte) 24), 10);
                                }
                                av6Var.r();
                                return;
                            }
                            return;
                        default:
                            g33 g33Var = new g33(av6Var.K, true);
                            g33Var.r = new wu6(av6Var);
                            av6Var.m0.presentFragment(g33Var);
                            return;
                    }
                }
            });
            i3 = 48;
        } else {
            i3 = 72;
        }
        boolean z = e41.a;
        if (bv6Var.J == 0) {
            hl2 hl2Var2 = new hl2(context, 2);
            this.H = hl2Var2;
            String M0 = uo6.M0(2131751529, null);
            boolean isTestBackend = bv6Var.getConnectionsManager().isTestBackend();
            bv6Var.I = isTestBackend;
            hl2Var2.e(M0, "", isTestBackend, false, false);
            addView(hl2Var2, eff.t(-2, -1, 51, 16, 0, 16 + ((uo6.a0 && cn.Q1()) ? i5 : 0), 0));
            i3 -= 24;
            hl2Var2.setOnClickListener(new View.OnClickListener(this) {
                public final av6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    b61 b61Var;
                    String str;
                    int i52;
                    int i6;
                    byte b = r2;
                    av6 av6Var = this.b;
                    switch (b) {
                        case 0:
                            bv6 bv6Var2 = av6Var.m0;
                            if (bv6Var2.getParentActivity() != null) {
                                boolean z2 = !bv6Var2.H;
                                bv6Var2.H = z2;
                                ((hl2) view2).c(z2, true);
                                boolean z22 = bv6Var2.H;
                                ff6 ff6Var = bv6Var2.d0;
                                if (z22) {
                                    b61Var = new b61(ff6Var, null);
                                    str = "SyncContactsOn";
                                    i52 = 2131743739;
                                    i6 = 2131623992;
                                } else {
                                    b61Var = new b61(ff6Var, null);
                                    str = "SyncContactsOff";
                                    i52 = 2131743740;
                                    i6 = 2131623991;
                                }
                                yw2.v(str, i52, b61Var, i6, 36);
                                return;
                            }
                            return;
                        case 1:
                            bv6 bv6Var3 = av6Var.m0;
                            if (bv6Var3.getParentActivity() != null) {
                                boolean z3 = !bv6Var3.I;
                                bv6Var3.I = z3;
                                ((hl2) view2).c(z3, true);
                                if (bv6Var3.getConnectionsManager().isTestBackend() != bv6Var3.I) {
                                    bv6Var3.getConnectionsManager().switchBackend(false);
                                    cq7 messagesController = bv6Var3.getMessagesController();
                                    messagesController.getConnectionsManager().sendRequest(new TLMethod_help_getAppConfig(), new kk7(messagesController, (byte) 24), 10);
                                }
                                av6Var.r();
                                return;
                            }
                            return;
                        default:
                            g33 g33Var = new g33(av6Var.K, true);
                            g33Var.r = new wu6(av6Var);
                            av6Var.m0.presentFragment(g33Var);
                            return;
                    }
                }
            });
        }
        if (i3 > 0 && !cn.Q1()) {
            View space = new Space(context);
            space.setMinimumHeight(cn.M(i3));
            addView(space, eff.o(-2, -2));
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
                    String i0 = uo6.i0(2131750439, obj.d);
                    if (!TextUtils.isEmpty(i0) && !TextUtils.equals(obj.d, i0)) {
                        obj.b = obj.a;
                        obj.a = i0;
                    }
                }
                this.K.add(0, obj);
                List list = (List) this.L.get(split[0]);
                if (list == null) {
                    HashMap hashMap2 = this.L;
                    String str2 = split[0];
                    ArrayList arrayList = new ArrayList();
                    hashMap2.put(str2, arrayList);
                    list = arrayList;
                }
                list.add(obj);
                if (split.length > 3) {
                    this.M.put(split[0], Collections.singletonList(split[3]));
                }
                hashMap.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            rk4.g(e, true);
        }
        Collections.sort(this.K, Comparator$CC.comparing(new m20((byte) 10)));
        try {
            TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
        } catch (Exception e2) {
            rk4.g(e2, true);
        }
        ConnectionsManager.getInstance(bv6Var.getAccountInstance().a).sendRequest(new TLMethod_help_getNearestDc(), new o34(this, hashMap, (byte) 23), 10);
        if (this.a.length() == 0) {
            setCountryButtonText(null);
            this.b.setHintText((String) null);
            this.I = (byte) 1;
        }
        if (this.a.length() != 0) {
            this.b.requestFocus();
            yu6 yu6Var3 = this.b;
            yu6Var3.setSelection(yu6Var3.length());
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
        loadAnimation.setInterpolator(xz3.e);
        this.d.setOutAnimation(loadAnimation);
        CharSequence text = this.d.getCurrentView().getText();
        a6c a6cVar = this.d;
        if ((!TextUtils.isEmpty(charSequence) || !TextUtils.isEmpty(text)) && !Objects.equals(text, charSequence)) {
            z = true;
        } else {
            z = false;
        }
        a6cVar.a(charSequence, z, false);
        da8 da8Var = this.e;
        if (charSequence != null) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        da8Var.b(f, f, true);
    }

    @Override
    public final boolean a() {
        return true;
    }

    @Override
    public final void d() {
        this.Q = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        if (i == v28.r4) {
            this.d.getCurrentView().invalidate();
            return;
        }
        int i5 = v28.K2;
        if (i == i5) {
            bv6 bv6Var = this.m0;
            i3 = ((e) bv6Var).currentAccount;
            if (i2 == i3 && this.e0) {
                this.e0 = false;
                i4 = ((e) bv6Var).currentAccount;
                v28.f(i4).n(this, i5);
                if (o()) {
                    s();
                }
            }
        }
    }

    @Override
    public final void e() {
        int i;
        bl7 bl7Var = this.l0;
        if (bl7Var != null) {
            bl7Var.run();
            this.l0 = null;
        }
        this.f0 = true;
        if (this.e0) {
            this.e0 = false;
            i = ((e) this.m0).currentAccount;
            v28.f(i).n(this, v28.K2);
        }
        CancellationTokenSource cancellationTokenSource = this.g0;
        if (cancellationTokenSource != null) {
            cancellationTokenSource.cancel();
            this.g0 = null;
        }
        ef efVar = this.h0;
        if (efVar != null) {
            efVar.dismiss();
            this.h0 = null;
        }
        ef efVar2 = this.i0;
        if (efVar2 != null) {
            efVar2.dismiss();
            this.i0 = null;
        }
    }

    @Override
    public String getHeaderName() {
        return uo6.M0(2131742142, "YourPhone");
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
        if (this.m0.getParentActivity() != null && !this.Q && !this.m0.x0) {
            boolean z9 = e41.a;
            rk4.b("sim status = " + ((TelephonyManager) a.b.getSystemService("phone")).getSimState());
            if (this.a.length() != 0 && this.b.length() != 0) {
                String str2 = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
                if (!this.R) {
                    Point point = cn.q;
                    if (point.x > point.y && !this.m0.H1() && this.m0.W.J() > cn.M(20.0f)) {
                        bv6 bv6Var = this.m0;
                        bv6Var.X = new qu6(this, (byte) 1);
                        cn.x1(bv6Var.fragmentView);
                        return;
                    }
                    bv6 bv6Var2 = this.m0;
                    Context context = this.m0.fragmentView.getContext();
                    bv6 bv6Var3 = this.m0;
                    bv6Var2.f0 = new pu6(context, (ViewGroup) bv6Var3.fragmentView, bv6Var3.R, str2, new ci3(this));
                    pu6 pu6Var = this.m0.f0;
                    pu6Var.getClass();
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
                    duration.addListener(new ou6(pu6Var, (byte) 0));
                    duration.addUpdateListener(new lu6(pu6Var, (byte) 1));
                    duration.setInterpolator(k93.f);
                    duration.start();
                    return;
                }
                this.R = false;
                pu6 pu6Var2 = this.m0.f0;
                if (pu6Var2 != null) {
                    int i4 = pu6.J;
                    pu6Var2.a();
                }
                boolean P1 = cn.P1();
                if (P1) {
                    if (this.m0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (this.m0.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    int i5 = Build.VERSION.SDK_INT;
                    if (i5 >= 28 && this.m0.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") != 0) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    if (i5 >= 26 && this.m0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") != 0) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    bv6 bv6Var4 = this.m0;
                    z = P1;
                    if (bv6Var4.w) {
                        bv6Var4.r.clear();
                        if (!z3) {
                            this.m0.r.add("android.permission.READ_PHONE_STATE");
                        }
                        if (!z4) {
                            this.m0.r.add("android.permission.CALL_PHONE");
                        }
                        if (!z5) {
                            this.m0.r.add("android.permission.READ_CALL_LOG");
                        }
                        if (!z8 && i5 >= 26) {
                            this.m0.r.add("android.permission.READ_PHONE_NUMBERS");
                        }
                        if (!this.m0.r.isEmpty()) {
                            SharedPreferences g1 = cq7.g1();
                            if (!g1.getBoolean("firstlogin", true) && !this.m0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !this.m0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                                try {
                                    this.m0.getParentActivity().requestPermissions((String[]) this.m0.r.toArray(new String[0]), 6);
                                    return;
                                } catch (Exception e) {
                                    rk4.g(e, true);
                                    return;
                                }
                            }
                            g1.edit().putBoolean("firstlogin", false).commit();
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.m0.getParentActivity());
                            alertDialog$Builder.j(uo6.M0(2131751694, "Continue"), null);
                            int i6 = 2131623958;
                            if (!z3 && (!z4 || !z5)) {
                                alertDialog$Builder.a.X = uo6.M0(2131754227, "AllowReadCallAndLog");
                            } else if (z4 && z5) {
                                alertDialog$Builder.a.X = uo6.M0(2131754228, "AllowReadCall");
                                i6 = 2131624083;
                            } else {
                                alertDialog$Builder.a.X = uo6.M0(2131754226, "AllowReadCallLog");
                            }
                            int i7 = d7c.F5;
                            alertDialog$Builder.l(i6, 46, d7c.v0(null, i7, false), null);
                            alertDialog$Builder.m(i7, null);
                            bv6 bv6Var5 = this.m0;
                            bv6Var5.h = bv6Var5.showDialog(alertDialog$Builder.a);
                            this.R = true;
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
                if (this.I == z2) {
                    this.m0.P1(uo6.M0(2131745632, null), uo6.M0(2131752057, "ChooseCountry"));
                    this.m0.O1(false, z2);
                    return;
                }
                String str3 = "";
                String i8 = an8.i("" + ((Object) this.a.getText()) + ((Object) this.b.getText()), false);
                bv6 bv6Var6 = this.m0;
                if (bv6Var6.J == 0 && (bv6Var6.getParentActivity() instanceof LaunchActivity)) {
                    for (int i9 = 0; i9 < 4; i9++) {
                        yuc h = yuc.h(i9);
                        if (h.o() && PhoneNumberUtils.compare(i8, h.f().phone)) {
                            boolean isTestBackend = ConnectionsManager.getInstance(i9).isTestBackend();
                            bv6 bv6Var7 = this.m0;
                            if (isTestBackend == bv6Var7.I) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(bv6Var7.getParentActivity());
                                alertDialog$Builder2.a.V = uo6.M0(2131689472, null);
                                alertDialog$Builder2.a.X = uo6.M0(2131754704, "AccountAlreadyLoggedIn");
                                alertDialog$Builder2.j(uo6.M0(2131754689, "AccountSwitch"), new ri(this, i9, (byte) 13));
                                alertDialog$Builder2.g(uo6.M0(2131747396, "OK"), null);
                                this.m0.showDialog(alertDialog$Builder2.a);
                                this.m0.O1(false, true);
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
                if (this.m0.r0 || TextUtils.isEmpty(e41.f)) {
                    tL_codeSettings.allow_firebase = false;
                }
                ArrayList b = k70.b();
                if (b != null) {
                    for (int i10 = 0; i10 < b.size(); i10++) {
                        if (((TLRPC.TL_auth_authorization) b.get(i10)).future_auth_token != null) {
                            if (tL_codeSettings.logout_tokens == null) {
                                tL_codeSettings.logout_tokens = new ArrayList<>();
                            }
                            boolean z10 = e41.a;
                            rk4.b("login token to check ".concat(new String(((TLRPC.TL_auth_authorization) b.get(i10)).future_auth_token, StandardCharsets.UTF_8)));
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
                        HashSet G1 = this.m0.G1();
                        if (!G1.isEmpty()) {
                            tL_codeSettings.unknown_number = false;
                            tL_codeSettings.current_number = Collection.EL.stream(G1).anyMatch(new lc6(i8, (byte) 1));
                        } else {
                            tL_codeSettings.unknown_number = true;
                            if (yuc.c() > 0) {
                                tL_codeSettings.allow_flashcall = false;
                            } else {
                                tL_codeSettings.current_number = false;
                            }
                        }
                    } catch (Exception e2) {
                        tL_codeSettings.unknown_number = true;
                        rk4.g(e2, true);
                    }
                }
                bv6 bv6Var8 = this.m0;
                if (bv6Var8.J != 2) {
                    i = ((e) bv6Var8).currentAccount;
                    ConnectionsManager.getInstance(i).cleanup(false);
                    TLMethod_auth_sendCode tLMethod_auth_sendCode2 = new TLMethod_auth_sendCode();
                    tLMethod_auth_sendCode2.api_hash = e41.e;
                    tLMethod_auth_sendCode2.api_id = e41.d;
                    tLMethod_auth_sendCode2.phone_number = i8;
                    i2 = ((e) this.m0).currentAccount;
                    k3b n = k3b.n(i2);
                    if (i8.equals(this.a0) || n.q(i8)) {
                        int i16 = -1;
                        o3b d = p3b.d(-1, a.b, i8);
                        if (!d.b && (inputsimstatus = d.a) != null) {
                            inputsimstatus.fresh = true;
                        } else {
                            Context context2 = a.b;
                            TL_account.inputSimStatus inputsimstatus2 = new TL_account.inputSimStatus();
                            inputsimstatus2.status = new TL_account.simMatchStatusUnsupported();
                            inputsimstatus2.env = p3b.e(context2);
                            inputsimstatus2.active_subscription_count = 0;
                            inputsimstatus2.flags |= 16;
                            inputsimstatus = inputsimstatus2;
                        }
                        inputsimstatus.trigger = "login";
                        inputsimstatus.seq = Math.max(System.currentTimeMillis(), n.N + 1);
                        inputsimstatus.check_date = (int) (System.currentTimeMillis() / 1000);
                        n.N = inputsimstatus.seq;
                        TL_account.inputSimStatus inputsimstatus3 = d.a;
                        if (inputsimstatus3 != null && (inputsimstatus3.flags & 2) != 0) {
                            i16 = inputsimstatus3.matched_subscription_id;
                        }
                        n.O = i16;
                        n.P = i8;
                        n.v("login snapshot: ".concat(k3b.f(inputsimstatus)));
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
                    bundle.putString("ephone", "+" + an8.i(this.a.getText().toString(), false) + " " + an8.i(this.b.getText().toString(), false));
                } catch (Exception e3) {
                    rk4.g(e3, true);
                    bundle.putString("ephone", "+" + i8);
                }
                bundle.putString("phoneFormated", i8);
                c33 c33Var = this.J;
                if (c33Var != null) {
                    bundle.putString("country", c33Var.c);
                }
                this.Q = true;
                z63 z63Var = new z63((byte) 20, false);
                z63Var.d = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
                z63Var.b = this.J;
                z63Var.c = (List) this.M.get(this.a.getText().toString());
                i3 = ((e) this.m0).currentAccount;
                this.m0.R1(ConnectionsManager.getInstance(i3).sendRequest(tLMethod_auth_sendCode3, new kq0(this, bundle, i8, z63Var, tL_codeSettings, tLMethod_auth_sendCode3, (byte) 2), 27), true);
                return;
            }
            bv6.U1(this.f, false);
        }
    }

    @Override
    public final void j() {
        p();
        hl2 hl2Var = this.y;
        if (hl2Var != null) {
            hl2Var.c(this.m0.H, false);
        }
        cn.h3(new qu6(this, (byte) 0), bv6.G0);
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
        bv6 bv6Var = this.m0;
        Activity parentActivity = bv6Var.getParentActivity();
        if (!this.f0 && !this.Q && bv6Var.a == 0 && parentActivity != null && !parentActivity.isFinishing()) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v28.e().b(this, v28.r4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.e().n(this, v28.r4);
    }

    @Override
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (this.N) {
            this.N = false;
            return;
        }
        this.O = true;
        this.a.setText(((c33) this.K.get(i)).c);
        this.O = false;
    }

    public final void p() {
        boolean z;
        boolean z2;
        boolean z3;
        c33 c33Var;
        if (!this.c0 && this.m0.J == 0) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
                if (cn.P1()) {
                    if (this.m0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 26 && this.m0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") != 0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    bv6 bv6Var = this.m0;
                    if (bv6Var.x && (!z || !z2)) {
                        bv6Var.s.clear();
                        if (!z) {
                            this.m0.s.add("android.permission.READ_PHONE_STATE");
                        }
                        if (!z2 && i >= 26) {
                            this.m0.s.add("android.permission.READ_PHONE_NUMBERS");
                        }
                        if (!this.m0.s.isEmpty()) {
                            this.m0.h0 = true;
                            new ht6(this, new ArrayList(this.m0.s), (byte) 7).run();
                            return;
                        }
                        return;
                    }
                    this.c0 = true;
                    if (!bv6Var.y && z && z2) {
                        this.a.setAlpha(0.0f);
                        this.b.setAlpha(0.0f);
                        String i2 = an8.i(telephonyManager.getLine1Number(), false);
                        if (!TextUtils.isEmpty(i2)) {
                            int i3 = 4;
                            String str = null;
                            if (i2.length() > 4) {
                                while (true) {
                                    if (i3 >= 1) {
                                        String substring = i2.substring(0, i3);
                                        List list = (List) this.L.get(substring);
                                        if (list == null) {
                                            c33Var = null;
                                        } else if (list.size() > 1) {
                                            String string = cq7.g1().getString("phone_code_last_matched_" + substring, null);
                                            c33Var = (c33) list.get(list.size() - 1);
                                            if (string != null) {
                                                ArrayList arrayList = this.K;
                                                int size = arrayList.size();
                                                int i4 = 0;
                                                while (true) {
                                                    if (i4 >= size) {
                                                        break;
                                                    }
                                                    Object obj = arrayList.get(i4);
                                                    i4++;
                                                    c33 c33Var2 = (c33) obj;
                                                    if (Objects.equals(c33Var2.d, string)) {
                                                        c33Var = c33Var2;
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            c33Var = (c33) list.get(0);
                                        }
                                        if (c33Var != null) {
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
                                yu6 yu6Var = this.b;
                                yu6Var.setSelection(yu6Var.length());
                            }
                        }
                        if (this.b.length() > 0) {
                            AnimatorSet duration = new AnimatorSet().setDuration(300L);
                            yu6 yu6Var2 = this.a;
                            Property property = View.ALPHA;
                            duration.playTogether(ObjectAnimator.ofFloat(yu6Var2, property, 1.0f), ObjectAnimator.ofFloat(this.b, property, 1.0f));
                            duration.start();
                            this.R = true;
                            return;
                        }
                        this.a.setAlpha(1.0f);
                        this.b.setAlpha(1.0f);
                    }
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    public final void q() {
        String str;
        int i;
        String str2 = this.V;
        yu6 yu6Var = this.b;
        if (yu6Var.getText() == null) {
            str = "";
        } else {
            str = yu6Var.getText().toString().replace(" ", "");
        }
        HashMap hashMap = this.M;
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
            if (this.W != i) {
                String str5 = (String) ((List) hashMap.get(str2)).get(i);
                int selectionStart = yu6Var.getSelectionStart();
                int selectionEnd = yu6Var.getSelectionEnd();
                if (str5 != null) {
                    str3 = str5.replace('X', '0');
                }
                yu6Var.setHintText(str3);
                yu6Var.setSelection(Math.max(0, Math.min(yu6Var.length(), selectionStart)), Math.max(0, Math.min(yu6Var.length(), selectionEnd)));
                this.W = i;
            }
        } else if (this.W != -1) {
            int selectionStart2 = yu6Var.getSelectionStart();
            int selectionEnd2 = yu6Var.getSelectionEnd();
            yu6Var.setHintText((String) null);
            yu6Var.setSelection(selectionStart2, selectionEnd2);
            this.W = -1;
        }
    }

    public final void r() {
        String country;
        TLMethod_help_getCountriesList tLMethod_help_getCountriesList = new TLMethod_help_getCountriesList();
        if (uo6.D0().B != null) {
            country = uo6.D0().B.c();
        } else {
            country = Locale.getDefault().getCountry();
        }
        tLMethod_help_getCountriesList.lang_code = country;
        this.m0.getConnectionsManager().sendRequest(tLMethod_help_getCountriesList, new vu6(this, (byte) 0), 10);
    }

    public final void s() {
        int i;
        int i2;
        int i3;
        bv6 bv6Var = this.m0;
        if (bv6Var.J == 0 && !this.d0 && !this.f0 && !bv6Var.h0) {
            i = ((e) bv6Var).currentAccount;
            cq7 w1 = cq7.w1(i);
            if (!w1.I3) {
                if (!this.e0) {
                    this.e0 = true;
                    i2 = ((e) bv6Var).currentAccount;
                    v28.f(i2).a(this, v28.K2);
                    i3 = ((e) bv6Var).currentAccount;
                    ConnectionsManager.getInstance(i3).updateDcSettings();
                    return;
                }
                return;
            }
            this.d0 = true;
            boolean z = e41.j;
            if (z && w1.J3) {
                jq3 jq3Var = new jq3(this, (byte) 27);
                if (!z) {
                    jq3Var.a(Collections.EMPTY_LIST);
                    return;
                }
                vr4 vr4Var = zr4.a;
                if (vr4Var == null) {
                    Object b = fr4.c().b(vr4.class);
                    b.getClass();
                    vr4Var = (vr4) b;
                    zr4.a = vr4Var;
                }
                srd.b.a("Getting Verification Support Info for all SIM slots", new Object[0]);
                zrd zrdVar = new zrd(iq2.b(0, 1));
                nqd nqdVar = ((srd) vr4Var).a;
                hk0 hk0Var = nqd.l;
                Log.i(hk0Var.b, hk0Var.b("Requesting verification support info.", new Object[0]));
                z2c b2 = a3c.b();
                b2.c = new ng4[]{j5e.a};
                b2.a = new bfd(zrdVar, (byte) 11);
                b2.d = (char) 37303;
                Task e = nqdVar.e(0, b2.a());
                e.getClass();
                Task continueWithTask = e.continueWithTask(new Object());
                continueWithTask.getClass();
                continueWithTask.addOnSuccessListener(new oc((byte) 0), new wr4(jq3Var)).addOnFailureListener(new oc((byte) 0), new wr4(jq3Var));
                return;
            }
            t(false);
        }
    }

    public final void t(final boolean z) {
        boolean z2;
        final int i;
        bl7 bl7Var;
        bv6 bv6Var = this.m0;
        if (bv6Var.J == 0 && Build.VERSION.SDK_INT >= 28 && (z2 = e41.i) && !this.k0) {
            if (z || !this.j0) {
                this.k0 = true;
                this.j0 = true;
                final Context context = getContext();
                i = ((e) bv6Var).currentAccount;
                final uu6 uu6Var = new uu6(this, (byte) 0);
                if (!z2) {
                    bl7Var = null;
                } else {
                    context.getClass();
                    final h73 h73Var = new h73(context, (byte) 0);
                    final boolean[] zArr = new boolean[1];
                    TLMethod_auth_initPasskeyLogin tLMethod_auth_initPasskeyLogin = new TLMethod_auth_initPasskeyLogin();
                    tLMethod_auth_initPasskeyLogin.api_id = e41.d;
                    tLMethod_auth_initPasskeyLogin.api_hash = e41.e;
                    final Runnable[] runnableArr = {new wx2(i, ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod_auth_initPasskeyLogin, new oc((byte) 0), new vwc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            kf8.b(zArr, uu6Var, z, h73Var, context, i, runnableArr, (TL_account.passkeyLoginOptions) obj, (TLRPC.TL_error) obj2);
                        }
                    }, 8), (byte) 6)};
                    bl7Var = new bl7(zArr, runnableArr, (byte) 2);
                }
                this.l0 = bl7Var;
            }
        }
    }

    public final void u(String str, c33 c33Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = uo6.E0(c33Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new b33((byte) 4), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) c33Var.a);
        setCountryButtonText(s24.m(spannableStringBuilder, this.d.getCurrentView().getPaint().getFontMetricsInt(), false, null, 0));
        this.V = str;
        this.W = -1;
        q();
    }

    @Override
    public final void updateColors() {
        this.c.setTextColor(d7c.v0(null, d7c.A6, false));
        int v0 = d7c.v0(null, d7c.x6, false);
        tj6 tj6Var = this.n;
        tj6Var.setTextColor(v0);
        tj6Var.setLinkTextColor(d7c.v0(null, d7c.Rc, false));
        int i = 0;
        while (true) {
            a6c a6cVar = this.d;
            if (i >= a6cVar.getChildCount()) {
                break;
            }
            TextView textView = (TextView) a6cVar.getChildAt(i);
            textView.setTextColor(d7c.v0(null, d7c.A6, false));
            textView.setHintTextColor(d7c.v0(null, d7c.B6, false));
            i++;
        }
        int i2 = d7c.B6;
        int v02 = d7c.v0(null, i2, false);
        int i3 = this.w;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        ImageView imageView = this.s;
        bv6.B1(imageView, v02, i3, mode);
        this.w = v02;
        int themedColor = this.m0.getThemedColor(d7c.c6);
        bv6.C1(imageView, themedColor, this.x);
        this.x = themedColor;
        int i4 = d7c.A6;
        this.h.setTextColor(d7c.v0(null, i4, false));
        int v03 = d7c.v0(null, i4, false);
        yu6 yu6Var = this.a;
        yu6Var.setTextColor(v03);
        int i5 = d7c.f6;
        yu6Var.setCursorColor(d7c.v0(null, i5, false));
        this.r.setBackgroundColor(d7c.v0(null, d7c.e6, false));
        int v04 = d7c.v0(null, i4, false);
        yu6 yu6Var2 = this.b;
        yu6Var2.setTextColor(v04);
        yu6Var2.setHintTextColor(d7c.v0(null, i2, false));
        yu6Var2.setCursorColor(d7c.v0(null, i5, false));
        hl2 hl2Var = this.y;
        if (hl2Var != null) {
            int i6 = d7c.S6;
            int i7 = d7c.Q6;
            int i8 = d7c.R6;
            CheckBoxSquare checkBoxSquare = hl2Var.n;
            if (checkBoxSquare != null) {
                checkBoxSquare.s = i6;
                checkBoxSquare.w = i7;
                checkBoxSquare.x = i8;
                checkBoxSquare.invalidate();
            }
            hl2Var.g();
        }
        hl2 hl2Var2 = this.H;
        if (hl2Var2 != null) {
            int i9 = d7c.S6;
            int i10 = d7c.Q6;
            int i11 = d7c.R6;
            CheckBoxSquare checkBoxSquare2 = hl2Var2.n;
            if (checkBoxSquare2 != null) {
                checkBoxSquare2.s = i9;
                checkBoxSquare2.w = i10;
                checkBoxSquare2.x = i11;
                checkBoxSquare2.invalidate();
            }
            hl2Var2.g();
        }
        this.f.f();
        this.e.f();
    }

    @Override
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
