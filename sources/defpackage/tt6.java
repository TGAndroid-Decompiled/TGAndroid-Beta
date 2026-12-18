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
public final class tt6 extends r4b implements AdapterView.OnItemSelectedListener, r18 {
    public static final int l0 = 0;
    public final gk2 H;
    public byte I;
    public c23 J;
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
    public final rt6 a;
    public boolean a0;
    public final rt6 b;
    public boolean b0;
    public final TextView c;
    public boolean c0;
    public final f5c d;
    public boolean d0;
    public final l98 e;
    public CancellationTokenSource e0;
    public final l98 f;
    public ee f0;
    public ee g0;
    public final TextView h;
    public boolean h0;
    public boolean i0;
    public fk7 j0;
    public final ut6 k0;
    public final mi6 n;
    public final View r;
    public final ImageView s;
    public int w;
    public int x;
    public final gk2 y;

    public tt6(ut6 ut6Var, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        this.k0 = ut6Var;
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
        this.h0 = false;
        this.i0 = false;
        setOrientation(1);
        setGravity(17);
        TextView textView = new TextView(context);
        this.c = textView;
        xv2.t(textView, 1, 18.0f);
        if (ut6Var.J == 2) {
            i = 2131752513;
        } else {
            i = 2131742225;
        }
        textView.setText(on6.M0(i, null));
        textView.setGravity(17);
        textView.setLineSpacing(cm.M(2.0f), 1.0f);
        addView(textView, zdf.d(-1, -2.0f, 1, 32.0f, 0.0f, 32.0f, 0.0f));
        textView.setOnClickListener(new k36(this, context, (byte) 13));
        mi6 mi6Var = new mi6(context, null);
        this.n = mi6Var;
        if (ut6Var.J == 2) {
            i2 = 2131752514;
        } else {
            i2 = 2131744431;
        }
        mi6Var.setText(on6.M0(i2, null));
        mi6Var.setTextSize(1, 14.0f);
        mi6Var.setGravity(17);
        mi6Var.setLineSpacing(cm.M(2.0f), 1.0f);
        addView(mi6Var, zdf.t(-1, -2, 1, 32, 8, 32, 0));
        ?? viewSwitcher = new ViewSwitcher(context);
        this.d = viewSwitcher;
        viewSwitcher.setFactory(new wp3(context, (byte) 1));
        Animation loadAnimation = AnimationUtils.loadAnimation(context, 2130772019);
        loadAnimation.setInterpolator(ry3.e);
        viewSwitcher.setInAnimation(loadAnimation);
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setImageResource(2131232203);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.addView((View) viewSwitcher, zdf.m(1.0f, 0, -2, 0, 0, 0));
        linearLayout.addView(imageView, zdf.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
        l98 l98Var = new l98(context, null);
        this.e = l98Var;
        l98Var.setText(on6.M0(2131751713, null));
        l98Var.addView(linearLayout, zdf.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        l98Var.setForceUseCenter(true);
        l98Var.setFocusable(true);
        l98Var.setContentDescription(on6.M0(2131751713, null));
        l98Var.setOnFocusChangeListener(new qu0(this, (byte) 13));
        addView(l98Var, zdf.k(16.0f, 24.0f, 16.0f, 14.0f, -1, 58));
        l98Var.setOnClickListener(new View.OnClickListener(this) {
            public final tt6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                d51 d51Var;
                String str;
                int i5;
                int i6;
                byte b = r2;
                tt6 tt6Var = this.b;
                switch (b) {
                    case 0:
                        ut6 ut6Var2 = tt6Var.k0;
                        if (ut6Var2.getParentActivity() != null) {
                            boolean z = !ut6Var2.H;
                            ut6Var2.H = z;
                            ((gk2) view).c(z, true);
                            boolean z2 = ut6Var2.H;
                            la6 la6Var = ut6Var2.d0;
                            if (z2) {
                                d51Var = new d51(la6Var, null);
                                str = "SyncContactsOn";
                                i5 = 2131743810;
                                i6 = 2131623992;
                            } else {
                                d51Var = new d51(la6Var, null);
                                str = "SyncContactsOff";
                                i5 = 2131743811;
                                i6 = 2131623991;
                            }
                            xv2.v(str, i5, d51Var, i6, 36);
                            return;
                        }
                        return;
                    case 1:
                        ut6 ut6Var3 = tt6Var.k0;
                        if (ut6Var3.getParentActivity() != null) {
                            boolean z3 = !ut6Var3.I;
                            ut6Var3.I = z3;
                            ((gk2) view).c(z3, true);
                            if (ut6Var3.getConnectionsManager().isTestBackend() != ut6Var3.I) {
                                ut6Var3.getConnectionsManager().switchBackend(false);
                            }
                            tt6Var.r();
                            return;
                        }
                        return;
                    default:
                        g23 g23Var = new g23(tt6Var.K, true);
                        g23Var.r = new pt6(tt6Var);
                        tt6Var.k0.presentFragment(g23Var);
                        return;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        l98 l98Var2 = new l98(context, null);
        this.f = l98Var2;
        l98Var2.addView(linearLayout2, zdf.d(-1, -2.0f, 16, 16.0f, 8.0f, 16.0f, 8.0f));
        l98Var2.setText(on6.M0(2131746896, null));
        addView(l98Var2, zdf.k(16.0f, 8.0f, 16.0f, 8.0f, -1, 58));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setText("+");
        textView2.setTextSize(1, 16.0f);
        textView2.setFocusable(false);
        linearLayout2.addView(textView2, zdf.o(-2, -2));
        rt6 rt6Var = new rt6(this, context, (byte) 0);
        this.a = rt6Var;
        rt6Var.setInputType(3);
        rt6Var.setCursorSize(cm.M(20.0f));
        rt6Var.setCursorWidth(1.5f);
        rt6Var.setPadding(cm.M(10.0f), 0, 0, 0);
        rt6Var.setTextSize(1, 16.0f);
        rt6Var.setMaxLines(1);
        rt6Var.setGravity(19);
        rt6Var.setImeOptions(268435461);
        rt6Var.setBackground(null);
        rt6Var.setShowSoftInputOnFocus(cm.D1());
        rt6Var.setContentDescription(on6.M0(2131748422, null));
        linearLayout2.addView(rt6Var, zdf.k(-9.0f, 0.0f, 0.0f, 0.0f, 55, 36));
        rt6Var.addTextChangedListener(new xr6(this, (byte) 2));
        rt6Var.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final tt6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i5, KeyEvent keyEvent) {
                byte b = r2;
                tt6 tt6Var = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 5) {
                            return false;
                        }
                        it6 it6Var = tt6Var.k0.f0;
                        if (it6Var != null) {
                            it6Var.h.callOnClick();
                        } else {
                            tt6Var.h(null);
                        }
                        return true;
                    default:
                        rt6 rt6Var2 = tt6Var.b;
                        if (i5 != 5) {
                            return false;
                        }
                        rt6Var2.requestFocus();
                        rt6Var2.setSelection(rt6Var2.length());
                        return true;
                }
            }
        });
        View view = new View(context);
        this.r = view;
        LinearLayout.LayoutParams k = zdf.k(4.0f, 8.0f, 12.0f, 8.0f, 0, -1);
        k.width = Math.max(2, cm.M(0.5f));
        linearLayout2.addView(view, k);
        rt6 rt6Var2 = new rt6(this, context, (byte) 1);
        this.b = rt6Var2;
        rt6Var2.setInputType(3);
        rt6Var2.setPadding(0, 0, 0, 0);
        rt6Var2.setCursorSize(cm.M(20.0f));
        rt6Var2.setCursorWidth(1.5f);
        rt6Var2.setTextSize(1, 16.0f);
        rt6Var2.setMaxLines(1);
        rt6Var2.setGravity(19);
        rt6Var2.setImeOptions(268435461);
        rt6Var2.setBackground(null);
        rt6Var2.setShowSoftInputOnFocus(cm.D1());
        rt6Var2.setContentDescription(on6.M0(2131746896, null));
        linearLayout2.addView(rt6Var2, zdf.c(36.0f, -1));
        rt6Var2.addTextChangedListener(new nn2(this, (byte) 1));
        rt6Var2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final tt6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i5, KeyEvent keyEvent) {
                byte b = r2;
                tt6 tt6Var = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 5) {
                            return false;
                        }
                        it6 it6Var = tt6Var.k0.f0;
                        if (it6Var != null) {
                            it6Var.h.callOnClick();
                        } else {
                            tt6Var.h(null);
                        }
                        return true;
                    default:
                        rt6 rt6Var22 = tt6Var.b;
                        if (i5 != 5) {
                            return false;
                        }
                        rt6Var22.requestFocus();
                        rt6Var22.setSelection(rt6Var22.length());
                        return true;
                }
            }
        });
        int i5 = 56;
        if (ut6Var.y && ut6Var.J == 0) {
            gk2 gk2Var = new gk2(context, 2);
            this.y = gk2Var;
            gk2Var.e(on6.M0(2131743818, "SyncContacts"), "", ut6Var.H, false, false);
            if (on6.a0 && cm.P1()) {
                i4 = 56;
            } else {
                i4 = 0;
            }
            addView(gk2Var, zdf.t(-2, -1, 51, 16, 0, 16 + i4, 0));
            gk2Var.setOnClickListener(new View.OnClickListener(this) {
                public final tt6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    d51 d51Var;
                    String str;
                    int i52;
                    int i6;
                    byte b = r2;
                    tt6 tt6Var = this.b;
                    switch (b) {
                        case 0:
                            ut6 ut6Var2 = tt6Var.k0;
                            if (ut6Var2.getParentActivity() != null) {
                                boolean z = !ut6Var2.H;
                                ut6Var2.H = z;
                                ((gk2) view2).c(z, true);
                                boolean z2 = ut6Var2.H;
                                la6 la6Var = ut6Var2.d0;
                                if (z2) {
                                    d51Var = new d51(la6Var, null);
                                    str = "SyncContactsOn";
                                    i52 = 2131743810;
                                    i6 = 2131623992;
                                } else {
                                    d51Var = new d51(la6Var, null);
                                    str = "SyncContactsOff";
                                    i52 = 2131743811;
                                    i6 = 2131623991;
                                }
                                xv2.v(str, i52, d51Var, i6, 36);
                                return;
                            }
                            return;
                        case 1:
                            ut6 ut6Var3 = tt6Var.k0;
                            if (ut6Var3.getParentActivity() != null) {
                                boolean z3 = !ut6Var3.I;
                                ut6Var3.I = z3;
                                ((gk2) view2).c(z3, true);
                                if (ut6Var3.getConnectionsManager().isTestBackend() != ut6Var3.I) {
                                    ut6Var3.getConnectionsManager().switchBackend(false);
                                }
                                tt6Var.r();
                                return;
                            }
                            return;
                        default:
                            g23 g23Var = new g23(tt6Var.K, true);
                            g23Var.r = new pt6(tt6Var);
                            tt6Var.k0.presentFragment(g23Var);
                            return;
                    }
                }
            });
            i3 = 48;
        } else {
            i3 = 72;
        }
        boolean z = g31.a;
        if (ut6Var.J == 0) {
            gk2 gk2Var2 = new gk2(context, 2);
            this.H = gk2Var2;
            String M0 = on6.M0(2131751565, null);
            boolean isTestBackend = ut6Var.getConnectionsManager().isTestBackend();
            ut6Var.I = isTestBackend;
            gk2Var2.e(M0, "", isTestBackend, false, false);
            addView(gk2Var2, zdf.t(-2, -1, 51, 16, 0, 16 + ((on6.a0 && cm.P1()) ? i5 : 0), 0));
            i3 -= 24;
            gk2Var2.setOnClickListener(new View.OnClickListener(this) {
                public final tt6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    d51 d51Var;
                    String str;
                    int i52;
                    int i6;
                    byte b = r2;
                    tt6 tt6Var = this.b;
                    switch (b) {
                        case 0:
                            ut6 ut6Var2 = tt6Var.k0;
                            if (ut6Var2.getParentActivity() != null) {
                                boolean z2 = !ut6Var2.H;
                                ut6Var2.H = z2;
                                ((gk2) view2).c(z2, true);
                                boolean z22 = ut6Var2.H;
                                la6 la6Var = ut6Var2.d0;
                                if (z22) {
                                    d51Var = new d51(la6Var, null);
                                    str = "SyncContactsOn";
                                    i52 = 2131743810;
                                    i6 = 2131623992;
                                } else {
                                    d51Var = new d51(la6Var, null);
                                    str = "SyncContactsOff";
                                    i52 = 2131743811;
                                    i6 = 2131623991;
                                }
                                xv2.v(str, i52, d51Var, i6, 36);
                                return;
                            }
                            return;
                        case 1:
                            ut6 ut6Var3 = tt6Var.k0;
                            if (ut6Var3.getParentActivity() != null) {
                                boolean z3 = !ut6Var3.I;
                                ut6Var3.I = z3;
                                ((gk2) view2).c(z3, true);
                                if (ut6Var3.getConnectionsManager().isTestBackend() != ut6Var3.I) {
                                    ut6Var3.getConnectionsManager().switchBackend(false);
                                }
                                tt6Var.r();
                                return;
                            }
                            return;
                        default:
                            g23 g23Var = new g23(tt6Var.K, true);
                            g23Var.r = new pt6(tt6Var);
                            tt6Var.k0.presentFragment(g23Var);
                            return;
                    }
                }
            });
        }
        if (i3 > 0 && !cm.P1()) {
            View space = new Space(context);
            space.setMinimumHeight(cm.M(i3));
            addView(space, zdf.o(-2, -2));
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
                    String i0 = on6.i0(2131750475, obj.d);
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
            pj4.g(e, true);
        }
        Collections.sort(this.K, Comparator$CC.comparing(new m10((byte) 10)));
        try {
            TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
        ConnectionsManager.getInstance(ut6Var.getAccountInstance().a).sendRequest(new TLRPC.TL_help_getNearestDc(), new i24(this, hashMap, (byte) 22), 10);
        if (this.a.length() == 0) {
            setCountryButtonText(null);
            this.b.setHintText((String) null);
            this.I = (byte) 1;
        }
        if (this.a.length() != 0) {
            this.b.requestFocus();
            rt6 rt6Var3 = this.b;
            rt6Var3.setSelection(rt6Var3.length());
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
        loadAnimation.setInterpolator(ry3.e);
        this.d.setOutAnimation(loadAnimation);
        CharSequence text = this.d.getCurrentView().getText();
        f5c f5cVar = this.d;
        if ((!TextUtils.isEmpty(charSequence) || !TextUtils.isEmpty(text)) && !Objects.equals(text, charSequence)) {
            z = true;
        } else {
            z = false;
        }
        f5cVar.a(charSequence, z, false);
        l98 l98Var = this.e;
        if (charSequence != null) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        l98Var.b(f, f, true);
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
        if (i == v18.n4) {
            this.d.getCurrentView().invalidate();
            return;
        }
        int i5 = v18.K2;
        if (i == i5) {
            ut6 ut6Var = this.k0;
            i3 = ((e) ut6Var).currentAccount;
            if (i2 == i3 && this.c0) {
                this.c0 = false;
                i4 = ((e) ut6Var).currentAccount;
                v18.f(i4).n(this, i5);
                if (o()) {
                    s();
                }
            }
        }
    }

    @Override
    public final void e() {
        int i;
        fk7 fk7Var = this.j0;
        if (fk7Var != null) {
            fk7Var.run();
            this.j0 = null;
        }
        this.d0 = true;
        if (this.c0) {
            this.c0 = false;
            i = ((e) this.k0).currentAccount;
            v18.f(i).n(this, v18.K2);
        }
        CancellationTokenSource cancellationTokenSource = this.e0;
        if (cancellationTokenSource != null) {
            cancellationTokenSource.cancel();
            this.e0 = null;
        }
        ee eeVar = this.f0;
        if (eeVar != null) {
            eeVar.dismiss();
            this.f0 = null;
        }
        ee eeVar2 = this.g0;
        if (eeVar2 != null) {
            eeVar2.dismiss();
            this.g0 = null;
        }
    }

    @Override
    public String getHeaderName() {
        return on6.M0(2131742215, "YourPhone");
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
        if (this.k0.getParentActivity() != null && !this.Q && !this.k0.w0) {
            boolean z9 = g31.a;
            pj4.b("sim status = " + ((TelephonyManager) a.b.getSystemService("phone")).getSimState());
            if (this.a.length() != 0 && this.b.length() != 0) {
                String str2 = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
                if (!this.R) {
                    Point point = cm.q;
                    if (point.x > point.y && !this.k0.A1() && this.k0.W.J() > cm.M(20.0f)) {
                        ut6 ut6Var = this.k0;
                        ut6Var.X = new jt6(this, (byte) 1);
                        cm.w1(ut6Var.fragmentView);
                        return;
                    }
                    ut6 ut6Var2 = this.k0;
                    Context context = this.k0.fragmentView.getContext();
                    ut6 ut6Var3 = this.k0;
                    ut6Var2.f0 = new it6(context, (ViewGroup) ut6Var3.fragmentView, ut6Var3.R, str2, new ah3(this));
                    it6 it6Var = this.k0.f0;
                    it6Var.getClass();
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
                    duration.addListener(new ht6(it6Var, (byte) 0));
                    duration.addUpdateListener(new et6(it6Var, (byte) 1));
                    duration.setInterpolator(i83.f);
                    duration.start();
                    return;
                }
                this.R = false;
                it6 it6Var2 = this.k0.f0;
                if (it6Var2 != null) {
                    int i3 = it6.J;
                    it6Var2.a();
                }
                boolean O1 = cm.O1();
                if (O1) {
                    if (this.k0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (this.k0.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    int i4 = Build.VERSION.SDK_INT;
                    if (i4 >= 28 && this.k0.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") != 0) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    if (i4 >= 26 && this.k0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") != 0) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    ut6 ut6Var4 = this.k0;
                    z = O1;
                    if (ut6Var4.w) {
                        ut6Var4.r.clear();
                        if (!z3) {
                            this.k0.r.add("android.permission.READ_PHONE_STATE");
                        }
                        if (!z4) {
                            this.k0.r.add("android.permission.CALL_PHONE");
                        }
                        if (!z5) {
                            this.k0.r.add("android.permission.READ_CALL_LOG");
                        }
                        if (!z8 && i4 >= 26) {
                            this.k0.r.add("android.permission.READ_PHONE_NUMBERS");
                        }
                        if (!this.k0.r.isEmpty()) {
                            SharedPreferences e1 = ep7.e1();
                            if (!e1.getBoolean("firstlogin", true) && !this.k0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !this.k0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                                try {
                                    this.k0.getParentActivity().requestPermissions((String[]) this.k0.r.toArray(new String[0]), 6);
                                    return;
                                } catch (Exception e) {
                                    pj4.g(e, true);
                                    return;
                                }
                            }
                            e1.edit().putBoolean("firstlogin", false).commit();
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.k0.getParentActivity());
                            alertDialog$Builder.j(on6.M0(2131751730, "Continue"), null);
                            int i5 = 2131623958;
                            if (!z3 && (!z4 || !z5)) {
                                alertDialog$Builder.a.X = on6.M0(2131754259, "AllowReadCallAndLog");
                            } else if (z4 && z5) {
                                alertDialog$Builder.a.X = on6.M0(2131754260, "AllowReadCall");
                                i5 = 2131624082;
                            } else {
                                alertDialog$Builder.a.X = on6.M0(2131754258, "AllowReadCallLog");
                            }
                            int i6 = j6c.F5;
                            alertDialog$Builder.l(i5, 46, j6c.v0(null, i6, false), null);
                            alertDialog$Builder.m(i6, null);
                            ut6 ut6Var5 = this.k0;
                            ut6Var5.h = ut6Var5.showDialog(alertDialog$Builder.a);
                            this.R = true;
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
                if (this.I == z2) {
                    this.k0.H1(on6.M0(2131745674, null), on6.M0(2131752093, "ChooseCountry"));
                    this.k0.G1(false, z2);
                    return;
                }
                String str3 = "";
                String i7 = om8.i("" + ((Object) this.a.getText()) + ((Object) this.b.getText()), false);
                ut6 ut6Var6 = this.k0;
                if (ut6Var6.J == 0 && (ut6Var6.getParentActivity() instanceof LaunchActivity)) {
                    for (int i8 = 0; i8 < 4; i8++) {
                        ztc h = ztc.h(i8);
                        if (h.o() && PhoneNumberUtils.compare(i7, h.f().phone)) {
                            boolean isTestBackend = ConnectionsManager.getInstance(i8).isTestBackend();
                            ut6 ut6Var7 = this.k0;
                            if (isTestBackend == ut6Var7.I) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ut6Var7.getParentActivity());
                                alertDialog$Builder2.a.V = on6.M0(2131689472, null);
                                alertDialog$Builder2.a.X = on6.M0(2131754704, "AccountAlreadyLoggedIn");
                                alertDialog$Builder2.j(on6.M0(2131754689, "AccountSwitch"), new rh(this, i8, (byte) 14));
                                alertDialog$Builder2.g(on6.M0(2131747437, "OK"), null);
                                this.k0.showDialog(alertDialog$Builder2.a);
                                this.k0.G1(false, true);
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
                if (this.k0.r0 || TextUtils.isEmpty(g31.f)) {
                    tL_codeSettings.allow_firebase = false;
                }
                ArrayList b = k60.b();
                if (b != null) {
                    for (int i9 = 0; i9 < b.size(); i9++) {
                        if (((TLRPC.TL_auth_authorization) b.get(i9)).future_auth_token != null) {
                            if (tL_codeSettings.logout_tokens == null) {
                                tL_codeSettings.logout_tokens = new ArrayList<>();
                            }
                            boolean z10 = g31.a;
                            pj4.b("login token to check ".concat(new String(((TLRPC.TL_auth_authorization) b.get(i9)).future_auth_token, StandardCharsets.UTF_8)));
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
                        HashSet z1 = this.k0.z1();
                        if (!z1.isEmpty()) {
                            tL_codeSettings.unknown_number = false;
                            tL_codeSettings.current_number = Collection.EL.stream(z1).anyMatch(new gb6(i7, (byte) 1));
                        } else {
                            tL_codeSettings.unknown_number = true;
                            if (ztc.c() > 0) {
                                tL_codeSettings.allow_flashcall = false;
                            } else {
                                tL_codeSettings.current_number = false;
                            }
                        }
                    } catch (Exception e2) {
                        tL_codeSettings.unknown_number = true;
                        pj4.g(e2, true);
                    }
                }
                ut6 ut6Var8 = this.k0;
                if (ut6Var8.J != 2) {
                    i = ((e) ut6Var8).currentAccount;
                    ConnectionsManager.getInstance(i).cleanup(false);
                    TLRPC.TL_auth_sendCode tL_auth_sendCode2 = new TLRPC.TL_auth_sendCode();
                    tL_auth_sendCode2.api_hash = g31.e;
                    tL_auth_sendCode2.api_id = g31.d;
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
                    bundle.putString("ephone", "+" + om8.i(this.a.getText().toString(), false) + " " + om8.i(this.b.getText().toString(), false));
                } catch (Exception e3) {
                    pj4.g(e3, true);
                    bundle.putString("ephone", "+" + i7);
                }
                bundle.putString("phoneFormated", i7);
                c23 c23Var = this.J;
                if (c23Var != null) {
                    bundle.putString("country", c23Var.c);
                }
                this.Q = true;
                re3 re3Var = new re3((byte) 19, false);
                re3Var.d = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
                re3Var.b = this.J;
                re3Var.c = (List) this.M.get(this.a.getText().toString());
                i2 = ((e) this.k0).currentAccount;
                this.k0.J1(ConnectionsManager.getInstance(i2).sendRequest(tL_auth_sendCode3, new hp0(this, bundle, i7, re3Var, tL_auth_sendCode3, (byte) 8), 27), true);
                return;
            }
            ut6.M1(this.f, false);
        }
    }

    @Override
    public final void j() {
        p();
        gk2 gk2Var = this.y;
        if (gk2Var != null) {
            gk2Var.c(this.k0.H, false);
        }
        cm.g3(new jt6(this, (byte) 0), ut6.F0);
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
        ut6 ut6Var = this.k0;
        Activity parentActivity = ut6Var.getParentActivity();
        if (!this.d0 && !this.Q && ut6Var.a == 0 && parentActivity != null && !parentActivity.isFinishing()) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.e().b(this, v18.n4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.e().n(this, v18.n4);
    }

    @Override
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (this.N) {
            this.N = false;
            return;
        }
        this.O = true;
        this.a.setText(((c23) this.K.get(i)).c);
        this.O = false;
    }

    public final void p() {
        boolean z;
        boolean z2;
        boolean z3;
        c23 c23Var;
        if (!this.a0 && this.k0.J == 0) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
                if (cm.O1()) {
                    if (this.k0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 26 && this.k0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") != 0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    ut6 ut6Var = this.k0;
                    if (ut6Var.x && (!z || !z2)) {
                        ut6Var.s.clear();
                        if (!z) {
                            this.k0.s.add("android.permission.READ_PHONE_STATE");
                        }
                        if (!z2 && i >= 26) {
                            this.k0.s.add("android.permission.READ_PHONE_NUMBERS");
                        }
                        if (!this.k0.s.isEmpty()) {
                            this.k0.h0 = true;
                            new ps6(this, new ArrayList(this.k0.s), (byte) 5).run();
                            return;
                        }
                        return;
                    }
                    this.a0 = true;
                    if (!ut6Var.y && z && z2) {
                        this.a.setAlpha(0.0f);
                        this.b.setAlpha(0.0f);
                        String i2 = om8.i(telephonyManager.getLine1Number(), false);
                        if (!TextUtils.isEmpty(i2)) {
                            int i3 = 4;
                            String str = null;
                            if (i2.length() > 4) {
                                while (true) {
                                    if (i3 >= 1) {
                                        String substring = i2.substring(0, i3);
                                        List list = (List) this.L.get(substring);
                                        if (list == null) {
                                            c23Var = null;
                                        } else if (list.size() > 1) {
                                            String string = ep7.e1().getString("phone_code_last_matched_" + substring, null);
                                            c23Var = (c23) list.get(list.size() - 1);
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
                                                    c23 c23Var2 = (c23) obj;
                                                    if (Objects.equals(c23Var2.d, string)) {
                                                        c23Var = c23Var2;
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            c23Var = (c23) list.get(0);
                                        }
                                        if (c23Var != null) {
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
                                rt6 rt6Var = this.b;
                                rt6Var.setSelection(rt6Var.length());
                            }
                        }
                        if (this.b.length() > 0) {
                            AnimatorSet duration = new AnimatorSet().setDuration(300L);
                            rt6 rt6Var2 = this.a;
                            Property property = View.ALPHA;
                            duration.playTogether(ObjectAnimator.ofFloat(rt6Var2, property, 1.0f), ObjectAnimator.ofFloat(this.b, property, 1.0f));
                            duration.start();
                            this.R = true;
                            return;
                        }
                        this.a.setAlpha(1.0f);
                        this.b.setAlpha(1.0f);
                    }
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    public final void q() {
        String str;
        int i;
        String str2 = this.V;
        rt6 rt6Var = this.b;
        if (rt6Var.getText() == null) {
            str = "";
        } else {
            str = rt6Var.getText().toString().replace(" ", "");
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
                int selectionStart = rt6Var.getSelectionStart();
                int selectionEnd = rt6Var.getSelectionEnd();
                if (str5 != null) {
                    str3 = str5.replace('X', '0');
                }
                rt6Var.setHintText(str3);
                rt6Var.setSelection(Math.max(0, Math.min(rt6Var.length(), selectionStart)), Math.max(0, Math.min(rt6Var.length(), selectionEnd)));
                this.W = i;
            }
        } else if (this.W != -1) {
            int selectionStart2 = rt6Var.getSelectionStart();
            int selectionEnd2 = rt6Var.getSelectionEnd();
            rt6Var.setHintText((String) null);
            rt6Var.setSelection(selectionStart2, selectionEnd2);
            this.W = -1;
        }
    }

    public final void r() {
        String country;
        TLRPC.TL_help_getCountriesList tL_help_getCountriesList = new TLRPC.TL_help_getCountriesList();
        if (on6.D0().B != null) {
            country = on6.D0().B.c();
        } else {
            country = Locale.getDefault().getCountry();
        }
        tL_help_getCountriesList.lang_code = country;
        this.k0.getConnectionsManager().sendRequest(tL_help_getCountriesList, new ot6(this, (byte) 0), 10);
    }

    public final void s() {
        int i;
        int i2;
        int i3;
        ut6 ut6Var = this.k0;
        if (ut6Var.J == 0 && !this.b0 && !this.d0 && !ut6Var.h0) {
            i = ((e) ut6Var).currentAccount;
            ep7 s1 = ep7.s1(i);
            if (!s1.I3) {
                if (!this.c0) {
                    this.c0 = true;
                    i2 = ((e) ut6Var).currentAccount;
                    v18.f(i2).a(this, v18.K2);
                    i3 = ((e) ut6Var).currentAccount;
                    ConnectionsManager.getInstance(i3).updateDcSettings();
                    return;
                }
                return;
            }
            this.b0 = true;
            boolean z = g31.j;
            if (z && s1.J3) {
                gp3 gp3Var = new gp3(this, (byte) 26);
                if (!z) {
                    gp3Var.a(Collections.EMPTY_LIST);
                    return;
                }
                qq4 qq4Var = uq4.a;
                if (qq4Var == null) {
                    Object b = aq4.c().b(qq4.class);
                    b.getClass();
                    qq4Var = (qq4) b;
                    uq4.a = qq4Var;
                }
                nqd.b.a("Getting Verification Support Info for all SIM slots", new Object[0]);
                uqd uqdVar = new uqd(ip2.b(0, 1));
                ipd ipdVar = ((nqd) qq4Var).a;
                hj0 hj0Var = ipd.l;
                Log.i(hj0Var.b, hj0Var.b("Requesting verification support info.", new Object[0]));
                e2c b2 = f2c.b();
                b2.c = new lf4[]{c4e.a};
                b2.a = new emd(uqdVar, (byte) 5);
                b2.d = (char) 37303;
                Task e = ipdVar.e(0, b2.a());
                e.getClass();
                Task continueWithTask = e.continueWithTask(new Object());
                continueWithTask.getClass();
                continueWithTask.addOnSuccessListener(new tc((byte) 0), new rq4(gp3Var)).addOnFailureListener(new tc((byte) 0), new rq4(gp3Var));
                return;
            }
            t(false);
        }
    }

    public final void t(final boolean z) {
        boolean z2;
        final int i;
        fk7 fk7Var;
        ut6 ut6Var = this.k0;
        if (ut6Var.J == 0 && Build.VERSION.SDK_INT >= 28 && (z2 = g31.i) && !this.i0) {
            if (z || !this.h0) {
                this.i0 = true;
                this.h0 = true;
                final Context context = getContext();
                i = ((e) ut6Var).currentAccount;
                final nt6 nt6Var = new nt6(this, (byte) 0);
                if (!z2) {
                    fk7Var = null;
                } else {
                    context.getClass();
                    final f63 f63Var = new f63(context, (byte) 0);
                    final boolean[] zArr = new boolean[1];
                    TL_account.initPasskeyLogin initpasskeylogin = new TL_account.initPasskeyLogin();
                    initpasskeylogin.api_id = g31.d;
                    initpasskeylogin.api_hash = g31.e;
                    final Runnable[] runnableArr = {new vw2(i, ConnectionsManager.getInstance(i).sendRequestTyped(initpasskeylogin, new tc((byte) 0), new rvc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            we8.b(zArr, nt6Var, z, f63Var, context, i, runnableArr, (TL_account.passkeyLoginOptions) obj, (TLRPC.TL_error) obj2);
                        }
                    }, 8), (byte) 6)};
                    fk7Var = new fk7(zArr, runnableArr, (byte) 2);
                }
                this.j0 = fk7Var;
            }
        }
    }

    public final void u(String str, c23 c23Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = on6.E0(c23Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new b23((byte) 4), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) c23Var.a);
        setCountryButtonText(m14.m(spannableStringBuilder, this.d.getCurrentView().getPaint().getFontMetricsInt(), false, null, 0));
        this.V = str;
        this.W = -1;
        q();
    }

    @Override
    public final void updateColors() {
        this.c.setTextColor(j6c.v0(null, j6c.A6, false));
        int v0 = j6c.v0(null, j6c.x6, false);
        mi6 mi6Var = this.n;
        mi6Var.setTextColor(v0);
        mi6Var.setLinkTextColor(j6c.v0(null, j6c.Rc, false));
        int i = 0;
        while (true) {
            f5c f5cVar = this.d;
            if (i >= f5cVar.getChildCount()) {
                break;
            }
            TextView textView = (TextView) f5cVar.getChildAt(i);
            textView.setTextColor(j6c.v0(null, j6c.A6, false));
            textView.setHintTextColor(j6c.v0(null, j6c.B6, false));
            i++;
        }
        int i2 = j6c.B6;
        int v02 = j6c.v0(null, i2, false);
        int i3 = this.w;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        ImageView imageView = this.s;
        ut6.u1(imageView, v02, i3, mode);
        this.w = v02;
        int themedColor = this.k0.getThemedColor(j6c.c6);
        ut6.v1(imageView, themedColor, this.x);
        this.x = themedColor;
        int i4 = j6c.A6;
        this.h.setTextColor(j6c.v0(null, i4, false));
        int v03 = j6c.v0(null, i4, false);
        rt6 rt6Var = this.a;
        rt6Var.setTextColor(v03);
        int i5 = j6c.f6;
        rt6Var.setCursorColor(j6c.v0(null, i5, false));
        this.r.setBackgroundColor(j6c.v0(null, j6c.e6, false));
        int v04 = j6c.v0(null, i4, false);
        rt6 rt6Var2 = this.b;
        rt6Var2.setTextColor(v04);
        rt6Var2.setHintTextColor(j6c.v0(null, i2, false));
        rt6Var2.setCursorColor(j6c.v0(null, i5, false));
        gk2 gk2Var = this.y;
        if (gk2Var != null) {
            int i6 = j6c.S6;
            int i7 = j6c.Q6;
            int i8 = j6c.R6;
            CheckBoxSquare checkBoxSquare = gk2Var.n;
            if (checkBoxSquare != null) {
                checkBoxSquare.s = i6;
                checkBoxSquare.w = i7;
                checkBoxSquare.x = i8;
                checkBoxSquare.invalidate();
            }
            gk2Var.g();
        }
        gk2 gk2Var2 = this.H;
        if (gk2Var2 != null) {
            int i9 = j6c.S6;
            int i10 = j6c.Q6;
            int i11 = j6c.R6;
            CheckBoxSquare checkBoxSquare2 = gk2Var2.n;
            if (checkBoxSquare2 != null) {
                checkBoxSquare2.s = i9;
                checkBoxSquare2.w = i10;
                checkBoxSquare2.x = i11;
                checkBoxSquare2.invalidate();
            }
            gk2Var2.g();
        }
        this.f.f();
        this.e.f();
    }

    @Override
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
