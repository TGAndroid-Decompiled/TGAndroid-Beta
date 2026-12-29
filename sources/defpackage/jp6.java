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
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxSquare;
import org.telegram.ui.LaunchActivity;
public final class jp6 extends axa implements AdapterView.OnItemSelectedListener, ax7 {
    public static final int n0 = 0;
    public final oi2 H;
    public byte I;
    public d03 J;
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
    public final hp6 a;
    public String a0;
    public final hp6 b;
    public boolean b0;
    public final TextView c;
    public boolean c0;
    public final vke d;
    public boolean d0;
    public final w48 e;
    public boolean e0;
    public final w48 f;
    public boolean f0;
    public CancellationTokenSource g0;
    public final TextView h;
    public ze h0;
    public ze i0;
    public boolean j0;
    public boolean k0;
    public kf7 l0;
    public final kp6 m0;
    public final od6 n;
    public final View r;
    public final ImageView s;
    public int w;
    public int x;
    public final oi2 y;

    public jp6(kp6 kp6Var, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        this.m0 = kp6Var;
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
        eu2.t(textView, 1, 18.0f);
        if (kp6Var.J == 2) {
            i = 2131752481;
        } else {
            i = 2131742117;
        }
        textView.setText(fj6.M0(i, null));
        textView.setGravity(17);
        textView.setLineSpacing(nm.M(2.0f), 1.0f);
        addView(textView, euh.d(-1, -2.0f, 1, 32.0f, 0.0f, 32.0f, 0.0f));
        textView.setOnClickListener(new wy5(this, context, (byte) 13));
        od6 od6Var = new od6(context, null);
        this.n = od6Var;
        if (kp6Var.J == 2) {
            i2 = 2131752482;
        } else {
            i2 = 2131744327;
        }
        od6Var.setText(fj6.M0(i2, null));
        od6Var.setTextSize(1, 14.0f);
        od6Var.setGravity(17);
        od6Var.setLineSpacing(nm.M(2.0f), 1.0f);
        addView(od6Var, euh.t(-1, -2, 1, 32, 8, 32, 0));
        ?? viewSwitcher = new ViewSwitcher(context);
        this.d = viewSwitcher;
        viewSwitcher.setFactory(new vn3(context, (byte) 1));
        Animation loadAnimation = AnimationUtils.loadAnimation(context, 2130772019);
        loadAnimation.setInterpolator(tw3.e);
        viewSwitcher.setInAnimation(loadAnimation);
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setImageResource(2131232204);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.addView((View) viewSwitcher, euh.m(1.0f, 0, -2, 0, 0, 0));
        linearLayout.addView(imageView, euh.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
        w48 w48Var = new w48(context, null);
        this.e = w48Var;
        w48Var.setText(fj6.M0(2131751677, null));
        w48Var.addView(linearLayout, euh.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        w48Var.setForceUseCenter(true);
        w48Var.setFocusable(true);
        w48Var.setContentDescription(fj6.M0(2131751677, null));
        w48Var.setOnFocusChangeListener(new lu0(this, (byte) 13));
        addView(w48Var, euh.k(16.0f, 24.0f, 16.0f, 14.0f, -1, 58));
        w48Var.setOnClickListener(new View.OnClickListener(this) {
            public final jp6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                v41 v41Var;
                String str;
                int i5;
                int i6;
                byte b = r2;
                jp6 jp6Var = this.b;
                switch (b) {
                    case 0:
                        kp6 kp6Var2 = jp6Var.m0;
                        if (kp6Var2.getParentActivity() != null) {
                            boolean z = !kp6Var2.H;
                            kp6Var2.H = z;
                            ((oi2) view).c(z, true);
                            boolean z2 = kp6Var2.H;
                            tx5 tx5Var = kp6Var2.d0;
                            if (z2) {
                                v41Var = new v41(tx5Var, null);
                                str = "SyncContactsOn";
                                i5 = 2131743705;
                                i6 = 2131623992;
                            } else {
                                v41Var = new v41(tx5Var, null);
                                str = "SyncContactsOff";
                                i5 = 2131743706;
                                i6 = 2131623991;
                            }
                            eu2.v(str, i5, v41Var, i6, 36);
                            return;
                        }
                        return;
                    case 1:
                        kp6 kp6Var3 = jp6Var.m0;
                        if (kp6Var3.getParentActivity() != null) {
                            boolean z3 = !kp6Var3.I;
                            kp6Var3.I = z3;
                            ((oi2) view).c(z3, true);
                            if (kp6Var3.getConnectionsManager().isTestBackend() != kp6Var3.I) {
                                kp6Var3.getConnectionsManager().switchBackend(false);
                                mk7 messagesController = kp6Var3.getMessagesController();
                                messagesController.getConnectionsManager().sendRequest(new TLMethod<>(), new re7(messagesController, (byte) 25), 10);
                            }
                            jp6Var.s();
                            return;
                        }
                        return;
                    default:
                        h03 h03Var = new h03(jp6Var.K, true);
                        h03Var.r = new fp6(jp6Var);
                        jp6Var.m0.presentFragment(h03Var);
                        return;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        w48 w48Var2 = new w48(context, null);
        this.f = w48Var2;
        w48Var2.addView(linearLayout2, euh.d(-1, -2.0f, 16, 16.0f, 8.0f, 16.0f, 8.0f));
        w48Var2.setText(fj6.M0(2131746822, null));
        addView(w48Var2, euh.k(16.0f, 8.0f, 16.0f, 8.0f, -1, 58));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setText("+");
        textView2.setTextSize(1, 16.0f);
        textView2.setFocusable(false);
        linearLayout2.addView(textView2, euh.o(-2, -2));
        hp6 hp6Var = new hp6(this, context, (byte) 0);
        this.a = hp6Var;
        hp6Var.setInputType(3);
        hp6Var.setCursorSize(nm.M(20.0f));
        hp6Var.setCursorWidth(1.5f);
        hp6Var.setPadding(nm.M(10.0f), 0, 0, 0);
        hp6Var.setTextSize(1, 16.0f);
        hp6Var.setMaxLines(1);
        hp6Var.setGravity(19);
        hp6Var.setImeOptions(268435461);
        hp6Var.setBackground(null);
        hp6Var.setShowSoftInputOnFocus(nm.E1());
        hp6Var.setContentDescription(fj6.M0(2131748346, null));
        linearLayout2.addView(hp6Var, euh.k(-9.0f, 0.0f, 0.0f, 0.0f, 55, 36));
        hp6Var.addTextChangedListener(new i25(this, (byte) 8));
        hp6Var.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final jp6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i5, KeyEvent keyEvent) {
                byte b = r2;
                jp6 jp6Var = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 5) {
                            return false;
                        }
                        zo6 zo6Var = jp6Var.m0.f0;
                        if (zo6Var != null) {
                            zo6Var.h.callOnClick();
                        } else {
                            jp6Var.h(null);
                        }
                        return true;
                    default:
                        hp6 hp6Var2 = jp6Var.b;
                        if (i5 != 5) {
                            return false;
                        }
                        hp6Var2.requestFocus();
                        hp6Var2.setSelection(hp6Var2.length());
                        return true;
                }
            }
        });
        View view = new View(context);
        this.r = view;
        LinearLayout.LayoutParams k = euh.k(4.0f, 8.0f, 12.0f, 8.0f, 0, -1);
        k.width = Math.max(2, nm.M(0.5f));
        linearLayout2.addView(view, k);
        hp6 hp6Var2 = new hp6(this, context, (byte) 1);
        this.b = hp6Var2;
        hp6Var2.setInputType(3);
        hp6Var2.setPadding(0, 0, 0, 0);
        hp6Var2.setCursorSize(nm.M(20.0f));
        hp6Var2.setCursorWidth(1.5f);
        hp6Var2.setTextSize(1, 16.0f);
        hp6Var2.setMaxLines(1);
        hp6Var2.setGravity(19);
        hp6Var2.setImeOptions(268435461);
        hp6Var2.setBackground(null);
        hp6Var2.setShowSoftInputOnFocus(nm.E1());
        hp6Var2.setContentDescription(fj6.M0(2131746822, null));
        linearLayout2.addView(hp6Var2, euh.c(36.0f, -1));
        hp6Var2.addTextChangedListener(new ul2(this, (byte) 1));
        hp6Var2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final jp6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i5, KeyEvent keyEvent) {
                byte b = r2;
                jp6 jp6Var = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 5) {
                            return false;
                        }
                        zo6 zo6Var = jp6Var.m0.f0;
                        if (zo6Var != null) {
                            zo6Var.h.callOnClick();
                        } else {
                            jp6Var.h(null);
                        }
                        return true;
                    default:
                        hp6 hp6Var22 = jp6Var.b;
                        if (i5 != 5) {
                            return false;
                        }
                        hp6Var22.requestFocus();
                        hp6Var22.setSelection(hp6Var22.length());
                        return true;
                }
            }
        });
        int i5 = 56;
        if (kp6Var.y && kp6Var.J == 0) {
            oi2 oi2Var = new oi2(context, 2);
            this.y = oi2Var;
            oi2Var.e(fj6.M0(2131743713, "SyncContacts"), "", kp6Var.H, false, false);
            if (fj6.a0 && nm.Q1()) {
                i4 = 56;
            } else {
                i4 = 0;
            }
            addView(oi2Var, euh.t(-2, -1, 51, 16, 0, 16 + i4, 0));
            oi2Var.setOnClickListener(new View.OnClickListener(this) {
                public final jp6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    v41 v41Var;
                    String str;
                    int i52;
                    int i6;
                    byte b = r2;
                    jp6 jp6Var = this.b;
                    switch (b) {
                        case 0:
                            kp6 kp6Var2 = jp6Var.m0;
                            if (kp6Var2.getParentActivity() != null) {
                                boolean z = !kp6Var2.H;
                                kp6Var2.H = z;
                                ((oi2) view2).c(z, true);
                                boolean z2 = kp6Var2.H;
                                tx5 tx5Var = kp6Var2.d0;
                                if (z2) {
                                    v41Var = new v41(tx5Var, null);
                                    str = "SyncContactsOn";
                                    i52 = 2131743705;
                                    i6 = 2131623992;
                                } else {
                                    v41Var = new v41(tx5Var, null);
                                    str = "SyncContactsOff";
                                    i52 = 2131743706;
                                    i6 = 2131623991;
                                }
                                eu2.v(str, i52, v41Var, i6, 36);
                                return;
                            }
                            return;
                        case 1:
                            kp6 kp6Var3 = jp6Var.m0;
                            if (kp6Var3.getParentActivity() != null) {
                                boolean z3 = !kp6Var3.I;
                                kp6Var3.I = z3;
                                ((oi2) view2).c(z3, true);
                                if (kp6Var3.getConnectionsManager().isTestBackend() != kp6Var3.I) {
                                    kp6Var3.getConnectionsManager().switchBackend(false);
                                    mk7 messagesController = kp6Var3.getMessagesController();
                                    messagesController.getConnectionsManager().sendRequest(new TLMethod<>(), new re7(messagesController, (byte) 25), 10);
                                }
                                jp6Var.s();
                                return;
                            }
                            return;
                        default:
                            h03 h03Var = new h03(jp6Var.K, true);
                            h03Var.r = new fp6(jp6Var);
                            jp6Var.m0.presentFragment(h03Var);
                            return;
                    }
                }
            });
            i3 = 48;
        } else {
            i3 = 72;
        }
        boolean z = z21.a;
        if (kp6Var.J == 0) {
            oi2 oi2Var2 = new oi2(context, 2);
            this.H = oi2Var2;
            String M0 = fj6.M0(2131751529, null);
            boolean isTestBackend = kp6Var.getConnectionsManager().isTestBackend();
            kp6Var.I = isTestBackend;
            oi2Var2.e(M0, "", isTestBackend, false, false);
            addView(oi2Var2, euh.t(-2, -1, 51, 16, 0, 16 + ((fj6.a0 && nm.Q1()) ? i5 : 0), 0));
            i3 -= 24;
            oi2Var2.setOnClickListener(new View.OnClickListener(this) {
                public final jp6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    v41 v41Var;
                    String str;
                    int i52;
                    int i6;
                    byte b = r2;
                    jp6 jp6Var = this.b;
                    switch (b) {
                        case 0:
                            kp6 kp6Var2 = jp6Var.m0;
                            if (kp6Var2.getParentActivity() != null) {
                                boolean z2 = !kp6Var2.H;
                                kp6Var2.H = z2;
                                ((oi2) view2).c(z2, true);
                                boolean z22 = kp6Var2.H;
                                tx5 tx5Var = kp6Var2.d0;
                                if (z22) {
                                    v41Var = new v41(tx5Var, null);
                                    str = "SyncContactsOn";
                                    i52 = 2131743705;
                                    i6 = 2131623992;
                                } else {
                                    v41Var = new v41(tx5Var, null);
                                    str = "SyncContactsOff";
                                    i52 = 2131743706;
                                    i6 = 2131623991;
                                }
                                eu2.v(str, i52, v41Var, i6, 36);
                                return;
                            }
                            return;
                        case 1:
                            kp6 kp6Var3 = jp6Var.m0;
                            if (kp6Var3.getParentActivity() != null) {
                                boolean z3 = !kp6Var3.I;
                                kp6Var3.I = z3;
                                ((oi2) view2).c(z3, true);
                                if (kp6Var3.getConnectionsManager().isTestBackend() != kp6Var3.I) {
                                    kp6Var3.getConnectionsManager().switchBackend(false);
                                    mk7 messagesController = kp6Var3.getMessagesController();
                                    messagesController.getConnectionsManager().sendRequest(new TLMethod<>(), new re7(messagesController, (byte) 25), 10);
                                }
                                jp6Var.s();
                                return;
                            }
                            return;
                        default:
                            h03 h03Var = new h03(jp6Var.K, true);
                            h03Var.r = new fp6(jp6Var);
                            jp6Var.m0.presentFragment(h03Var);
                            return;
                    }
                }
            });
        }
        if (i3 > 0 && !nm.Q1()) {
            View space = new Space(context);
            space.setMinimumHeight(nm.M(i3));
            addView(space, euh.o(-2, -2));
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
                    String i0 = fj6.i0(2131750439, obj.d);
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
            ug4.g(e, true);
        }
        Collections.sort(this.K, Comparator$CC.comparing(new v10((byte) 10)));
        try {
            TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
        ConnectionsManager.getInstance(kp6Var.getAccountInstance().a).sendRequest(new cnd((byte) 25), new j04(this, hashMap, (byte) 23), 10);
        if (this.a.length() == 0) {
            setCountryButtonText(null);
            this.b.setHintText((String) null);
            this.I = (byte) 1;
        }
        if (this.a.length() != 0) {
            this.b.requestFocus();
            hp6 hp6Var3 = this.b;
            hp6Var3.setSelection(hp6Var3.length());
        } else {
            this.a.requestFocus();
        }
        s();
    }

    public static void n(jp6 jp6Var, String str) {
        jp6Var.setCountryButtonText(str);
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
        loadAnimation.setInterpolator(tw3.e);
        this.d.setOutAnimation(loadAnimation);
        CharSequence text = this.d.getCurrentView().getText();
        vke vkeVar = this.d;
        if ((!TextUtils.isEmpty(charSequence) || !TextUtils.isEmpty(text)) && !Objects.equals(text, charSequence)) {
            z = true;
        } else {
            z = false;
        }
        vkeVar.a(charSequence, z, false);
        w48 w48Var = this.e;
        if (charSequence != null) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        w48Var.b(f, f, true);
    }

    @Override
    public final boolean a() {
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        if (i == ex7.r4) {
            this.d.getCurrentView().invalidate();
            return;
        }
        int i5 = ex7.K2;
        if (i == i5) {
            kp6 kp6Var = this.m0;
            i3 = ((e) kp6Var).currentAccount;
            if (i2 == i3 && this.e0) {
                this.e0 = false;
                i4 = ((e) kp6Var).currentAccount;
                ex7.f(i4).n(this, i5);
                if (o()) {
                    t();
                }
            }
        }
    }

    @Override
    public final void e() {
        this.Q = false;
    }

    @Override
    public final void f() {
        int i;
        kf7 kf7Var = this.l0;
        if (kf7Var != null) {
            kf7Var.run();
            this.l0 = null;
        }
        this.f0 = true;
        if (this.e0) {
            this.e0 = false;
            i = ((e) this.m0).currentAccount;
            ex7.f(i).n(this, ex7.K2);
        }
        CancellationTokenSource cancellationTokenSource = this.g0;
        if (cancellationTokenSource != null) {
            cancellationTokenSource.cancel();
            this.g0 = null;
        }
        ze zeVar = this.h0;
        if (zeVar != null) {
            zeVar.dismiss();
            this.h0 = null;
        }
        ze zeVar2 = this.i0;
        if (zeVar2 != null) {
            zeVar2.dismiss();
            this.i0 = null;
        }
    }

    @Override
    public String getHeaderName() {
        return fj6.M0(2131742107, "YourPhone");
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
        ArrayList arrayList;
        TLObject tLObject;
        int i;
        int i2;
        jac jacVar;
        TLMethod<?> tLMethod;
        int i3;
        boolean z8;
        if (this.m0.getParentActivity() != null && !this.Q && !this.m0.x0) {
            boolean z9 = z21.a;
            ug4.b("sim status = " + ((TelephonyManager) a.b.getSystemService("phone")).getSimState());
            if (this.a.length() != 0 && this.b.length() != 0) {
                String str2 = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
                if (!this.R) {
                    Point point = nm.q;
                    if (point.x > point.y && !this.m0.H1() && this.m0.W.J() > nm.M(20.0f)) {
                        kp6 kp6Var = this.m0;
                        kp6Var.X = new ap6(this, (byte) 1);
                        nm.x1(kp6Var.fragmentView);
                        return;
                    }
                    kp6 kp6Var2 = this.m0;
                    Context context = this.m0.fragmentView.getContext();
                    kp6 kp6Var3 = this.m0;
                    kp6Var2.f0 = new zo6(context, (ViewGroup) kp6Var3.fragmentView, kp6Var3.R, str2, new be3(this, (byte) 19));
                    zo6 zo6Var = this.m0.f0;
                    zo6Var.getClass();
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
                    duration.addListener(new yo6(zo6Var, (byte) 0));
                    duration.addUpdateListener(new vo6(zo6Var, (byte) 1));
                    duration.setInterpolator(i63.f);
                    duration.start();
                    return;
                }
                this.R = false;
                zo6 zo6Var2 = this.m0.f0;
                if (zo6Var2 != null) {
                    int i4 = zo6.J;
                    zo6Var2.a();
                }
                boolean P1 = nm.P1();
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
                    if (this.m0.w) {
                        z = P1;
                        if (!"888".equals(this.a.getText().toString())) {
                            this.m0.r.clear();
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
                                SharedPreferences g1 = mk7.g1();
                                if (!g1.getBoolean("firstlogin", true) && !this.m0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !this.m0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                                    try {
                                        this.m0.getParentActivity().requestPermissions((String[]) this.m0.r.toArray(new String[0]), 6);
                                        return;
                                    } catch (Exception e) {
                                        ug4.g(e, true);
                                        return;
                                    }
                                }
                                g1.edit().putBoolean("firstlogin", false).commit();
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.m0.getParentActivity());
                                alertDialog$Builder.j(fj6.M0(2131751694, "Continue"), null);
                                int i6 = 2131623958;
                                if (!z3 && (!z4 || !z5)) {
                                    alertDialog$Builder.a.X = fj6.M0(2131754227, "AllowReadCallAndLog");
                                } else if (z4 && z5) {
                                    alertDialog$Builder.a.X = fj6.M0(2131754228, "AllowReadCall");
                                    i6 = 2131624083;
                                } else {
                                    alertDialog$Builder.a.X = fj6.M0(2131754226, "AllowReadCallLog");
                                }
                                int i7 = yle.F5;
                                alertDialog$Builder.l(i6, 46, yle.v0(null, i7, false), null);
                                alertDialog$Builder.m(i7, null);
                                kp6 kp6Var4 = this.m0;
                                kp6Var4.h = kp6Var4.showDialog(alertDialog$Builder.a);
                                this.R = true;
                                return;
                            }
                        }
                    } else {
                        z = P1;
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
                    this.m0.P1(fj6.M0(2131745599, null), fj6.M0(2131752057, "ChooseCountry"));
                    this.m0.O1(false, z2);
                    return;
                }
                String str3 = "";
                String i8 = kh8.i("" + ((Object) this.a.getText()) + ((Object) this.b.getText()), false);
                kp6 kp6Var5 = this.m0;
                if (kp6Var5.J == 0 && (kp6Var5.getParentActivity() instanceof LaunchActivity)) {
                    for (int i9 = 0; i9 < 4; i9++) {
                        t9f h = t9f.h(i9);
                        if (h.o() && PhoneNumberUtils.compare(i8, h.f().phone)) {
                            boolean isTestBackend = ConnectionsManager.getInstance(i9).isTestBackend();
                            kp6 kp6Var6 = this.m0;
                            if (isTestBackend == kp6Var6.I) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(kp6Var6.getParentActivity());
                                alertDialog$Builder2.a.V = fj6.M0(2131689472, null);
                                alertDialog$Builder2.a.X = fj6.M0(2131754704, "AccountAlreadyLoggedIn");
                                alertDialog$Builder2.j(fj6.M0(2131754689, "AccountSwitch"), new oi(this, i9, (byte) 13));
                                alertDialog$Builder2.g(fj6.M0(2131747363, "OK"), null);
                                this.m0.showDialog(alertDialog$Builder2.a);
                                this.m0.O1(false, true);
                                return;
                            }
                        }
                    }
                }
                tzb tzbVar = new tzb();
                if (z && z3 && z4 && z5) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                tzbVar.allow_flashcall = z6;
                if (z && z3) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                tzbVar.allow_missed_call = z7;
                boolean hasServices = b.b.hasServices();
                tzbVar.allow_firebase = hasServices;
                tzbVar.allow_app_hash = hasServices;
                if (this.m0.r0 || TextUtils.isEmpty(z21.f)) {
                    tzbVar.allow_firebase = false;
                }
                ArrayList b = eug.b();
                if (b != null) {
                    for (int i10 = 0; i10 < b.size(); i10++) {
                        if (((d8d) b.get(i10)).future_auth_token != null) {
                            if (tzbVar.logout_tokens == null) {
                                tzbVar.logout_tokens = new ArrayList<>();
                            }
                            boolean z10 = z21.a;
                            ug4.b("login token to check ".concat(new String(((d8d) b.get(i10)).future_auth_token, StandardCharsets.UTF_8)));
                            tzbVar.logout_tokens.add(((d8d) b.get(i10)).future_auth_token);
                            if (tzbVar.logout_tokens.size() >= 20) {
                                break;
                            }
                        }
                    }
                }
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("saved_tokens", 0);
                int i11 = sharedPreferences.getInt("count", 0);
                if (i11 == 0) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList();
                    int i12 = 0;
                    while (i12 < i11) {
                        SharedPreferences sharedPreferences2 = sharedPreferences;
                        SerializedData serializedData = new SerializedData(Utilities.w(sharedPreferences.getString("log_out_token_" + i12, str3)));
                        String str4 = str3;
                        int readInt32 = serializedData.readInt32(true);
                        if (-1012759713 != readInt32) {
                            int i13 = i8d.a;
                            tLObject = null;
                        } else {
                            tLObject = new TLObject();
                        }
                        int i14 = i12;
                        int i15 = i11;
                        i8d i8dVar = (i8d) TLObject.TLdeserialize("auth.loggedOut", tLObject, (InputSerializedData) serializedData, readInt32, true);
                        if (i8dVar != null) {
                            arrayList.add(i8dVar);
                        }
                        i12 = i14 + 1;
                        sharedPreferences = sharedPreferences2;
                        str3 = str4;
                        i11 = i15;
                    }
                }
                if (arrayList != null) {
                    for (int i16 = 0; i16 < arrayList.size(); i16++) {
                        ArrayList<byte[]> arrayList2 = tzbVar.logout_tokens;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList<>();
                            tzbVar.logout_tokens = arrayList2;
                        }
                        arrayList2.add(((i8d) arrayList.get(i16)).future_auth_token);
                        if (tzbVar.logout_tokens.size() >= 20) {
                            break;
                        }
                    }
                    SharedPreferences sharedPreferences3 = a.b.getSharedPreferences("saved_tokens", 0);
                    ArrayList arrayList3 = new ArrayList();
                    sharedPreferences3.edit().clear().apply();
                    System.currentTimeMillis();
                    for (int i17 = 0; i17 < Math.min(20, arrayList.size()); i17++) {
                        arrayList3.add((i8d) arrayList.get(i17));
                    }
                    if (arrayList3.size() > 0) {
                        SharedPreferences.Editor edit = sharedPreferences3.edit();
                        edit.putInt("count", arrayList3.size());
                        for (int i18 = 0; i18 < arrayList3.size(); i18++) {
                            SerializedData serializedData2 = new SerializedData(((i8d) arrayList3.get(i18)).getObjectSize());
                            ((i8d) arrayList3.get(i18)).serializeToStream(serializedData2);
                            edit.putString("log_out_token_" + i18, Utilities.f(serializedData2.toByteArray()));
                        }
                        edit.apply();
                    }
                }
                if (tzbVar.logout_tokens != null) {
                    tzbVar.flags |= 64;
                }
                SharedPreferences sharedPreferences4 = a.b.getSharedPreferences("mainconfig", 0);
                sharedPreferences4.edit().remove("sms_hash_code").apply();
                if (tzbVar.allow_app_hash) {
                    SharedPreferences.Editor edit2 = sharedPreferences4.edit();
                    a.t();
                    edit2.putString("sms_hash", "O2P2z+/jBpJ").apply();
                } else {
                    sharedPreferences4.edit().remove("sms_hash").apply();
                }
                if (tzbVar.allow_flashcall) {
                    try {
                        HashSet G1 = this.m0.G1();
                        if (!G1.isEmpty()) {
                            tzbVar.unknown_number = false;
                            tzbVar.current_number = Collection.EL.stream(G1).anyMatch(new l66(i8, (byte) 1));
                        } else {
                            tzbVar.unknown_number = true;
                            if (t9f.c() > 0) {
                                tzbVar.allow_flashcall = false;
                            } else {
                                tzbVar.current_number = false;
                            }
                        }
                    } catch (Exception e2) {
                        tzbVar.unknown_number = true;
                        ug4.g(e2, true);
                    }
                }
                kp6 kp6Var7 = this.m0;
                if (kp6Var7.J != 2) {
                    i = ((e) kp6Var7).currentAccount;
                    ConnectionsManager.getInstance(i).cleanup(false);
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.api_hash = z21.e;
                    tLMethod2.api_id = z21.d;
                    tLMethod2.phone_number = i8;
                    i2 = ((e) this.m0).currentAccount;
                    yua n = yua.n(i2);
                    if (i8.equals(this.a0) || n.q(i8)) {
                        int i19 = -1;
                        f51 m = t4.m(-1, a.b, i8);
                        if (!m.b && (jacVar = (jac) m.c) != null) {
                            jacVar.fresh = true;
                        } else {
                            Context context2 = a.b;
                            ?? tLObject2 = new TLObject();
                            tLObject2.status = src.simMatchStatusUnsupported;
                            tLObject2.env = t4.n(context2);
                            tLObject2.active_subscription_count = 0;
                            tLObject2.flags |= 16;
                            jacVar = tLObject2;
                        }
                        jacVar.trigger = "login";
                        jacVar.seq = Math.max(System.currentTimeMillis(), n.N + 1);
                        jacVar.check_date = (int) (System.currentTimeMillis() / 1000);
                        n.N = jacVar.seq;
                        jac jacVar2 = (jac) m.c;
                        if (jacVar2 != null && (jacVar2.flags & 2) != 0) {
                            i19 = jacVar2.matched_subscription_id;
                        }
                        n.O = i19;
                        n.P = i8;
                        n.v("login snapshot: ".concat(yua.f(jacVar)));
                        tzbVar.sim_status = jacVar;
                    }
                    tLMethod2.settings = tzbVar;
                    tLMethod = tLMethod2;
                } else {
                    ?? tLMethod3 = new TLMethod();
                    tLMethod3.phone_number = i8;
                    tLMethod3.settings = tzbVar;
                    tLMethod = tLMethod3;
                }
                TLMethod<?> tLMethod4 = tLMethod;
                Bundle bundle = new Bundle();
                bundle.putString("phone", "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText()));
                try {
                    bundle.putString("ephone", "+" + kh8.i(this.a.getText().toString(), false) + " " + kh8.i(this.b.getText().toString(), false));
                } catch (Exception e3) {
                    ug4.g(e3, true);
                    bundle.putString("ephone", "+" + i8);
                }
                bundle.putString("phoneFormated", i8);
                d03 d03Var = this.J;
                if (d03Var != null) {
                    bundle.putString("country", d03Var.c);
                }
                this.Q = true;
                cl2 cl2Var = new cl2((byte) 24, false);
                cl2Var.c = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
                cl2Var.b = this.J;
                cl2Var.d = (List) this.M.get(this.a.getText().toString());
                i3 = ((e) this.m0).currentAccount;
                this.m0.R1(ConnectionsManager.getInstance(i3).sendRequest(tLMethod4, new ip0(this, bundle, i8, cl2Var, tzbVar, tLMethod4, (byte) 2), 27), true);
                return;
            }
            kp6.U1(this.f, false);
        }
    }

    @Override
    public final void j() {
        q();
        oi2 oi2Var = this.y;
        if (oi2Var != null) {
            oi2Var.c(this.m0.H, false);
        }
        nm.i3(new ap6(this, (byte) 0), kp6.G0);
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
        kp6 kp6Var = this.m0;
        Activity parentActivity = kp6Var.getParentActivity();
        if (!this.f0 && !this.Q && kp6Var.a == 0 && parentActivity != null && !parentActivity.isFinishing()) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ex7.e().b(this, ex7.r4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.e().n(this, ex7.r4);
    }

    @Override
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (this.N) {
            this.N = false;
            return;
        }
        this.O = true;
        this.a.setText(((d03) this.K.get(i)).c);
        this.O = false;
    }

    public final void q() {
        boolean z;
        boolean z2;
        boolean z3;
        d03 d03Var;
        if (!this.c0 && this.m0.J == 0) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
                if (nm.P1()) {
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
                    kp6 kp6Var = this.m0;
                    if (kp6Var.x && (!z || !z2)) {
                        kp6Var.s.clear();
                        if (!z) {
                            this.m0.s.add("android.permission.READ_PHONE_STATE");
                        }
                        if (!z2 && i >= 26) {
                            this.m0.s.add("android.permission.READ_PHONE_NUMBERS");
                        }
                        if (!this.m0.s.isEmpty()) {
                            this.m0.h0 = true;
                            new dn6(this, new ArrayList(this.m0.s), (byte) 9).run();
                            return;
                        }
                        return;
                    }
                    this.c0 = true;
                    if (!kp6Var.y && z && z2) {
                        this.a.setAlpha(0.0f);
                        this.b.setAlpha(0.0f);
                        String i2 = kh8.i(telephonyManager.getLine1Number(), false);
                        if (!TextUtils.isEmpty(i2)) {
                            int i3 = 4;
                            String str = null;
                            if (i2.length() > 4) {
                                while (true) {
                                    if (i3 >= 1) {
                                        String substring = i2.substring(0, i3);
                                        List list = (List) this.L.get(substring);
                                        if (list == null) {
                                            d03Var = null;
                                        } else if (list.size() > 1) {
                                            String string = mk7.g1().getString("phone_code_last_matched_" + substring, null);
                                            d03Var = (d03) list.get(list.size() - 1);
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
                                                    d03 d03Var2 = (d03) obj;
                                                    if (Objects.equals(d03Var2.d, string)) {
                                                        d03Var = d03Var2;
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            d03Var = (d03) list.get(0);
                                        }
                                        if (d03Var != null) {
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
                                hp6 hp6Var = this.b;
                                hp6Var.setSelection(hp6Var.length());
                            }
                        }
                        if (this.b.length() > 0) {
                            AnimatorSet duration = new AnimatorSet().setDuration(300L);
                            hp6 hp6Var2 = this.a;
                            Property property = View.ALPHA;
                            duration.playTogether(ObjectAnimator.ofFloat(hp6Var2, property, 1.0f), ObjectAnimator.ofFloat(this.b, property, 1.0f));
                            duration.start();
                            this.R = true;
                            return;
                        }
                        this.a.setAlpha(1.0f);
                        this.b.setAlpha(1.0f);
                    }
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    public final void r() {
        String str;
        int i;
        String str2 = this.V;
        hp6 hp6Var = this.b;
        if (hp6Var.getText() == null) {
            str = "";
        } else {
            str = hp6Var.getText().toString().replace(" ", "");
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
                int selectionStart = hp6Var.getSelectionStart();
                int selectionEnd = hp6Var.getSelectionEnd();
                if (str5 != null) {
                    str3 = str5.replace('X', '0');
                }
                hp6Var.setHintText(str3);
                hp6Var.setSelection(Math.max(0, Math.min(hp6Var.length(), selectionStart)), Math.max(0, Math.min(hp6Var.length(), selectionEnd)));
                this.W = i;
            }
        } else if (this.W != -1) {
            int selectionStart2 = hp6Var.getSelectionStart();
            int selectionEnd2 = hp6Var.getSelectionEnd();
            hp6Var.setHintText((String) null);
            hp6Var.setSelection(selectionStart2, selectionEnd2);
            this.W = -1;
        }
    }

    public final void s() {
        String country;
        ?? tLMethod = new TLMethod();
        if (fj6.D0().B != null) {
            country = fj6.D0().B.c();
        } else {
            country = Locale.getDefault().getCountry();
        }
        tLMethod.lang_code = country;
        this.m0.getConnectionsManager().sendRequest(tLMethod, new ep6(this, (byte) 0), 10);
    }

    public final void t() {
        int i;
        int i2;
        int i3;
        kp6 kp6Var = this.m0;
        if (kp6Var.J == 0 && !this.d0 && !this.f0 && !kp6Var.h0) {
            i = ((e) kp6Var).currentAccount;
            mk7 w1 = mk7.w1(i);
            if (!w1.I3) {
                if (!this.e0) {
                    this.e0 = true;
                    i2 = ((e) kp6Var).currentAccount;
                    ex7.f(i2).a(this, ex7.K2);
                    i3 = ((e) kp6Var).currentAccount;
                    ConnectionsManager.getInstance(i3).updateDcSettings();
                    return;
                }
                return;
            }
            this.d0 = true;
            boolean z = z21.j;
            if (z && w1.J3) {
                fn3 fn3Var = new fn3(this, (byte) 27);
                if (!z) {
                    fn3Var.a(Collections.EMPTY_LIST);
                    return;
                }
                un4 un4Var = yn4.a;
                if (un4Var == null) {
                    Object b = en4.c().b(un4.class);
                    b.getClass();
                    un4Var = (un4) b;
                    yn4.a = un4Var;
                }
                l6g.b.a("Getting Verification Support Info for all SIM slots", new Object[0]);
                s6g s6gVar = new s6g(on2.b(0, 1));
                g5g g5gVar = ((l6g) un4Var).a;
                lj0 lj0Var = g5g.l;
                Log.i(lj0Var.b, lj0Var.b("Requesting verification support info.", new Object[0]));
                the b2 = uhe.b();
                b2.c = new tc4[]{akg.a};
                b2.a = new nhf(s6gVar, (byte) 16);
                b2.d = (char) 37303;
                Task e = g5gVar.e(0, b2.a());
                e.getClass();
                Task continueWithTask = e.continueWithTask(new Object());
                continueWithTask.getClass();
                continueWithTask.addOnSuccessListener(new lc((byte) 0), new vn4(fn3Var)).addOnFailureListener(new lc((byte) 0), new vn4(fn3Var));
                return;
            }
            u(false);
        }
    }

    public final void u(final boolean z) {
        boolean z2;
        final int i;
        kf7 kf7Var;
        kp6 kp6Var = this.m0;
        if (kp6Var.J == 0 && Build.VERSION.SDK_INT >= 28 && (z2 = z21.i) && !this.k0) {
            if (z || !this.j0) {
                this.k0 = true;
                this.j0 = true;
                final Context context = getContext();
                i = ((e) kp6Var).currentAccount;
                final dp6 dp6Var = new dp6(this, (byte) 0);
                if (!z2) {
                    kf7Var = null;
                } else {
                    context.getClass();
                    final e43 e43Var = new e43(context);
                    final boolean[] zArr = new boolean[1];
                    ?? tLMethod = new TLMethod();
                    tLMethod.api_id = z21.d;
                    tLMethod.api_hash = z21.e;
                    final Runnable[] runnableArr = {new ev2(i, ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new lc((byte) 0), new nbf() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            ca8.b(zArr, dp6Var, z, e43Var, context, i, runnableArr, (j8d) obj, (TLRPC.TL_error) obj2);
                        }
                    }, 8), (byte) 6)};
                    kf7Var = new kf7(zArr, runnableArr, (byte) 2);
                }
                this.l0 = kf7Var;
            }
        }
    }

    @Override
    public final void updateColors() {
        this.c.setTextColor(yle.v0(null, yle.A6, false));
        int v0 = yle.v0(null, yle.x6, false);
        od6 od6Var = this.n;
        od6Var.setTextColor(v0);
        od6Var.setLinkTextColor(yle.v0(null, yle.Rc, false));
        int i = 0;
        while (true) {
            vke vkeVar = this.d;
            if (i >= vkeVar.getChildCount()) {
                break;
            }
            TextView textView = (TextView) vkeVar.getChildAt(i);
            textView.setTextColor(yle.v0(null, yle.A6, false));
            textView.setHintTextColor(yle.v0(null, yle.B6, false));
            i++;
        }
        int i2 = yle.B6;
        int v02 = yle.v0(null, i2, false);
        int i3 = this.w;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        ImageView imageView = this.s;
        kp6.B1(imageView, v02, i3, mode);
        this.w = v02;
        int themedColor = this.m0.getThemedColor(yle.c6);
        kp6.C1(imageView, themedColor, this.x);
        this.x = themedColor;
        int i4 = yle.A6;
        this.h.setTextColor(yle.v0(null, i4, false));
        int v03 = yle.v0(null, i4, false);
        hp6 hp6Var = this.a;
        hp6Var.setTextColor(v03);
        int i5 = yle.f6;
        hp6Var.setCursorColor(yle.v0(null, i5, false));
        this.r.setBackgroundColor(yle.v0(null, yle.e6, false));
        int v04 = yle.v0(null, i4, false);
        hp6 hp6Var2 = this.b;
        hp6Var2.setTextColor(v04);
        hp6Var2.setHintTextColor(yle.v0(null, i2, false));
        hp6Var2.setCursorColor(yle.v0(null, i5, false));
        oi2 oi2Var = this.y;
        if (oi2Var != null) {
            int i6 = yle.S6;
            int i7 = yle.Q6;
            int i8 = yle.R6;
            CheckBoxSquare checkBoxSquare = oi2Var.n;
            if (checkBoxSquare != null) {
                checkBoxSquare.s = i6;
                checkBoxSquare.w = i7;
                checkBoxSquare.x = i8;
                checkBoxSquare.invalidate();
            }
            oi2Var.g();
        }
        oi2 oi2Var2 = this.H;
        if (oi2Var2 != null) {
            int i9 = yle.S6;
            int i10 = yle.Q6;
            int i11 = yle.R6;
            CheckBoxSquare checkBoxSquare2 = oi2Var2.n;
            if (checkBoxSquare2 != null) {
                checkBoxSquare2.s = i9;
                checkBoxSquare2.w = i10;
                checkBoxSquare2.x = i11;
                checkBoxSquare2.invalidate();
            }
            oi2Var2.g();
        }
        this.f.f();
        this.e.f();
    }

    public final void v(String str, d03 d03Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = fj6.E0(d03Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new c03((byte) 4), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) d03Var.a);
        setCountryButtonText(oz3.m(spannableStringBuilder, this.d.getCurrentView().getPaint().getFontMetricsInt(), false, null, 0));
        this.V = str;
        this.W = -1;
        r();
    }

    @Override
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
