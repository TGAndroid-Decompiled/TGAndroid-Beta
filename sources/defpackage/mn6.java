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
public final class mn6 extends hva implements AdapterView.OnItemSelectedListener, nu7 {
    public static final int i0 = 0;
    public final ri2 E;
    public byte F;
    public k03 G;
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
    public final kn6 a;
    public boolean a0;
    public final kn6 b;
    public CancellationTokenSource b0;
    public final TextView c;
    public ce c0;
    public final gvb d;
    public ce d0;
    public final r18 e;
    public boolean e0;
    public final r18 f;
    public boolean f0;
    public md7 g0;
    public final TextView h;
    public final nn6 h0;
    public final hc6 n;
    public final View r;
    public final ImageView s;
    public int w;
    public int x;
    public final ri2 y;

    public mn6(nn6 nn6Var, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        this.h0 = nn6Var;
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
        ku2.s(textView, 1, 18.0f);
        if (nn6Var.G == 2) {
            i = 2131752513;
        } else {
            i = 2131742283;
        }
        textView.setText(jh6.M0(i, null));
        textView.setGravity(17);
        textView.setLineSpacing(am.M(2.0f), 1.0f);
        addView(textView, b1f.d(-1, -2.0f, 1, 32.0f, 0.0f, 32.0f, 0.0f));
        textView.setOnClickListener(new gx5(this, context, (byte) 13));
        hc6 hc6Var = new hc6(context, null);
        this.n = hc6Var;
        if (nn6Var.G == 2) {
            i2 = 2131752514;
        } else {
            i2 = 2131744483;
        }
        hc6Var.setText(jh6.M0(i2, null));
        hc6Var.setTextSize(1, 14.0f);
        hc6Var.setGravity(17);
        hc6Var.setLineSpacing(am.M(2.0f), 1.0f);
        addView(hc6Var, b1f.t(-1, -2, 1, 32, 8, 32, 0));
        ?? viewSwitcher = new ViewSwitcher(context);
        this.d = viewSwitcher;
        viewSwitcher.setFactory(new vm3(context, (byte) 1));
        Animation loadAnimation = AnimationUtils.loadAnimation(context, 2130772019);
        loadAnimation.setInterpolator(nv3.e);
        viewSwitcher.setInAnimation(loadAnimation);
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setImageResource(2131232199);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.addView((View) viewSwitcher, b1f.m(1.0f, 0, -2, 0, 0, 0));
        linearLayout.addView(imageView, b1f.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
        r18 r18Var = new r18(context, null);
        this.e = r18Var;
        r18Var.setText(jh6.M0(2131751713, null));
        r18Var.addView(linearLayout, b1f.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        r18Var.setForceUseCenter(true);
        r18Var.setFocusable(true);
        r18Var.setContentDescription(jh6.M0(2131751713, null));
        r18Var.setOnFocusChangeListener(new cu0(this, (byte) 13));
        addView(r18Var, b1f.k(16.0f, 24.0f, 16.0f, 14.0f, -1, 58));
        r18Var.setOnClickListener(new View.OnClickListener(this) {
            public final mn6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                m41 m41Var;
                String str;
                int i5;
                int i6;
                byte b = r2;
                mn6 mn6Var = this.b;
                switch (b) {
                    case 0:
                        nn6 nn6Var2 = mn6Var.h0;
                        if (nn6Var2.getParentActivity() != null) {
                            boolean z = !nn6Var2.E;
                            nn6Var2.E = z;
                            ((ri2) view).c(z, true);
                            boolean z2 = nn6Var2.E;
                            u76 u76Var = nn6Var2.a0;
                            if (z2) {
                                m41Var = new m41(u76Var, null);
                                str = "SyncContactsOn";
                                i5 = 2131743862;
                                i6 = 2131623992;
                            } else {
                                m41Var = new m41(u76Var, null);
                                str = "SyncContactsOff";
                                i5 = 2131743863;
                                i6 = 2131623991;
                            }
                            ku2.u(str, i5, m41Var, i6, 36);
                            return;
                        }
                        return;
                    case 1:
                        nn6 nn6Var3 = mn6Var.h0;
                        if (nn6Var3.getParentActivity() != null) {
                            boolean z3 = !nn6Var3.F;
                            nn6Var3.F = z3;
                            ((ri2) view).c(z3, true);
                            if (nn6Var3.getConnectionsManager().isTestBackend() != nn6Var3.F) {
                                nn6Var3.getConnectionsManager().switchBackend(false);
                            }
                            mn6Var.r();
                            return;
                        }
                        return;
                    default:
                        o03 o03Var = new o03(mn6Var.H, true);
                        o03Var.r = new hn6(mn6Var);
                        mn6Var.h0.presentFragment(o03Var);
                        return;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        r18 r18Var2 = new r18(context, null);
        this.f = r18Var2;
        r18Var2.addView(linearLayout2, b1f.d(-1, -2.0f, 16, 16.0f, 8.0f, 16.0f, 8.0f));
        r18Var2.setText(jh6.M0(2131746948, null));
        addView(r18Var2, b1f.k(16.0f, 8.0f, 16.0f, 8.0f, -1, 58));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setText("+");
        textView2.setTextSize(1, 16.0f);
        textView2.setFocusable(false);
        linearLayout2.addView(textView2, b1f.o(-2, -2));
        kn6 kn6Var = new kn6(this, context, (byte) 0);
        this.a = kn6Var;
        kn6Var.setInputType(3);
        kn6Var.setCursorSize(am.M(20.0f));
        kn6Var.setCursorWidth(1.5f);
        kn6Var.setPadding(am.M(10.0f), 0, 0, 0);
        kn6Var.setTextSize(1, 16.0f);
        kn6Var.setMaxLines(1);
        kn6Var.setGravity(19);
        kn6Var.setImeOptions(268435461);
        kn6Var.setBackground(null);
        kn6Var.setShowSoftInputOnFocus(am.D1());
        kn6Var.setContentDescription(jh6.M0(2131748467, null));
        linearLayout2.addView(kn6Var, b1f.k(-9.0f, 0.0f, 0.0f, 0.0f, 55, 36));
        kn6Var.addTextChangedListener(new rl6(this, (byte) 2));
        kn6Var.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final mn6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i5, KeyEvent keyEvent) {
                byte b = r2;
                mn6 mn6Var = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 5) {
                            return false;
                        }
                        bn6 bn6Var = mn6Var.h0.c0;
                        if (bn6Var != null) {
                            bn6Var.h.callOnClick();
                        } else {
                            mn6Var.h(null);
                        }
                        return true;
                    default:
                        kn6 kn6Var2 = mn6Var.b;
                        if (i5 != 5) {
                            return false;
                        }
                        kn6Var2.requestFocus();
                        kn6Var2.setSelection(kn6Var2.length());
                        return true;
                }
            }
        });
        View view = new View(context);
        this.r = view;
        LinearLayout.LayoutParams k = b1f.k(4.0f, 8.0f, 12.0f, 8.0f, 0, -1);
        k.width = Math.max(2, am.M(0.5f));
        linearLayout2.addView(view, k);
        kn6 kn6Var2 = new kn6(this, context, (byte) 1);
        this.b = kn6Var2;
        kn6Var2.setInputType(3);
        kn6Var2.setPadding(0, 0, 0, 0);
        kn6Var2.setCursorSize(am.M(20.0f));
        kn6Var2.setCursorWidth(1.5f);
        kn6Var2.setTextSize(1, 16.0f);
        kn6Var2.setMaxLines(1);
        kn6Var2.setGravity(19);
        kn6Var2.setImeOptions(268435461);
        kn6Var2.setBackground(null);
        kn6Var2.setShowSoftInputOnFocus(am.D1());
        kn6Var2.setContentDescription(jh6.M0(2131746948, null));
        linearLayout2.addView(kn6Var2, b1f.c(36.0f, -1));
        kn6Var2.addTextChangedListener(new yl2(this, (byte) 1));
        kn6Var2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final mn6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i5, KeyEvent keyEvent) {
                byte b = r2;
                mn6 mn6Var = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 5) {
                            return false;
                        }
                        bn6 bn6Var = mn6Var.h0.c0;
                        if (bn6Var != null) {
                            bn6Var.h.callOnClick();
                        } else {
                            mn6Var.h(null);
                        }
                        return true;
                    default:
                        kn6 kn6Var22 = mn6Var.b;
                        if (i5 != 5) {
                            return false;
                        }
                        kn6Var22.requestFocus();
                        kn6Var22.setSelection(kn6Var22.length());
                        return true;
                }
            }
        });
        int i5 = 56;
        if (nn6Var.y && nn6Var.G == 0) {
            ri2 ri2Var = new ri2(context, 2);
            this.y = ri2Var;
            ri2Var.e(jh6.M0(2131743870, "SyncContacts"), "", nn6Var.E, false, false);
            if (jh6.a0 && am.P1()) {
                i4 = 56;
            } else {
                i4 = 0;
            }
            addView(ri2Var, b1f.t(-2, -1, 51, 16, 0, 16 + i4, 0));
            ri2Var.setOnClickListener(new View.OnClickListener(this) {
                public final mn6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    m41 m41Var;
                    String str;
                    int i52;
                    int i6;
                    byte b = r2;
                    mn6 mn6Var = this.b;
                    switch (b) {
                        case 0:
                            nn6 nn6Var2 = mn6Var.h0;
                            if (nn6Var2.getParentActivity() != null) {
                                boolean z = !nn6Var2.E;
                                nn6Var2.E = z;
                                ((ri2) view2).c(z, true);
                                boolean z2 = nn6Var2.E;
                                u76 u76Var = nn6Var2.a0;
                                if (z2) {
                                    m41Var = new m41(u76Var, null);
                                    str = "SyncContactsOn";
                                    i52 = 2131743862;
                                    i6 = 2131623992;
                                } else {
                                    m41Var = new m41(u76Var, null);
                                    str = "SyncContactsOff";
                                    i52 = 2131743863;
                                    i6 = 2131623991;
                                }
                                ku2.u(str, i52, m41Var, i6, 36);
                                return;
                            }
                            return;
                        case 1:
                            nn6 nn6Var3 = mn6Var.h0;
                            if (nn6Var3.getParentActivity() != null) {
                                boolean z3 = !nn6Var3.F;
                                nn6Var3.F = z3;
                                ((ri2) view2).c(z3, true);
                                if (nn6Var3.getConnectionsManager().isTestBackend() != nn6Var3.F) {
                                    nn6Var3.getConnectionsManager().switchBackend(false);
                                }
                                mn6Var.r();
                                return;
                            }
                            return;
                        default:
                            o03 o03Var = new o03(mn6Var.H, true);
                            o03Var.r = new hn6(mn6Var);
                            mn6Var.h0.presentFragment(o03Var);
                            return;
                    }
                }
            });
            i3 = 48;
        } else {
            i3 = 72;
        }
        boolean z = o21.a;
        if (nn6Var.G == 0) {
            ri2 ri2Var2 = new ri2(context, 2);
            this.E = ri2Var2;
            String M0 = jh6.M0(2131751565, null);
            boolean isTestBackend = nn6Var.getConnectionsManager().isTestBackend();
            nn6Var.F = isTestBackend;
            ri2Var2.e(M0, "", isTestBackend, false, false);
            addView(ri2Var2, b1f.t(-2, -1, 51, 16, 0, 16 + ((jh6.a0 && am.P1()) ? i5 : 0), 0));
            i3 -= 24;
            ri2Var2.setOnClickListener(new View.OnClickListener(this) {
                public final mn6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    m41 m41Var;
                    String str;
                    int i52;
                    int i6;
                    byte b = r2;
                    mn6 mn6Var = this.b;
                    switch (b) {
                        case 0:
                            nn6 nn6Var2 = mn6Var.h0;
                            if (nn6Var2.getParentActivity() != null) {
                                boolean z2 = !nn6Var2.E;
                                nn6Var2.E = z2;
                                ((ri2) view2).c(z2, true);
                                boolean z22 = nn6Var2.E;
                                u76 u76Var = nn6Var2.a0;
                                if (z22) {
                                    m41Var = new m41(u76Var, null);
                                    str = "SyncContactsOn";
                                    i52 = 2131743862;
                                    i6 = 2131623992;
                                } else {
                                    m41Var = new m41(u76Var, null);
                                    str = "SyncContactsOff";
                                    i52 = 2131743863;
                                    i6 = 2131623991;
                                }
                                ku2.u(str, i52, m41Var, i6, 36);
                                return;
                            }
                            return;
                        case 1:
                            nn6 nn6Var3 = mn6Var.h0;
                            if (nn6Var3.getParentActivity() != null) {
                                boolean z3 = !nn6Var3.F;
                                nn6Var3.F = z3;
                                ((ri2) view2).c(z3, true);
                                if (nn6Var3.getConnectionsManager().isTestBackend() != nn6Var3.F) {
                                    nn6Var3.getConnectionsManager().switchBackend(false);
                                }
                                mn6Var.r();
                                return;
                            }
                            return;
                        default:
                            o03 o03Var = new o03(mn6Var.H, true);
                            o03Var.r = new hn6(mn6Var);
                            mn6Var.h0.presentFragment(o03Var);
                            return;
                    }
                }
            });
        }
        if (i3 > 0 && !am.P1()) {
            View space = new Space(context);
            space.setMinimumHeight(am.M(i3));
            addView(space, b1f.o(-2, -2));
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
                    String i02 = jh6.i0(2131750475, obj.d);
                    if (!TextUtils.isEmpty(i02) && !TextUtils.equals(obj.d, i02)) {
                        obj.b = obj.a;
                        obj.a = i02;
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
            lf4.g(e, true);
        }
        Collections.sort(this.H, Comparator$CC.comparing(new g10((byte) 10)));
        try {
            TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
        } catch (Exception e2) {
            lf4.g(e2, true);
        }
        ConnectionsManager.getInstance(nn6Var.getAccountInstance().a).sendRequest(new TLRPC.TL_help_getNearestDc(), new xy3(this, hashMap, (byte) 22), 10);
        if (this.a.length() == 0) {
            setCountryButtonText(null);
            this.b.setHintText((String) null);
            this.F = (byte) 1;
        }
        if (this.a.length() != 0) {
            this.b.requestFocus();
            kn6 kn6Var3 = this.b;
            kn6Var3.setSelection(kn6Var3.length());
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
        loadAnimation.setInterpolator(nv3.e);
        this.d.setOutAnimation(loadAnimation);
        CharSequence text = this.d.getCurrentView().getText();
        gvb gvbVar = this.d;
        if ((!TextUtils.isEmpty(charSequence) || !TextUtils.isEmpty(text)) && !Objects.equals(text, charSequence)) {
            z = true;
        } else {
            z = false;
        }
        gvbVar.a(charSequence, z, false);
        r18 r18Var = this.e;
        if (charSequence != null) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        r18Var.b(f, f, true);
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
        if (i == ru7.n4) {
            this.d.getCurrentView().invalidate();
            return;
        }
        int i5 = ru7.K2;
        if (i == i5) {
            nn6 nn6Var = this.h0;
            i3 = ((e) nn6Var).currentAccount;
            if (i2 == i3 && this.W) {
                this.W = false;
                i4 = ((e) nn6Var).currentAccount;
                ru7.f(i4).n(this, i5);
                if (o()) {
                    s();
                }
            }
        }
    }

    @Override
    public final void f() {
        int i;
        md7 md7Var = this.g0;
        if (md7Var != null) {
            md7Var.run();
            this.g0 = null;
        }
        this.a0 = true;
        if (this.W) {
            this.W = false;
            i = ((e) this.h0).currentAccount;
            ru7.f(i).n(this, ru7.K2);
        }
        CancellationTokenSource cancellationTokenSource = this.b0;
        if (cancellationTokenSource != null) {
            cancellationTokenSource.cancel();
            this.b0 = null;
        }
        ce ceVar = this.c0;
        if (ceVar != null) {
            ceVar.dismiss();
            this.c0 = null;
        }
        ce ceVar2 = this.d0;
        if (ceVar2 != null) {
            ceVar2.dismiss();
            this.d0 = null;
        }
    }

    @Override
    public String getHeaderName() {
        return jh6.M0(2131742273, "YourPhone");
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
        if (this.h0.getParentActivity() != null && !this.N && !this.h0.t0) {
            boolean z9 = o21.a;
            lf4.b("sim status = " + ((TelephonyManager) a.b.getSystemService("phone")).getSimState());
            if (this.a.length() != 0 && this.b.length() != 0) {
                String str2 = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
                if (!this.O) {
                    Point point = am.q;
                    if (point.x > point.y && !this.h0.t1() && this.h0.T.J() > am.M(20.0f)) {
                        nn6 nn6Var = this.h0;
                        nn6Var.U = new cn6(this, (byte) 1);
                        am.w1(nn6Var.fragmentView);
                        return;
                    }
                    nn6 nn6Var2 = this.h0;
                    Context context = this.h0.fragmentView.getContext();
                    nn6 nn6Var3 = this.h0;
                    nn6Var2.c0 = new bn6(context, (ViewGroup) nn6Var3.fragmentView, nn6Var3.O, str2, new w64(this, (byte) 16));
                    bn6 bn6Var = this.h0.c0;
                    bn6Var.getClass();
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
                    duration.addListener(new an6(bn6Var, (byte) 0));
                    duration.addUpdateListener(new xm6(bn6Var, (byte) 1));
                    duration.setInterpolator(r63.f);
                    duration.start();
                    return;
                }
                this.O = false;
                bn6 bn6Var2 = this.h0.c0;
                if (bn6Var2 != null) {
                    int i3 = bn6.G;
                    bn6Var2.a();
                }
                boolean O1 = am.O1();
                if (O1) {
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
                    nn6 nn6Var4 = this.h0;
                    z = O1;
                    if (nn6Var4.w) {
                        nn6Var4.r.clear();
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
                            SharedPreferences e1 = li7.e1();
                            if (!e1.getBoolean("firstlogin", true) && !this.h0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !this.h0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                                try {
                                    this.h0.getParentActivity().requestPermissions((String[]) this.h0.r.toArray(new String[0]), 6);
                                    return;
                                } catch (Exception e) {
                                    lf4.g(e, true);
                                    return;
                                }
                            }
                            e1.edit().putBoolean("firstlogin", false).commit();
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.h0.getParentActivity());
                            alertDialog$Builder.j(jh6.M0(2131751730, "Continue"), null);
                            int i5 = 2131623958;
                            if (!z3 && (!z4 || !z5)) {
                                alertDialog$Builder.a.U = jh6.M0(2131754259, "AllowReadCallAndLog");
                            } else if (z4 && z5) {
                                alertDialog$Builder.a.U = jh6.M0(2131754260, "AllowReadCall");
                                i5 = 2131624068;
                            } else {
                                alertDialog$Builder.a.U = jh6.M0(2131754258, "AllowReadCallLog");
                            }
                            int i6 = jwb.L5;
                            alertDialog$Builder.l(i5, 46, jwb.x0(null, i6, false), null);
                            alertDialog$Builder.m(i6, null);
                            nn6 nn6Var5 = this.h0;
                            nn6Var5.h = nn6Var5.showDialog(alertDialog$Builder.a);
                            this.O = true;
                            return;
                        }
                    }
                    z2 = true;
                } else {
                    z = O1;
                    z2 = true;
                    z3 = true;
                    z4 = true;
                    z5 = true;
                }
                if (this.F == z2) {
                    this.h0.A1(jh6.M0(2131745726, null), jh6.M0(2131752093, "ChooseCountry"));
                    this.h0.z1(false, z2);
                    return;
                }
                String str3 = "";
                String i7 = qe8.i("" + ((Object) this.a.getText()) + ((Object) this.b.getText()), false);
                nn6 nn6Var6 = this.h0;
                if (nn6Var6.G == 0 && (nn6Var6.getParentActivity() instanceof LaunchActivity)) {
                    for (int i8 = 0; i8 < 4; i8++) {
                        djc h = djc.h(i8);
                        if (h.o() && PhoneNumberUtils.compare(i7, h.f().phone)) {
                            boolean isTestBackend = ConnectionsManager.getInstance(i8).isTestBackend();
                            nn6 nn6Var7 = this.h0;
                            if (isTestBackend == nn6Var7.F) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(nn6Var7.getParentActivity());
                                alertDialog$Builder2.a.S = jh6.M0(2131689472, null);
                                alertDialog$Builder2.a.U = jh6.M0(2131754704, "AccountAlreadyLoggedIn");
                                alertDialog$Builder2.j(jh6.M0(2131754689, "AccountSwitch"), new ph(this, i8, (byte) 13));
                                alertDialog$Builder2.g(jh6.M0(2131747489, "OK"), null);
                                this.h0.showDialog(alertDialog$Builder2.a);
                                this.h0.z1(false, true);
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
                if (this.h0.o0 || TextUtils.isEmpty(o21.f)) {
                    tL_codeSettings.allow_firebase = false;
                }
                ArrayList b = y50.b();
                if (b != null) {
                    for (int i9 = 0; i9 < b.size(); i9++) {
                        if (((TLRPC.TL_auth_authorization) b.get(i9)).future_auth_token != null) {
                            if (tL_codeSettings.logout_tokens == null) {
                                tL_codeSettings.logout_tokens = new ArrayList<>();
                            }
                            boolean z10 = o21.a;
                            lf4.b("login token to check ".concat(new String(((TLRPC.TL_auth_authorization) b.get(i9)).future_auth_token, StandardCharsets.UTF_8)));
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
                        HashSet s1 = this.h0.s1();
                        if (!s1.isEmpty()) {
                            tL_codeSettings.unknown_number = false;
                            tL_codeSettings.current_number = Collection.EL.stream(s1).anyMatch(new a56(i7, (byte) 1));
                        } else {
                            tL_codeSettings.unknown_number = true;
                            if (djc.c() > 0) {
                                tL_codeSettings.allow_flashcall = false;
                            } else {
                                tL_codeSettings.current_number = false;
                            }
                        }
                    } catch (Exception e2) {
                        tL_codeSettings.unknown_number = true;
                        lf4.g(e2, true);
                    }
                }
                nn6 nn6Var8 = this.h0;
                if (nn6Var8.G != 2) {
                    i = ((e) nn6Var8).currentAccount;
                    ConnectionsManager.getInstance(i).cleanup(false);
                    TLRPC.TL_auth_sendCode tL_auth_sendCode2 = new TLRPC.TL_auth_sendCode();
                    tL_auth_sendCode2.api_hash = o21.e;
                    tL_auth_sendCode2.api_id = o21.d;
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
                    bundle.putString("ephone", "+" + qe8.i(this.a.getText().toString(), false) + " " + qe8.i(this.b.getText().toString(), false));
                } catch (Exception e3) {
                    lf4.g(e3, true);
                    bundle.putString("ephone", "+" + i7);
                }
                bundle.putString("phoneFormated", i7);
                k03 k03Var = this.G;
                if (k03Var != null) {
                    bundle.putString("country", k03Var.c);
                }
                this.N = true;
                wo3 wo3Var = new wo3((byte) 15, false);
                wo3Var.c = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
                wo3Var.b = this.G;
                wo3Var.d = (List) this.J.get(this.a.getText().toString());
                i2 = ((e) this.h0).currentAccount;
                this.h0.C1(ConnectionsManager.getInstance(i2).sendRequest(tL_auth_sendCode3, new ro0(this, bundle, i7, wo3Var, tL_auth_sendCode3, (byte) 8), 27), true);
                return;
            }
            nn6.F1(this.f, false);
        }
    }

    @Override
    public final void j() {
        p();
        ri2 ri2Var = this.y;
        if (ri2Var != null) {
            ri2Var.c(this.h0.E, false);
        }
        am.g3(new cn6(this, (byte) 0), nn6.C0);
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
        nn6 nn6Var = this.h0;
        Activity parentActivity = nn6Var.getParentActivity();
        if (!this.a0 && !this.N && nn6Var.a == 0 && parentActivity != null && !parentActivity.isFinishing()) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ru7.e().b(this, ru7.n4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ru7.e().n(this, ru7.n4);
    }

    @Override
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (this.K) {
            this.K = false;
            return;
        }
        this.L = true;
        this.a.setText(((k03) this.H.get(i)).c);
        this.L = false;
    }

    public final void p() {
        boolean z;
        boolean z2;
        boolean z3;
        k03 k03Var;
        if (!this.U && this.h0.G == 0) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
                if (am.O1()) {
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
                    nn6 nn6Var = this.h0;
                    if (nn6Var.x && (!z || !z2)) {
                        nn6Var.s.clear();
                        if (!z) {
                            this.h0.s.add("android.permission.READ_PHONE_STATE");
                        }
                        if (!z2 && i >= 26) {
                            this.h0.s.add("android.permission.READ_PHONE_NUMBERS");
                        }
                        if (!this.h0.s.isEmpty()) {
                            this.h0.e0 = true;
                            new b76(this, new ArrayList(this.h0.s), (byte) 29).run();
                            return;
                        }
                        return;
                    }
                    this.U = true;
                    if (!nn6Var.y && z && z2) {
                        this.a.setAlpha(0.0f);
                        this.b.setAlpha(0.0f);
                        String i2 = qe8.i(telephonyManager.getLine1Number(), false);
                        if (!TextUtils.isEmpty(i2)) {
                            int i3 = 4;
                            String str = null;
                            if (i2.length() > 4) {
                                while (true) {
                                    if (i3 >= 1) {
                                        String substring = i2.substring(0, i3);
                                        List list = (List) this.I.get(substring);
                                        if (list == null) {
                                            k03Var = null;
                                        } else if (list.size() > 1) {
                                            String string = li7.e1().getString("phone_code_last_matched_" + substring, null);
                                            k03Var = (k03) list.get(list.size() - 1);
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
                                                    k03 k03Var2 = (k03) obj;
                                                    if (Objects.equals(k03Var2.d, string)) {
                                                        k03Var = k03Var2;
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            k03Var = (k03) list.get(0);
                                        }
                                        if (k03Var != null) {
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
                                kn6 kn6Var = this.b;
                                kn6Var.setSelection(kn6Var.length());
                            }
                        }
                        if (this.b.length() > 0) {
                            AnimatorSet duration = new AnimatorSet().setDuration(300L);
                            kn6 kn6Var2 = this.a;
                            Property property = View.ALPHA;
                            duration.playTogether(ObjectAnimator.ofFloat(kn6Var2, property, 1.0f), ObjectAnimator.ofFloat(this.b, property, 1.0f));
                            duration.start();
                            this.O = true;
                            return;
                        }
                        this.a.setAlpha(1.0f);
                        this.b.setAlpha(1.0f);
                    }
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }

    public final void q() {
        String str;
        int i;
        String str2 = this.S;
        kn6 kn6Var = this.b;
        if (kn6Var.getText() == null) {
            str = "";
        } else {
            str = kn6Var.getText().toString().replace(" ", "");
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
                int selectionStart = kn6Var.getSelectionStart();
                int selectionEnd = kn6Var.getSelectionEnd();
                if (str5 != null) {
                    str3 = str5.replace('X', '0');
                }
                kn6Var.setHintText(str3);
                kn6Var.setSelection(Math.max(0, Math.min(kn6Var.length(), selectionStart)), Math.max(0, Math.min(kn6Var.length(), selectionEnd)));
                this.T = i;
            }
        } else if (this.T != -1) {
            int selectionStart2 = kn6Var.getSelectionStart();
            int selectionEnd2 = kn6Var.getSelectionEnd();
            kn6Var.setHintText((String) null);
            kn6Var.setSelection(selectionStart2, selectionEnd2);
            this.T = -1;
        }
    }

    public final void r() {
        String country;
        TLRPC.TL_help_getCountriesList tL_help_getCountriesList = new TLRPC.TL_help_getCountriesList();
        if (jh6.D0().B != null) {
            country = jh6.D0().B.c();
        } else {
            country = Locale.getDefault().getCountry();
        }
        tL_help_getCountriesList.lang_code = country;
        this.h0.getConnectionsManager().sendRequest(tL_help_getCountriesList, new gn6(this, (byte) 0), 10);
    }

    public final void s() {
        int i;
        int i2;
        int i3;
        nn6 nn6Var = this.h0;
        if (nn6Var.G == 0 && !this.V && !this.a0 && !nn6Var.e0) {
            i = ((e) nn6Var).currentAccount;
            li7 s1 = li7.s1(i);
            if (!s1.F3) {
                if (!this.W) {
                    this.W = true;
                    i2 = ((e) nn6Var).currentAccount;
                    ru7.f(i2).a(this, ru7.K2);
                    i3 = ((e) nn6Var).currentAccount;
                    ConnectionsManager.getInstance(i3).updateDcSettings();
                    return;
                }
                return;
            }
            this.V = true;
            boolean z = o21.j;
            if (z && s1.G3) {
                fm3 fm3Var = new fm3(this, (byte) 25);
                if (!z) {
                    fm3Var.a(Collections.EMPTY_LIST);
                    return;
                }
                im4 im4Var = mm4.a;
                if (im4Var == null) {
                    Object b = sl4.c().b(im4.class);
                    b.getClass();
                    im4Var = (im4) b;
                    mm4.a = im4Var;
                }
                wdd.b.a("Getting Verification Support Info for all SIM slots", new Object[0]);
                ded dedVar = new ded(tn2.b(0, 1));
                rcd rcdVar = ((wdd) im4Var).a;
                vi0 vi0Var = rcd.l;
                Log.i(vi0Var.b, vi0Var.b("Requesting verification support info.", new Object[0]));
                esb b2 = fsb.b();
                b2.c = new hb4[]{nrd.a};
                b2.a = new qcd(dedVar);
                b2.d = (char) 37303;
                Task e = rcdVar.e(0, b2.a());
                e.getClass();
                Task continueWithTask = e.continueWithTask(new Object());
                continueWithTask.getClass();
                continueWithTask.addOnSuccessListener(new sc((byte) 0), new jm4(fm3Var)).addOnFailureListener(new sc((byte) 0), new jm4(fm3Var));
                return;
            }
            t(false);
        }
    }

    public final void t(final boolean z) {
        boolean z2;
        final int i;
        md7 md7Var;
        nn6 nn6Var = this.h0;
        if (nn6Var.G == 0 && Build.VERSION.SDK_INT >= 28 && (z2 = o21.i) && !this.f0) {
            if (z || !this.e0) {
                this.f0 = true;
                this.e0 = true;
                final Context context = getContext();
                i = ((e) nn6Var).currentAccount;
                final fn6 fn6Var = new fn6(this, (byte) 0);
                if (!z2) {
                    md7Var = null;
                } else {
                    context.getClass();
                    final ok0 ok0Var = new ok0(context, (byte) 1);
                    final boolean[] zArr = new boolean[1];
                    TL_account.initPasskeyLogin initpasskeylogin = new TL_account.initPasskeyLogin();
                    initpasskeylogin.api_id = o21.d;
                    initpasskeylogin.api_hash = o21.e;
                    final Runnable[] runnableArr = {new dv2(i, ConnectionsManager.getInstance(i).sendRequestTyped(initpasskeylogin, new sc((byte) 0), new qkc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            a78.b(zArr, fn6Var, z, ok0Var, context, i, runnableArr, (TL_account.passkeyLoginOptions) obj, (TLRPC.TL_error) obj2);
                        }
                    }, 8), (byte) 6)};
                    md7Var = new md7(zArr, runnableArr, (byte) 2);
                }
                this.g0 = md7Var;
            }
        }
    }

    public final void u(String str, k03 k03Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = jh6.E0(k03Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new j03((byte) 4), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) k03Var.a);
        setCountryButtonText(ay3.m(spannableStringBuilder, this.d.getCurrentView().getPaint().getFontMetricsInt(), false, null, 0));
        this.S = str;
        this.T = -1;
        q();
    }

    @Override
    public final void updateColors() {
        this.c.setTextColor(jwb.x0(null, jwb.G6, false));
        int x0 = jwb.x0(null, jwb.D6, false);
        hc6 hc6Var = this.n;
        hc6Var.setTextColor(x0);
        hc6Var.setLinkTextColor(jwb.x0(null, jwb.Xc, false));
        int i = 0;
        while (true) {
            gvb gvbVar = this.d;
            if (i >= gvbVar.getChildCount()) {
                break;
            }
            TextView textView = (TextView) gvbVar.getChildAt(i);
            textView.setTextColor(jwb.x0(null, jwb.G6, false));
            textView.setHintTextColor(jwb.x0(null, jwb.H6, false));
            i++;
        }
        int i2 = jwb.H6;
        int x02 = jwb.x0(null, i2, false);
        int i3 = this.w;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        ImageView imageView = this.s;
        nn6.n1(imageView, x02, i3, mode);
        this.w = x02;
        int themedColor = this.h0.getThemedColor(jwb.i6);
        nn6.o1(imageView, themedColor, this.x);
        this.x = themedColor;
        int i4 = jwb.G6;
        this.h.setTextColor(jwb.x0(null, i4, false));
        int x03 = jwb.x0(null, i4, false);
        kn6 kn6Var = this.a;
        kn6Var.setTextColor(x03);
        int i5 = jwb.l6;
        kn6Var.setCursorColor(jwb.x0(null, i5, false));
        this.r.setBackgroundColor(jwb.x0(null, jwb.k6, false));
        int x04 = jwb.x0(null, i4, false);
        kn6 kn6Var2 = this.b;
        kn6Var2.setTextColor(x04);
        kn6Var2.setHintTextColor(jwb.x0(null, i2, false));
        kn6Var2.setCursorColor(jwb.x0(null, i5, false));
        ri2 ri2Var = this.y;
        if (ri2Var != null) {
            int i6 = jwb.Y6;
            int i7 = jwb.W6;
            int i8 = jwb.X6;
            CheckBoxSquare checkBoxSquare = ri2Var.n;
            if (checkBoxSquare != null) {
                checkBoxSquare.s = i6;
                checkBoxSquare.w = i7;
                checkBoxSquare.x = i8;
                checkBoxSquare.invalidate();
            }
            ri2Var.g();
        }
        ri2 ri2Var2 = this.E;
        if (ri2Var2 != null) {
            int i9 = jwb.Y6;
            int i10 = jwb.W6;
            int i11 = jwb.X6;
            CheckBoxSquare checkBoxSquare2 = ri2Var2.n;
            if (checkBoxSquare2 != null) {
                checkBoxSquare2.s = i9;
                checkBoxSquare2.w = i10;
                checkBoxSquare2.x = i11;
                checkBoxSquare2.invalidate();
            }
            ri2Var2.g();
        }
        this.f.f();
        this.e.f();
    }

    @Override
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
