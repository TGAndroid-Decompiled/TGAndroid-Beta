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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxSquare;
import org.telegram.ui.LaunchActivity;
public final class hm6 extends qua implements AdapterView.OnItemSelectedListener, ut7 {
    public final ni2 E;
    public byte F;
    public i03 G;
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
    public boolean U;
    public boolean V;
    public boolean W;
    public final em6 a;
    public boolean a0;
    public final em6 b;
    public CancellationTokenSource b0;
    public final TextView c;
    public wd c0;
    public final oub d;
    public wd d0;
    public final x08 e;
    public boolean e0;
    public final x08 f;
    public boolean f0;
    public tc7 g0;
    public final TextView h;
    public final im6 h0;
    public final db6 n;
    public final View r;
    public final ImageView s;
    public int w;
    public int x;
    public final ni2 y;

    public hm6(im6 im6Var, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        this.h0 = im6Var;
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
        this.e0 = false;
        this.f0 = false;
        setOrientation(1);
        setGravity(17);
        TextView textView = new TextView(context);
        this.c = textView;
        gu2.s(textView, 1, 18.0f);
        if (im6Var.G == 2) {
            i = 2131752512;
        } else {
            i = 2131742306;
        }
        textView.setText(fg6.M0(i, null));
        textView.setGravity(17);
        textView.setLineSpacing(ul.M(2.0f), 1.0f);
        addView(textView, n0f.d(-1, -2.0f, 1, 32.0f, 0.0f, 32.0f, 0.0f));
        textView.setOnClickListener(new hy5(this, context, (byte) 11));
        db6 db6Var = new db6(context, null);
        this.n = db6Var;
        if (im6Var.G == 2) {
            i2 = 2131752513;
        } else {
            i2 = 2131744506;
        }
        db6Var.setText(fg6.M0(i2, null));
        db6Var.setTextSize(1, 14.0f);
        db6Var.setGravity(17);
        db6Var.setLineSpacing(ul.M(2.0f), 1.0f);
        addView(db6Var, n0f.t(-1, -2, 1, 32, 8, 32, 0));
        ?? viewSwitcher = new ViewSwitcher(context);
        this.d = viewSwitcher;
        viewSwitcher.setFactory(new sm3(context, (byte) 1));
        Animation loadAnimation = AnimationUtils.loadAnimation(context, 2130772019);
        loadAnimation.setInterpolator(lv3.e);
        viewSwitcher.setInAnimation(loadAnimation);
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setImageResource(2131232197);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.addView((View) viewSwitcher, n0f.m(1.0f, 0, -2, 0, 0, 0));
        linearLayout.addView(imageView, n0f.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
        x08 x08Var = new x08(context, null);
        this.e = x08Var;
        x08Var.setText(fg6.M0(2131751712, null));
        x08Var.addView(linearLayout, n0f.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        x08Var.setForceUseCenter(true);
        x08Var.setFocusable(true);
        x08Var.setContentDescription(fg6.M0(2131751712, null));
        x08Var.setOnFocusChangeListener(new xt0(this, (byte) 13));
        addView(x08Var, n0f.k(16.0f, 24.0f, 16.0f, 14.0f, -1, 58));
        x08Var.setOnClickListener(new View.OnClickListener(this) {
            public final hm6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                h41 h41Var;
                String str;
                int i5;
                int i6;
                byte b = r2;
                hm6 hm6Var = this.b;
                switch (b) {
                    case 0:
                        im6 im6Var2 = hm6Var.h0;
                        if (im6Var2.getParentActivity() != null) {
                            boolean z = !im6Var2.E;
                            im6Var2.E = z;
                            ((ni2) view).c(z, true);
                            boolean z2 = im6Var2.E;
                            p66 p66Var = im6Var2.a0;
                            if (z2) {
                                h41Var = new h41(p66Var, null);
                                str = "SyncContactsOn";
                                i5 = 2131743885;
                                i6 = 2131623992;
                            } else {
                                h41Var = new h41(p66Var, null);
                                str = "SyncContactsOff";
                                i5 = 2131743886;
                                i6 = 2131623991;
                            }
                            gu2.u(str, i5, h41Var, i6, 36);
                            return;
                        }
                        return;
                    case 1:
                        im6 im6Var3 = hm6Var.h0;
                        if (im6Var3.getParentActivity() != null) {
                            boolean z3 = !im6Var3.F;
                            im6Var3.F = z3;
                            ((ni2) view).c(z3, true);
                            if (im6Var3.getConnectionsManager().isTestBackend() != im6Var3.F) {
                                im6Var3.getConnectionsManager().switchBackend(false);
                            }
                            hm6Var.r();
                            return;
                        }
                        return;
                    default:
                        m03 m03Var = new m03(hm6Var.H, true);
                        m03Var.r = new cm6(hm6Var);
                        hm6Var.h0.presentFragment(m03Var);
                        return;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        x08 x08Var2 = new x08(context, null);
        this.f = x08Var2;
        x08Var2.addView(linearLayout2, n0f.d(-1, -2.0f, 16, 16.0f, 8.0f, 16.0f, 8.0f));
        x08Var2.setText(fg6.M0(2131746965, null));
        addView(x08Var2, n0f.k(16.0f, 8.0f, 16.0f, 8.0f, -1, 58));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setText("+");
        textView2.setTextSize(1, 16.0f);
        textView2.setFocusable(false);
        linearLayout2.addView(textView2, n0f.o(-2, -2));
        em6 em6Var = new em6(this, context, (byte) 0);
        this.a = em6Var;
        em6Var.setInputType(3);
        em6Var.setCursorSize(ul.M(20.0f));
        em6Var.setCursorWidth(1.5f);
        em6Var.setPadding(ul.M(10.0f), 0, 0, 0);
        em6Var.setTextSize(1, 16.0f);
        em6Var.setMaxLines(1);
        em6Var.setGravity(19);
        em6Var.setImeOptions(268435461);
        em6Var.setBackground(null);
        em6Var.setShowSoftInputOnFocus(ul.C1());
        em6Var.setContentDescription(fg6.M0(2131748484, null));
        linearLayout2.addView(em6Var, n0f.k(-9.0f, 0.0f, 0.0f, 0.0f, 55, 36));
        em6Var.addTextChangedListener(new fm6(this, (byte) 0));
        em6Var.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final hm6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i5, KeyEvent keyEvent) {
                byte b = r2;
                hm6 hm6Var = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 5) {
                            return false;
                        }
                        wl6 wl6Var = hm6Var.h0.c0;
                        if (wl6Var != null) {
                            wl6Var.h.callOnClick();
                        } else {
                            hm6Var.h(null);
                        }
                        return true;
                    default:
                        em6 em6Var2 = hm6Var.b;
                        if (i5 != 5) {
                            return false;
                        }
                        em6Var2.requestFocus();
                        em6Var2.setSelection(em6Var2.length());
                        return true;
                }
            }
        });
        View view = new View(context);
        this.r = view;
        LinearLayout.LayoutParams k = n0f.k(4.0f, 8.0f, 12.0f, 8.0f, 0, -1);
        k.width = Math.max(2, ul.M(0.5f));
        linearLayout2.addView(view, k);
        em6 em6Var2 = new em6(this, context, (byte) 1);
        this.b = em6Var2;
        em6Var2.setInputType(3);
        em6Var2.setPadding(0, 0, 0, 0);
        em6Var2.setCursorSize(ul.M(20.0f));
        em6Var2.setCursorWidth(1.5f);
        em6Var2.setTextSize(1, 16.0f);
        em6Var2.setMaxLines(1);
        em6Var2.setGravity(19);
        em6Var2.setImeOptions(268435461);
        em6Var2.setBackground(null);
        em6Var2.setShowSoftInputOnFocus(ul.C1());
        em6Var2.setContentDescription(fg6.M0(2131746965, null));
        linearLayout2.addView(em6Var2, n0f.c(36.0f, -1));
        em6Var2.addTextChangedListener(new ul2(this, (byte) 1));
        em6Var2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final hm6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i5, KeyEvent keyEvent) {
                byte b = r2;
                hm6 hm6Var = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 5) {
                            return false;
                        }
                        wl6 wl6Var = hm6Var.h0.c0;
                        if (wl6Var != null) {
                            wl6Var.h.callOnClick();
                        } else {
                            hm6Var.h(null);
                        }
                        return true;
                    default:
                        em6 em6Var22 = hm6Var.b;
                        if (i5 != 5) {
                            return false;
                        }
                        em6Var22.requestFocus();
                        em6Var22.setSelection(em6Var22.length());
                        return true;
                }
            }
        });
        int i5 = 56;
        if (im6Var.y && im6Var.G == 0) {
            ni2 ni2Var = new ni2(context, 2);
            this.y = ni2Var;
            ni2Var.e(fg6.M0(2131743893, "SyncContacts"), "", im6Var.E, false, false);
            if (fg6.a0 && ul.O1()) {
                i4 = 56;
            } else {
                i4 = 0;
            }
            addView(ni2Var, n0f.t(-2, -1, 51, 16, 0, 16 + i4, 0));
            ni2Var.setOnClickListener(new View.OnClickListener(this) {
                public final hm6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    h41 h41Var;
                    String str;
                    int i52;
                    int i6;
                    byte b = r2;
                    hm6 hm6Var = this.b;
                    switch (b) {
                        case 0:
                            im6 im6Var2 = hm6Var.h0;
                            if (im6Var2.getParentActivity() != null) {
                                boolean z = !im6Var2.E;
                                im6Var2.E = z;
                                ((ni2) view2).c(z, true);
                                boolean z2 = im6Var2.E;
                                p66 p66Var = im6Var2.a0;
                                if (z2) {
                                    h41Var = new h41(p66Var, null);
                                    str = "SyncContactsOn";
                                    i52 = 2131743885;
                                    i6 = 2131623992;
                                } else {
                                    h41Var = new h41(p66Var, null);
                                    str = "SyncContactsOff";
                                    i52 = 2131743886;
                                    i6 = 2131623991;
                                }
                                gu2.u(str, i52, h41Var, i6, 36);
                                return;
                            }
                            return;
                        case 1:
                            im6 im6Var3 = hm6Var.h0;
                            if (im6Var3.getParentActivity() != null) {
                                boolean z3 = !im6Var3.F;
                                im6Var3.F = z3;
                                ((ni2) view2).c(z3, true);
                                if (im6Var3.getConnectionsManager().isTestBackend() != im6Var3.F) {
                                    im6Var3.getConnectionsManager().switchBackend(false);
                                }
                                hm6Var.r();
                                return;
                            }
                            return;
                        default:
                            m03 m03Var = new m03(hm6Var.H, true);
                            m03Var.r = new cm6(hm6Var);
                            hm6Var.h0.presentFragment(m03Var);
                            return;
                    }
                }
            });
            i3 = 48;
        } else {
            i3 = 72;
        }
        boolean z = j21.a;
        if (im6Var.G == 0) {
            ni2 ni2Var2 = new ni2(context, 2);
            this.E = ni2Var2;
            String M0 = fg6.M0(2131751564, null);
            boolean isTestBackend = im6Var.getConnectionsManager().isTestBackend();
            im6Var.F = isTestBackend;
            ni2Var2.e(M0, "", isTestBackend, false, false);
            addView(ni2Var2, n0f.t(-2, -1, 51, 16, 0, 16 + ((fg6.a0 && ul.O1()) ? i5 : 0), 0));
            i3 -= 24;
            ni2Var2.setOnClickListener(new View.OnClickListener(this) {
                public final hm6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    h41 h41Var;
                    String str;
                    int i52;
                    int i6;
                    byte b = r2;
                    hm6 hm6Var = this.b;
                    switch (b) {
                        case 0:
                            im6 im6Var2 = hm6Var.h0;
                            if (im6Var2.getParentActivity() != null) {
                                boolean z2 = !im6Var2.E;
                                im6Var2.E = z2;
                                ((ni2) view2).c(z2, true);
                                boolean z22 = im6Var2.E;
                                p66 p66Var = im6Var2.a0;
                                if (z22) {
                                    h41Var = new h41(p66Var, null);
                                    str = "SyncContactsOn";
                                    i52 = 2131743885;
                                    i6 = 2131623992;
                                } else {
                                    h41Var = new h41(p66Var, null);
                                    str = "SyncContactsOff";
                                    i52 = 2131743886;
                                    i6 = 2131623991;
                                }
                                gu2.u(str, i52, h41Var, i6, 36);
                                return;
                            }
                            return;
                        case 1:
                            im6 im6Var3 = hm6Var.h0;
                            if (im6Var3.getParentActivity() != null) {
                                boolean z3 = !im6Var3.F;
                                im6Var3.F = z3;
                                ((ni2) view2).c(z3, true);
                                if (im6Var3.getConnectionsManager().isTestBackend() != im6Var3.F) {
                                    im6Var3.getConnectionsManager().switchBackend(false);
                                }
                                hm6Var.r();
                                return;
                            }
                            return;
                        default:
                            m03 m03Var = new m03(hm6Var.H, true);
                            m03Var.r = new cm6(hm6Var);
                            hm6Var.h0.presentFragment(m03Var);
                            return;
                    }
                }
            });
        }
        if (i3 > 0 && !ul.O1()) {
            View space = new Space(context);
            space.setMinimumHeight(ul.M(i3));
            addView(space, n0f.o(-2, -2));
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
                    String i0 = fg6.i0(2131750474, obj.d);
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
            if4.g(e, true);
        }
        Collections.sort(this.H, Comparator$CC.comparing(new c10((byte) 10)));
        try {
            TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
        } catch (Exception e2) {
            if4.g(e2, true);
        }
        ConnectionsManager.getInstance(im6Var.getAccountInstance().a).sendRequest(new TLRPC.TL_help_getNearestDc(), new vy3(this, hashMap, (byte) 22), 10);
        if (this.a.length() == 0) {
            setCountryButtonText(null);
            this.b.setHintText((String) null);
            this.F = (byte) 1;
        }
        if (this.a.length() != 0) {
            this.b.requestFocus();
            em6 em6Var3 = this.b;
            em6Var3.setSelection(em6Var3.length());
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
        loadAnimation.setInterpolator(lv3.e);
        this.d.setOutAnimation(loadAnimation);
        CharSequence text = this.d.getCurrentView().getText();
        oub oubVar = this.d;
        if ((!TextUtils.isEmpty(charSequence) || !TextUtils.isEmpty(text)) && !Objects.equals(text, charSequence)) {
            z = true;
        } else {
            z = false;
        }
        oubVar.a(charSequence, z, false);
        x08 x08Var = this.e;
        if (charSequence != null) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        x08Var.b(f, f, true);
    }

    @Override
    public final boolean a() {
        return true;
    }

    @Override
    public final void d() {
        this.N = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        if (i == yt7.n4) {
            this.d.getCurrentView().invalidate();
            return;
        }
        int i5 = yt7.K2;
        if (i == i5) {
            im6 im6Var = this.h0;
            i3 = ((e) im6Var).currentAccount;
            if (i2 == i3 && this.W) {
                this.W = false;
                i4 = ((e) im6Var).currentAccount;
                yt7.f(i4).n(this, i5);
                if (o()) {
                    s();
                }
            }
        }
    }

    @Override
    public final void f() {
        int i;
        tc7 tc7Var = this.g0;
        if (tc7Var != null) {
            tc7Var.run();
            this.g0 = null;
        }
        this.a0 = true;
        if (this.W) {
            this.W = false;
            i = ((e) this.h0).currentAccount;
            yt7.f(i).n(this, yt7.K2);
        }
        CancellationTokenSource cancellationTokenSource = this.b0;
        if (cancellationTokenSource != null) {
            cancellationTokenSource.cancel();
            this.b0 = null;
        }
        wd wdVar = this.c0;
        if (wdVar != null) {
            wdVar.dismiss();
            this.c0 = null;
        }
        wd wdVar2 = this.d0;
        if (wdVar2 != null) {
            wdVar2.dismiss();
            this.d0 = null;
        }
    }

    @Override
    public String getHeaderName() {
        return fg6.M0(2131742296, "YourPhone");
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
        TLRPC.TL_auth_sendCode tL_auth_sendCode;
        int i2;
        boolean z8;
        if (this.h0.getParentActivity() != null && !this.N && !this.h0.r0) {
            boolean z9 = j21.a;
            if4.b("sim status = " + ((TelephonyManager) a.b.getSystemService("phone")).getSimState());
            if (this.a.length() != 0 && this.b.length() != 0) {
                String str2 = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
                if (!this.O) {
                    Point point = ul.q;
                    if (point.x > point.y && !this.h0.s1() && this.h0.T.J() > ul.M(20.0f)) {
                        im6 im6Var = this.h0;
                        im6Var.U = new xl6(this, (byte) 1);
                        ul.v1(im6Var.fragmentView);
                        return;
                    }
                    im6 im6Var2 = this.h0;
                    Context context = this.h0.fragmentView.getContext();
                    im6 im6Var3 = this.h0;
                    im6Var2.c0 = new wl6(context, (ViewGroup) im6Var3.fragmentView, im6Var3.O, str2, new ad3(this, (byte) 19));
                    wl6 wl6Var = this.h0.c0;
                    wl6Var.getClass();
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
                    duration.addListener(new vl6(wl6Var, (byte) 0));
                    duration.addUpdateListener(new sl6(wl6Var, (byte) 1));
                    duration.setInterpolator(n63.f);
                    duration.start();
                    return;
                }
                this.O = false;
                wl6 wl6Var2 = this.h0.c0;
                if (wl6Var2 != null) {
                    int i3 = wl6.G;
                    wl6Var2.a();
                }
                boolean N1 = ul.N1();
                if (N1) {
                    if (this.h0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (this.h0.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    int i4 = Build.VERSION.SDK_INT;
                    if (i4 >= 28 && this.h0.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") != 0) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    if (i4 >= 26 && this.h0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") != 0) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    im6 im6Var4 = this.h0;
                    z = N1;
                    if (im6Var4.w) {
                        im6Var4.r.clear();
                        if (!z3) {
                            this.h0.r.add("android.permission.READ_PHONE_STATE");
                        }
                        if (!z4) {
                            this.h0.r.add("android.permission.CALL_PHONE");
                        }
                        if (!z5) {
                            this.h0.r.add("android.permission.READ_CALL_LOG");
                        }
                        if (!z8 && i4 >= 26) {
                            this.h0.r.add("android.permission.READ_PHONE_NUMBERS");
                        }
                        if (!this.h0.r.isEmpty()) {
                            SharedPreferences e1 = qh7.e1();
                            if (!e1.getBoolean("firstlogin", true) && !this.h0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !this.h0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                                try {
                                    this.h0.getParentActivity().requestPermissions((String[]) this.h0.r.toArray(new String[0]), 6);
                                    return;
                                } catch (Exception e) {
                                    if4.g(e, true);
                                    return;
                                }
                            }
                            e1.edit().putBoolean("firstlogin", false).commit();
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.h0.getParentActivity());
                            alertDialog$Builder.j(fg6.M0(2131751729, "Continue"), null);
                            int i5 = 2131623958;
                            if (!z3 && (!z4 || !z5)) {
                                alertDialog$Builder.a.U = fg6.M0(2131754259, "AllowReadCallAndLog");
                            } else if (z4 && z5) {
                                alertDialog$Builder.a.U = fg6.M0(2131754260, "AllowReadCall");
                                i5 = 2131624068;
                            } else {
                                alertDialog$Builder.a.U = fg6.M0(2131754258, "AllowReadCallLog");
                            }
                            int i6 = svb.L5;
                            alertDialog$Builder.l(i5, 46, svb.x0(null, i6, false), null);
                            alertDialog$Builder.m(i6, null);
                            im6 im6Var5 = this.h0;
                            im6Var5.h = im6Var5.showDialog(alertDialog$Builder.a);
                            this.O = true;
                            return;
                        }
                    }
                    z2 = true;
                } else {
                    z = N1;
                    z2 = true;
                    z3 = true;
                    z4 = true;
                    z5 = true;
                }
                if (this.F == z2) {
                    this.h0.z1(fg6.M0(2131745743, null), fg6.M0(2131752092, "ChooseCountry"));
                    this.h0.y1(false, z2);
                    return;
                }
                String str3 = "";
                String i7 = ud8.i("" + ((Object) this.a.getText()) + ((Object) this.b.getText()), false);
                im6 im6Var6 = this.h0;
                if (im6Var6.G == 0 && (im6Var6.getParentActivity() instanceof LaunchActivity)) {
                    for (int i8 = 0; i8 < 4; i8++) {
                        uic h = uic.h(i8);
                        if (h.o() && PhoneNumberUtils.compare(i7, h.f().phone)) {
                            boolean isTestBackend = ConnectionsManager.getInstance(i8).isTestBackend();
                            im6 im6Var7 = this.h0;
                            if (isTestBackend == im6Var7.F) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(im6Var7.getParentActivity());
                                alertDialog$Builder2.a.S = fg6.M0(2131689472, null);
                                alertDialog$Builder2.a.U = fg6.M0(2131754704, "AccountAlreadyLoggedIn");
                                alertDialog$Builder2.j(fg6.M0(2131754689, "AccountSwitch"), new kh(this, i8, (byte) 13));
                                alertDialog$Builder2.g(fg6.M0(2131747506, "OK"), null);
                                this.h0.showDialog(alertDialog$Builder2.a);
                                this.h0.y1(false, true);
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
                if (this.h0.m0 || TextUtils.isEmpty(j21.f)) {
                    tL_codeSettings.allow_firebase = false;
                }
                ArrayList b = t50.b();
                if (b != null) {
                    for (int i9 = 0; i9 < b.size(); i9++) {
                        if (((TLRPC.TL_auth_authorization) b.get(i9)).future_auth_token != null) {
                            if (tL_codeSettings.logout_tokens == null) {
                                tL_codeSettings.logout_tokens = new ArrayList<>();
                            }
                            boolean z10 = j21.a;
                            if4.b("login token to check ".concat(new String(((TLRPC.TL_auth_authorization) b.get(i9)).future_auth_token, StandardCharsets.UTF_8)));
                            tL_codeSettings.logout_tokens.add(((TLRPC.TL_auth_authorization) b.get(i9)).future_auth_token);
                            if (tL_codeSettings.logout_tokens.size() >= 20) {
                                break;
                            }
                        }
                    }
                }
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("saved_tokens", 0);
                int i10 = sharedPreferences.getInt("count", 0);
                if (i10 != 0) {
                    arrayList = new ArrayList();
                    int i11 = 0;
                    while (i11 < i10) {
                        SharedPreferences sharedPreferences2 = sharedPreferences;
                        SerializedData serializedData = new SerializedData(Utilities.v(sharedPreferences.getString("log_out_token_" + i11, str3)));
                        String str4 = str3;
                        TLRPC.TL_auth_loggedOut TLdeserialize = TLRPC.TL_auth_loggedOut.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                        if (TLdeserialize != null) {
                            arrayList.add(TLdeserialize);
                        }
                        i11++;
                        sharedPreferences = sharedPreferences2;
                        str3 = str4;
                    }
                }
                if (arrayList != null) {
                    for (int i12 = 0; i12 < arrayList.size(); i12++) {
                        ArrayList<byte[]> arrayList2 = tL_codeSettings.logout_tokens;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList<>();
                            tL_codeSettings.logout_tokens = arrayList2;
                        }
                        arrayList2.add(((TLRPC.TL_auth_loggedOut) arrayList.get(i12)).future_auth_token);
                        if (tL_codeSettings.logout_tokens.size() >= 20) {
                            break;
                        }
                    }
                    SharedPreferences sharedPreferences3 = a.b.getSharedPreferences("saved_tokens", 0);
                    ArrayList arrayList3 = new ArrayList();
                    sharedPreferences3.edit().clear().apply();
                    System.currentTimeMillis();
                    for (int i13 = 0; i13 < Math.min(20, arrayList.size()); i13++) {
                        arrayList3.add((TLRPC.TL_auth_loggedOut) arrayList.get(i13));
                    }
                    if (arrayList3.size() > 0) {
                        SharedPreferences.Editor edit = sharedPreferences3.edit();
                        edit.putInt("count", arrayList3.size());
                        for (int i14 = 0; i14 < arrayList3.size(); i14++) {
                            SerializedData serializedData2 = new SerializedData(((TLRPC.TL_auth_loggedOut) arrayList3.get(i14)).getObjectSize());
                            ((TLRPC.TL_auth_loggedOut) arrayList3.get(i14)).serializeToStream(serializedData2);
                            edit.putString("log_out_token_" + i14, Utilities.f(serializedData2.toByteArray()));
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
                        HashSet r1 = this.h0.r1();
                        if (!r1.isEmpty()) {
                            tL_codeSettings.unknown_number = false;
                            tL_codeSettings.current_number = Collection.EL.stream(r1).anyMatch(new x36(i7, (byte) 1));
                        } else {
                            tL_codeSettings.unknown_number = true;
                            if (uic.c() > 0) {
                                tL_codeSettings.allow_flashcall = false;
                            } else {
                                tL_codeSettings.current_number = false;
                            }
                        }
                    } catch (Exception e2) {
                        tL_codeSettings.unknown_number = true;
                        if4.g(e2, true);
                    }
                }
                im6 im6Var8 = this.h0;
                if (im6Var8.G != 2) {
                    i = ((e) im6Var8).currentAccount;
                    ConnectionsManager.getInstance(i).cleanup(false);
                    TLRPC.TL_auth_sendCode tL_auth_sendCode2 = new TLRPC.TL_auth_sendCode();
                    tL_auth_sendCode2.api_hash = j21.e;
                    tL_auth_sendCode2.api_id = j21.d;
                    tL_auth_sendCode2.phone_number = i7;
                    tL_auth_sendCode2.settings = tL_codeSettings;
                    tL_auth_sendCode = tL_auth_sendCode2;
                } else {
                    TL_account.sendChangePhoneCode sendchangephonecode = new TL_account.sendChangePhoneCode();
                    sendchangephonecode.phone_number = i7;
                    sendchangephonecode.settings = tL_codeSettings;
                    tL_auth_sendCode = sendchangephonecode;
                }
                TLRPC.TL_auth_sendCode tL_auth_sendCode3 = tL_auth_sendCode;
                Bundle bundle = new Bundle();
                bundle.putString("phone", "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText()));
                try {
                    bundle.putString("ephone", "+" + ud8.i(this.a.getText().toString(), false) + " " + ud8.i(this.b.getText().toString(), false));
                } catch (Exception e3) {
                    if4.g(e3, true);
                    bundle.putString("ephone", "+" + i7);
                }
                bundle.putString("phoneFormated", i7);
                i03 i03Var = this.G;
                if (i03Var != null) {
                    bundle.putString("country", i03Var.c);
                }
                this.N = true;
                uo3 uo3Var = new uo3((byte) 15, false);
                uo3Var.c = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
                uo3Var.b = this.G;
                uo3Var.d = (List) this.J.get(this.a.getText().toString());
                i2 = ((e) this.h0).currentAccount;
                this.h0.B1(ConnectionsManager.getInstance(i2).sendRequest(tL_auth_sendCode3, new lo0(this, bundle, i7, uo3Var, tL_auth_sendCode3, (byte) 8), 27), true);
                return;
            }
            im6.E1(this.f, false);
        }
    }

    @Override
    public final void j() {
        p();
        ni2 ni2Var = this.y;
        if (ni2Var != null) {
            ni2Var.c(this.h0.E, false);
        }
        ul.f3(new xl6(this, (byte) 0), im6.A0);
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
        im6 im6Var = this.h0;
        Activity parentActivity = im6Var.getParentActivity();
        if (!this.a0 && !this.N && im6Var.a == 0 && parentActivity != null && !parentActivity.isFinishing()) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yt7.e().b(this, yt7.n4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.e().n(this, yt7.n4);
    }

    @Override
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (this.K) {
            this.K = false;
            return;
        }
        this.L = true;
        this.a.setText(((i03) this.H.get(i)).c);
        this.L = false;
    }

    public final void p() {
        boolean z;
        boolean z2;
        boolean z3;
        i03 i03Var;
        if (!this.U && this.h0.G == 0) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
                if (ul.N1()) {
                    if (this.h0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 26 && this.h0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") != 0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    im6 im6Var = this.h0;
                    if (im6Var.x && (!z || !z2)) {
                        im6Var.s.clear();
                        if (!z) {
                            this.h0.s.add("android.permission.READ_PHONE_STATE");
                        }
                        if (!z2 && i >= 26) {
                            this.h0.s.add("android.permission.READ_PHONE_NUMBERS");
                        }
                        if (!this.h0.s.isEmpty()) {
                            new j86(this, new ArrayList(this.h0.s), (byte) 25).run();
                            return;
                        }
                        return;
                    }
                    this.U = true;
                    if (!im6Var.y && z && z2) {
                        this.a.setAlpha(0.0f);
                        this.b.setAlpha(0.0f);
                        String i2 = ud8.i(telephonyManager.getLine1Number(), false);
                        if (!TextUtils.isEmpty(i2)) {
                            int i3 = 4;
                            String str = null;
                            if (i2.length() > 4) {
                                while (true) {
                                    if (i3 >= 1) {
                                        String substring = i2.substring(0, i3);
                                        List list = (List) this.I.get(substring);
                                        if (list == null) {
                                            i03Var = null;
                                        } else if (list.size() > 1) {
                                            String string = qh7.e1().getString("phone_code_last_matched_" + substring, null);
                                            i03Var = (i03) list.get(list.size() - 1);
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
                                                    i03 i03Var2 = (i03) obj;
                                                    if (Objects.equals(i03Var2.d, string)) {
                                                        i03Var = i03Var2;
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            i03Var = (i03) list.get(0);
                                        }
                                        if (i03Var != null) {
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
                                em6 em6Var = this.b;
                                em6Var.setSelection(em6Var.length());
                            }
                        }
                        if (this.b.length() > 0) {
                            AnimatorSet duration = new AnimatorSet().setDuration(300L);
                            em6 em6Var2 = this.a;
                            Property property = View.ALPHA;
                            duration.playTogether(ObjectAnimator.ofFloat(em6Var2, property, 1.0f), ObjectAnimator.ofFloat(this.b, property, 1.0f));
                            duration.start();
                            this.O = true;
                            return;
                        }
                        this.a.setAlpha(1.0f);
                        this.b.setAlpha(1.0f);
                    }
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }

    public final void q() {
        String str;
        int i;
        String str2 = this.S;
        em6 em6Var = this.b;
        if (em6Var.getText() == null) {
            str = "";
        } else {
            str = em6Var.getText().toString().replace(" ", "");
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
                int selectionStart = em6Var.getSelectionStart();
                int selectionEnd = em6Var.getSelectionEnd();
                if (str5 != null) {
                    str3 = str5.replace('X', '0');
                }
                em6Var.setHintText(str3);
                em6Var.setSelection(Math.max(0, Math.min(em6Var.length(), selectionStart)), Math.max(0, Math.min(em6Var.length(), selectionEnd)));
                this.T = i;
            }
        } else if (this.T != -1) {
            int selectionStart2 = em6Var.getSelectionStart();
            int selectionEnd2 = em6Var.getSelectionEnd();
            em6Var.setHintText((String) null);
            em6Var.setSelection(selectionStart2, selectionEnd2);
            this.T = -1;
        }
    }

    public final void r() {
        String country;
        TLRPC.TL_help_getCountriesList tL_help_getCountriesList = new TLRPC.TL_help_getCountriesList();
        if (fg6.D0().B != null) {
            country = fg6.D0().B.c();
        } else {
            country = Locale.getDefault().getCountry();
        }
        tL_help_getCountriesList.lang_code = country;
        this.h0.getConnectionsManager().sendRequest(tL_help_getCountriesList, new bm6(this, (byte) 0), 10);
    }

    public final void s() {
        int i;
        int i2;
        int i3;
        im6 im6Var = this.h0;
        if (im6Var.G == 0 && !this.V && !this.a0) {
            i = ((e) im6Var).currentAccount;
            qh7 s1 = qh7.s1(i);
            if (!s1.F3) {
                if (!this.W) {
                    this.W = true;
                    i2 = ((e) im6Var).currentAccount;
                    yt7.f(i2).a(this, yt7.K2);
                    i3 = ((e) im6Var).currentAccount;
                    ConnectionsManager.getInstance(i3).updateDcSettings();
                    return;
                }
                return;
            }
            this.V = true;
            boolean z = j21.j;
            if (z && s1.G3) {
                cm3 cm3Var = new cm3(this, (byte) 25);
                if (!z) {
                    cm3Var.a(Collections.EMPTY_LIST);
                    return;
                }
                em4 em4Var = im4.a;
                if (em4Var == null) {
                    Object b = ol4.c().b(em4.class);
                    b.getClass();
                    em4Var = (em4) b;
                    im4.a = em4Var;
                }
                kdd.b.a("Getting Verification Support Info for all SIM slots", new Object[0]);
                rdd rddVar = new rdd(on2.b(0, 1));
                fcd fcdVar = ((kdd) em4Var).a;
                pi0 pi0Var = fcd.l;
                Log.i(pi0Var.b, pi0Var.b("Requesting verification support info.", new Object[0]));
                nrb b2 = orb.b();
                b2.c = new eb4[]{ard.a};
                b2.a = new a1c(rddVar, (byte) 28);
                b2.d = (char) 37303;
                Task e = fcdVar.e(0, b2.a());
                e.getClass();
                Task continueWithTask = e.continueWithTask(new Object());
                continueWithTask.getClass();
                continueWithTask.addOnSuccessListener(new sc((byte) 0), new fm4(cm3Var)).addOnFailureListener(new sc((byte) 0), new fm4(cm3Var));
                return;
            }
            t(false);
        }
    }

    public final void t(final boolean z) {
        boolean z2;
        final int i;
        tc7 tc7Var;
        im6 im6Var = this.h0;
        if (im6Var.G == 0 && Build.VERSION.SDK_INT >= 28 && (z2 = j21.i) && !this.f0) {
            if (z || !this.e0) {
                this.f0 = true;
                this.e0 = true;
                final Context context = getContext();
                i = ((e) im6Var).currentAccount;
                final am6 am6Var = new am6(this, (byte) 0);
                if (!z2) {
                    tc7Var = null;
                } else {
                    context.getClass();
                    final ik0 ik0Var = new ik0(context, (byte) 1);
                    final boolean[] zArr = new boolean[1];
                    TL_account.initPasskeyLogin initpasskeylogin = new TL_account.initPasskeyLogin();
                    initpasskeylogin.api_id = j21.d;
                    initpasskeylogin.api_hash = j21.e;
                    final Runnable[] runnableArr = {new av2(i, ConnectionsManager.getInstance(i).sendRequestTyped(initpasskeylogin, new sc((byte) 0), new fkc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            g68.b(zArr, am6Var, z, ik0Var, context, i, runnableArr, (TL_account.passkeyLoginOptions) obj, (TLRPC.TL_error) obj2);
                        }
                    }, 8), (byte) 6)};
                    tc7Var = new tc7(zArr, runnableArr, (byte) 2);
                }
                this.g0 = tc7Var;
            }
        }
    }

    public final void u(String str, i03 i03Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = fg6.E0(i03Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new h03((byte) 4), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) i03Var.a);
        setCountryButtonText(yx3.m(spannableStringBuilder, this.d.getCurrentView().getPaint().getFontMetricsInt(), false, null, 0));
        this.S = str;
        this.T = -1;
        q();
    }

    @Override
    public final void updateColors() {
        this.c.setTextColor(svb.x0(null, svb.G6, false));
        int x0 = svb.x0(null, svb.D6, false);
        db6 db6Var = this.n;
        db6Var.setTextColor(x0);
        db6Var.setLinkTextColor(svb.x0(null, svb.Xc, false));
        int i = 0;
        while (true) {
            oub oubVar = this.d;
            if (i >= oubVar.getChildCount()) {
                break;
            }
            TextView textView = (TextView) oubVar.getChildAt(i);
            textView.setTextColor(svb.x0(null, svb.G6, false));
            textView.setHintTextColor(svb.x0(null, svb.H6, false));
            i++;
        }
        int i2 = svb.H6;
        int x02 = svb.x0(null, i2, false);
        int i3 = this.w;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        ImageView imageView = this.s;
        im6.m1(imageView, x02, i3, mode);
        this.w = x02;
        int themedColor = this.h0.getThemedColor(svb.i6);
        im6.n1(imageView, themedColor, this.x);
        this.x = themedColor;
        int i4 = svb.G6;
        this.h.setTextColor(svb.x0(null, i4, false));
        int x03 = svb.x0(null, i4, false);
        em6 em6Var = this.a;
        em6Var.setTextColor(x03);
        int i5 = svb.l6;
        em6Var.setCursorColor(svb.x0(null, i5, false));
        this.r.setBackgroundColor(svb.x0(null, svb.k6, false));
        int x04 = svb.x0(null, i4, false);
        em6 em6Var2 = this.b;
        em6Var2.setTextColor(x04);
        em6Var2.setHintTextColor(svb.x0(null, i2, false));
        em6Var2.setCursorColor(svb.x0(null, i5, false));
        ni2 ni2Var = this.y;
        if (ni2Var != null) {
            int i6 = svb.Y6;
            int i7 = svb.W6;
            int i8 = svb.X6;
            CheckBoxSquare checkBoxSquare = ni2Var.n;
            if (checkBoxSquare != null) {
                checkBoxSquare.s = i6;
                checkBoxSquare.w = i7;
                checkBoxSquare.x = i8;
                checkBoxSquare.invalidate();
            }
            ni2Var.g();
        }
        ni2 ni2Var2 = this.E;
        if (ni2Var2 != null) {
            int i9 = svb.Y6;
            int i10 = svb.W6;
            int i11 = svb.X6;
            CheckBoxSquare checkBoxSquare2 = ni2Var2.n;
            if (checkBoxSquare2 != null) {
                checkBoxSquare2.s = i9;
                checkBoxSquare2.w = i10;
                checkBoxSquare2.x = i11;
                checkBoxSquare2.invalidate();
            }
            ni2Var2.g();
        }
        this.f.f();
        this.e.f();
    }

    @Override
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
