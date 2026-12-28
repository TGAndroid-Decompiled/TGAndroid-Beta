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
public final class oo6 extends fva implements AdapterView.OnItemSelectedListener, uv7 {
    public static final int n0 = 0;
    public final ni2 H;
    public byte I;
    public b03 J;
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
    public final mo6 a;
    public String a0;
    public final mo6 b;
    public boolean b0;
    public final TextView c;
    public boolean c0;
    public final xhe d;
    public boolean d0;
    public final f38 e;
    public boolean e0;
    public final f38 f;
    public boolean f0;
    public CancellationTokenSource g0;
    public final TextView h;
    public ze h0;
    public ze i0;
    public boolean j0;
    public boolean k0;
    public de7 l0;
    public final po6 m0;
    public final kd6 n;
    public final View r;
    public final ImageView s;
    public int w;
    public int x;
    public final ni2 y;

    public oo6(po6 po6Var, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        this.m0 = po6Var;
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
        du2.t(textView, 1, 18.0f);
        if (po6Var.J == 2) {
            i = 2131752481;
        } else {
            i = 2131742152;
        }
        textView.setText(ki6.M0(i, null));
        textView.setGravity(17);
        textView.setLineSpacing(nm.M(2.0f), 1.0f);
        addView(textView, nqh.d(-1, -2.0f, 1, 32.0f, 0.0f, 32.0f, 0.0f));
        textView.setOnClickListener(new vy5(this, context, (byte) 13));
        kd6 kd6Var = new kd6(context, null);
        this.n = kd6Var;
        if (po6Var.J == 2) {
            i2 = 2131752482;
        } else {
            i2 = 2131744360;
        }
        kd6Var.setText(ki6.M0(i2, null));
        kd6Var.setTextSize(1, 14.0f);
        kd6Var.setGravity(17);
        kd6Var.setLineSpacing(nm.M(2.0f), 1.0f);
        addView(kd6Var, nqh.t(-1, -2, 1, 32, 8, 32, 0));
        ?? viewSwitcher = new ViewSwitcher(context);
        this.d = viewSwitcher;
        viewSwitcher.setFactory(new un3(context, (byte) 1));
        Animation loadAnimation = AnimationUtils.loadAnimation(context, 2130772019);
        loadAnimation.setInterpolator(sw3.e);
        viewSwitcher.setInAnimation(loadAnimation);
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setImageResource(2131232204);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.addView((View) viewSwitcher, nqh.m(1.0f, 0, -2, 0, 0, 0));
        linearLayout.addView(imageView, nqh.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
        f38 f38Var = new f38(context, null);
        this.e = f38Var;
        f38Var.setText(ki6.M0(2131751677, null));
        f38Var.addView(linearLayout, nqh.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        f38Var.setForceUseCenter(true);
        f38Var.setFocusable(true);
        f38Var.setContentDescription(ki6.M0(2131751677, null));
        f38Var.setOnFocusChangeListener(new lu0(this, (byte) 13));
        addView(f38Var, nqh.k(16.0f, 24.0f, 16.0f, 14.0f, -1, 58));
        f38Var.setOnClickListener(new View.OnClickListener(this) {
            public final oo6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                u41 u41Var;
                String str;
                int i5;
                int i6;
                byte b = r2;
                oo6 oo6Var = this.b;
                switch (b) {
                    case 0:
                        po6 po6Var2 = oo6Var.m0;
                        if (po6Var2.getParentActivity() != null) {
                            boolean z = !po6Var2.H;
                            po6Var2.H = z;
                            ((ni2) view).c(z, true);
                            boolean z2 = po6Var2.H;
                            sx5 sx5Var = po6Var2.d0;
                            if (z2) {
                                u41Var = new u41(sx5Var, null);
                                str = "SyncContactsOn";
                                i5 = 2131743739;
                                i6 = 2131623992;
                            } else {
                                u41Var = new u41(sx5Var, null);
                                str = "SyncContactsOff";
                                i5 = 2131743740;
                                i6 = 2131623991;
                            }
                            du2.v(str, i5, u41Var, i6, 36);
                            return;
                        }
                        return;
                    case 1:
                        po6 po6Var3 = oo6Var.m0;
                        if (po6Var3.getParentActivity() != null) {
                            boolean z3 = !po6Var3.I;
                            po6Var3.I = z3;
                            ((ni2) view).c(z3, true);
                            if (po6Var3.getConnectionsManager().isTestBackend() != po6Var3.I) {
                                po6Var3.getConnectionsManager().switchBackend(false);
                                gj7 messagesController = po6Var3.getMessagesController();
                                messagesController.getConnectionsManager().sendRequest(new TLMethod<>(), new ld7(messagesController, (byte) 25), 10);
                            }
                            oo6Var.s();
                            return;
                        }
                        return;
                    default:
                        f03 f03Var = new f03(oo6Var.K, true);
                        f03Var.r = new ko6(oo6Var);
                        oo6Var.m0.presentFragment(f03Var);
                        return;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        f38 f38Var2 = new f38(context, null);
        this.f = f38Var2;
        f38Var2.addView(linearLayout2, nqh.d(-1, -2.0f, 16, 16.0f, 8.0f, 16.0f, 8.0f));
        f38Var2.setText(ki6.M0(2131746855, null));
        addView(f38Var2, nqh.k(16.0f, 8.0f, 16.0f, 8.0f, -1, 58));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setText("+");
        textView2.setTextSize(1, 16.0f);
        textView2.setFocusable(false);
        linearLayout2.addView(textView2, nqh.o(-2, -2));
        mo6 mo6Var = new mo6(this, context, (byte) 0);
        this.a = mo6Var;
        mo6Var.setInputType(3);
        mo6Var.setCursorSize(nm.M(20.0f));
        mo6Var.setCursorWidth(1.5f);
        mo6Var.setPadding(nm.M(10.0f), 0, 0, 0);
        mo6Var.setTextSize(1, 16.0f);
        mo6Var.setMaxLines(1);
        mo6Var.setGravity(19);
        mo6Var.setImeOptions(268435461);
        mo6Var.setBackground(null);
        mo6Var.setShowSoftInputOnFocus(nm.E1());
        mo6Var.setContentDescription(ki6.M0(2131748379, null));
        linearLayout2.addView(mo6Var, nqh.k(-9.0f, 0.0f, 0.0f, 0.0f, 55, 36));
        mo6Var.addTextChangedListener(new h25(this, (byte) 8));
        mo6Var.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final oo6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i5, KeyEvent keyEvent) {
                byte b = r2;
                oo6 oo6Var = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 5) {
                            return false;
                        }
                        eo6 eo6Var = oo6Var.m0.f0;
                        if (eo6Var != null) {
                            eo6Var.h.callOnClick();
                        } else {
                            oo6Var.h(null);
                        }
                        return true;
                    default:
                        mo6 mo6Var2 = oo6Var.b;
                        if (i5 != 5) {
                            return false;
                        }
                        mo6Var2.requestFocus();
                        mo6Var2.setSelection(mo6Var2.length());
                        return true;
                }
            }
        });
        View view = new View(context);
        this.r = view;
        LinearLayout.LayoutParams k = nqh.k(4.0f, 8.0f, 12.0f, 8.0f, 0, -1);
        k.width = Math.max(2, nm.M(0.5f));
        linearLayout2.addView(view, k);
        mo6 mo6Var2 = new mo6(this, context, (byte) 1);
        this.b = mo6Var2;
        mo6Var2.setInputType(3);
        mo6Var2.setPadding(0, 0, 0, 0);
        mo6Var2.setCursorSize(nm.M(20.0f));
        mo6Var2.setCursorWidth(1.5f);
        mo6Var2.setTextSize(1, 16.0f);
        mo6Var2.setMaxLines(1);
        mo6Var2.setGravity(19);
        mo6Var2.setImeOptions(268435461);
        mo6Var2.setBackground(null);
        mo6Var2.setShowSoftInputOnFocus(nm.E1());
        mo6Var2.setContentDescription(ki6.M0(2131746855, null));
        linearLayout2.addView(mo6Var2, nqh.c(36.0f, -1));
        mo6Var2.addTextChangedListener(new tl2(this, (byte) 1));
        mo6Var2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final oo6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i5, KeyEvent keyEvent) {
                byte b = r2;
                oo6 oo6Var = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 5) {
                            return false;
                        }
                        eo6 eo6Var = oo6Var.m0.f0;
                        if (eo6Var != null) {
                            eo6Var.h.callOnClick();
                        } else {
                            oo6Var.h(null);
                        }
                        return true;
                    default:
                        mo6 mo6Var22 = oo6Var.b;
                        if (i5 != 5) {
                            return false;
                        }
                        mo6Var22.requestFocus();
                        mo6Var22.setSelection(mo6Var22.length());
                        return true;
                }
            }
        });
        int i5 = 56;
        if (po6Var.y && po6Var.J == 0) {
            ni2 ni2Var = new ni2(context, 2);
            this.y = ni2Var;
            ni2Var.e(ki6.M0(2131743747, "SyncContacts"), "", po6Var.H, false, false);
            if (ki6.a0 && nm.Q1()) {
                i4 = 56;
            } else {
                i4 = 0;
            }
            addView(ni2Var, nqh.t(-2, -1, 51, 16, 0, 16 + i4, 0));
            ni2Var.setOnClickListener(new View.OnClickListener(this) {
                public final oo6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    u41 u41Var;
                    String str;
                    int i52;
                    int i6;
                    byte b = r2;
                    oo6 oo6Var = this.b;
                    switch (b) {
                        case 0:
                            po6 po6Var2 = oo6Var.m0;
                            if (po6Var2.getParentActivity() != null) {
                                boolean z = !po6Var2.H;
                                po6Var2.H = z;
                                ((ni2) view2).c(z, true);
                                boolean z2 = po6Var2.H;
                                sx5 sx5Var = po6Var2.d0;
                                if (z2) {
                                    u41Var = new u41(sx5Var, null);
                                    str = "SyncContactsOn";
                                    i52 = 2131743739;
                                    i6 = 2131623992;
                                } else {
                                    u41Var = new u41(sx5Var, null);
                                    str = "SyncContactsOff";
                                    i52 = 2131743740;
                                    i6 = 2131623991;
                                }
                                du2.v(str, i52, u41Var, i6, 36);
                                return;
                            }
                            return;
                        case 1:
                            po6 po6Var3 = oo6Var.m0;
                            if (po6Var3.getParentActivity() != null) {
                                boolean z3 = !po6Var3.I;
                                po6Var3.I = z3;
                                ((ni2) view2).c(z3, true);
                                if (po6Var3.getConnectionsManager().isTestBackend() != po6Var3.I) {
                                    po6Var3.getConnectionsManager().switchBackend(false);
                                    gj7 messagesController = po6Var3.getMessagesController();
                                    messagesController.getConnectionsManager().sendRequest(new TLMethod<>(), new ld7(messagesController, (byte) 25), 10);
                                }
                                oo6Var.s();
                                return;
                            }
                            return;
                        default:
                            f03 f03Var = new f03(oo6Var.K, true);
                            f03Var.r = new ko6(oo6Var);
                            oo6Var.m0.presentFragment(f03Var);
                            return;
                    }
                }
            });
            i3 = 48;
        } else {
            i3 = 72;
        }
        boolean z = y21.a;
        if (po6Var.J == 0) {
            ni2 ni2Var2 = new ni2(context, 2);
            this.H = ni2Var2;
            String M0 = ki6.M0(2131751529, null);
            boolean isTestBackend = po6Var.getConnectionsManager().isTestBackend();
            po6Var.I = isTestBackend;
            ni2Var2.e(M0, "", isTestBackend, false, false);
            addView(ni2Var2, nqh.t(-2, -1, 51, 16, 0, 16 + ((ki6.a0 && nm.Q1()) ? i5 : 0), 0));
            i3 -= 24;
            ni2Var2.setOnClickListener(new View.OnClickListener(this) {
                public final oo6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    u41 u41Var;
                    String str;
                    int i52;
                    int i6;
                    byte b = r2;
                    oo6 oo6Var = this.b;
                    switch (b) {
                        case 0:
                            po6 po6Var2 = oo6Var.m0;
                            if (po6Var2.getParentActivity() != null) {
                                boolean z2 = !po6Var2.H;
                                po6Var2.H = z2;
                                ((ni2) view2).c(z2, true);
                                boolean z22 = po6Var2.H;
                                sx5 sx5Var = po6Var2.d0;
                                if (z22) {
                                    u41Var = new u41(sx5Var, null);
                                    str = "SyncContactsOn";
                                    i52 = 2131743739;
                                    i6 = 2131623992;
                                } else {
                                    u41Var = new u41(sx5Var, null);
                                    str = "SyncContactsOff";
                                    i52 = 2131743740;
                                    i6 = 2131623991;
                                }
                                du2.v(str, i52, u41Var, i6, 36);
                                return;
                            }
                            return;
                        case 1:
                            po6 po6Var3 = oo6Var.m0;
                            if (po6Var3.getParentActivity() != null) {
                                boolean z3 = !po6Var3.I;
                                po6Var3.I = z3;
                                ((ni2) view2).c(z3, true);
                                if (po6Var3.getConnectionsManager().isTestBackend() != po6Var3.I) {
                                    po6Var3.getConnectionsManager().switchBackend(false);
                                    gj7 messagesController = po6Var3.getMessagesController();
                                    messagesController.getConnectionsManager().sendRequest(new TLMethod<>(), new ld7(messagesController, (byte) 25), 10);
                                }
                                oo6Var.s();
                                return;
                            }
                            return;
                        default:
                            f03 f03Var = new f03(oo6Var.K, true);
                            f03Var.r = new ko6(oo6Var);
                            oo6Var.m0.presentFragment(f03Var);
                            return;
                    }
                }
            });
        }
        if (i3 > 0 && !nm.Q1()) {
            View space = new Space(context);
            space.setMinimumHeight(nm.M(i3));
            addView(space, nqh.o(-2, -2));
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
                    String i0 = ki6.i0(2131750439, obj.d);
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
            tg4.g(e, true);
        }
        Collections.sort(this.K, Comparator$CC.comparing(new v10((byte) 10)));
        try {
            TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
        ConnectionsManager.getInstance(po6Var.getAccountInstance().a).sendRequest(new hkd((byte) 25), new i04(this, hashMap, (byte) 23), 10);
        if (this.a.length() == 0) {
            setCountryButtonText(null);
            this.b.setHintText((String) null);
            this.I = (byte) 1;
        }
        if (this.a.length() != 0) {
            this.b.requestFocus();
            mo6 mo6Var3 = this.b;
            mo6Var3.setSelection(mo6Var3.length());
        } else {
            this.a.requestFocus();
        }
        s();
    }

    public static void n(oo6 oo6Var, String str) {
        oo6Var.setCountryButtonText(str);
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
        loadAnimation.setInterpolator(sw3.e);
        this.d.setOutAnimation(loadAnimation);
        CharSequence text = this.d.getCurrentView().getText();
        xhe xheVar = this.d;
        if ((!TextUtils.isEmpty(charSequence) || !TextUtils.isEmpty(text)) && !Objects.equals(text, charSequence)) {
            z = true;
        } else {
            z = false;
        }
        xheVar.a(charSequence, z, false);
        f38 f38Var = this.e;
        if (charSequence != null) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        f38Var.b(f, f, true);
    }

    @Override
    public final boolean a() {
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        if (i == yv7.r4) {
            this.d.getCurrentView().invalidate();
            return;
        }
        int i5 = yv7.K2;
        if (i == i5) {
            po6 po6Var = this.m0;
            i3 = ((e) po6Var).currentAccount;
            if (i2 == i3 && this.e0) {
                this.e0 = false;
                i4 = ((e) po6Var).currentAccount;
                yv7.f(i4).n(this, i5);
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
        de7 de7Var = this.l0;
        if (de7Var != null) {
            de7Var.run();
            this.l0 = null;
        }
        this.f0 = true;
        if (this.e0) {
            this.e0 = false;
            i = ((e) this.m0).currentAccount;
            yv7.f(i).n(this, yv7.K2);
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
        return ki6.M0(2131742142, "YourPhone");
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
        s7c s7cVar;
        TLMethod<?> tLMethod;
        int i3;
        boolean z8;
        if (this.m0.getParentActivity() != null && !this.Q && !this.m0.x0) {
            boolean z9 = y21.a;
            tg4.b("sim status = " + ((TelephonyManager) a.b.getSystemService("phone")).getSimState());
            if (this.a.length() != 0 && this.b.length() != 0) {
                String str2 = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
                if (!this.R) {
                    Point point = nm.q;
                    if (point.x > point.y && !this.m0.H1() && this.m0.W.J() > nm.M(20.0f)) {
                        po6 po6Var = this.m0;
                        po6Var.X = new fo6(this, (byte) 1);
                        nm.x1(po6Var.fragmentView);
                        return;
                    }
                    po6 po6Var2 = this.m0;
                    Context context = this.m0.fragmentView.getContext();
                    po6 po6Var3 = this.m0;
                    po6Var2.f0 = new eo6(context, (ViewGroup) po6Var3.fragmentView, po6Var3.R, str2, new ae3(this, (byte) 19));
                    eo6 eo6Var = this.m0.f0;
                    eo6Var.getClass();
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
                    duration.addListener(new do6(eo6Var, (byte) 0));
                    duration.addUpdateListener(new ao6(eo6Var, (byte) 1));
                    duration.setInterpolator(h63.f);
                    duration.start();
                    return;
                }
                this.R = false;
                eo6 eo6Var2 = this.m0.f0;
                if (eo6Var2 != null) {
                    int i4 = eo6.J;
                    eo6Var2.a();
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
                                SharedPreferences g1 = gj7.g1();
                                if (!g1.getBoolean("firstlogin", true) && !this.m0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !this.m0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                                    try {
                                        this.m0.getParentActivity().requestPermissions((String[]) this.m0.r.toArray(new String[0]), 6);
                                        return;
                                    } catch (Exception e) {
                                        tg4.g(e, true);
                                        return;
                                    }
                                }
                                g1.edit().putBoolean("firstlogin", false).commit();
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.m0.getParentActivity());
                                alertDialog$Builder.j(ki6.M0(2131751694, "Continue"), null);
                                int i6 = 2131623958;
                                if (!z3 && (!z4 || !z5)) {
                                    alertDialog$Builder.a.X = ki6.M0(2131754227, "AllowReadCallAndLog");
                                } else if (z4 && z5) {
                                    alertDialog$Builder.a.X = ki6.M0(2131754228, "AllowReadCall");
                                    i6 = 2131624083;
                                } else {
                                    alertDialog$Builder.a.X = ki6.M0(2131754226, "AllowReadCallLog");
                                }
                                int i7 = aje.F5;
                                alertDialog$Builder.l(i6, 46, aje.v0(null, i7, false), null);
                                alertDialog$Builder.m(i7, null);
                                po6 po6Var4 = this.m0;
                                po6Var4.h = po6Var4.showDialog(alertDialog$Builder.a);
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
                    this.m0.P1(ki6.M0(2131745632, null), ki6.M0(2131752057, "ChooseCountry"));
                    this.m0.O1(false, z2);
                    return;
                }
                String str3 = "";
                String i8 = sf8.i("" + ((Object) this.a.getText()) + ((Object) this.b.getText()), false);
                po6 po6Var5 = this.m0;
                if (po6Var5.J == 0 && (po6Var5.getParentActivity() instanceof LaunchActivity)) {
                    for (int i9 = 0; i9 < 4; i9++) {
                        b6f h = b6f.h(i9);
                        if (h.o() && PhoneNumberUtils.compare(i8, h.f().phone)) {
                            boolean isTestBackend = ConnectionsManager.getInstance(i9).isTestBackend();
                            po6 po6Var6 = this.m0;
                            if (isTestBackend == po6Var6.I) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(po6Var6.getParentActivity());
                                alertDialog$Builder2.a.V = ki6.M0(2131689472, null);
                                alertDialog$Builder2.a.X = ki6.M0(2131754704, "AccountAlreadyLoggedIn");
                                alertDialog$Builder2.j(ki6.M0(2131754689, "AccountSwitch"), new oi(this, i9, (byte) 13));
                                alertDialog$Builder2.g(ki6.M0(2131747396, "OK"), null);
                                this.m0.showDialog(alertDialog$Builder2.a);
                                this.m0.O1(false, true);
                                return;
                            }
                        }
                    }
                }
                lxb lxbVar = new lxb();
                if (z && z3 && z4 && z5) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                lxbVar.allow_flashcall = z6;
                if (z && z3) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                lxbVar.allow_missed_call = z7;
                boolean hasServices = b.b.hasServices();
                lxbVar.allow_firebase = hasServices;
                lxbVar.allow_app_hash = hasServices;
                if (this.m0.r0 || TextUtils.isEmpty(y21.f)) {
                    lxbVar.allow_firebase = false;
                }
                ArrayList b = qqg.b();
                if (b != null) {
                    for (int i10 = 0; i10 < b.size(); i10++) {
                        if (((j5d) b.get(i10)).future_auth_token != null) {
                            if (lxbVar.logout_tokens == null) {
                                lxbVar.logout_tokens = new ArrayList<>();
                            }
                            boolean z10 = y21.a;
                            tg4.b("login token to check ".concat(new String(((j5d) b.get(i10)).future_auth_token, StandardCharsets.UTF_8)));
                            lxbVar.logout_tokens.add(((j5d) b.get(i10)).future_auth_token);
                            if (lxbVar.logout_tokens.size() >= 20) {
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
                            int i13 = o5d.a;
                            tLObject = null;
                        } else {
                            tLObject = new TLObject();
                        }
                        int i14 = i12;
                        int i15 = i11;
                        o5d o5dVar = (o5d) TLObject.TLdeserialize("auth.loggedOut", tLObject, (InputSerializedData) serializedData, readInt32, true);
                        if (o5dVar != null) {
                            arrayList.add(o5dVar);
                        }
                        i12 = i14 + 1;
                        sharedPreferences = sharedPreferences2;
                        str3 = str4;
                        i11 = i15;
                    }
                }
                if (arrayList != null) {
                    for (int i16 = 0; i16 < arrayList.size(); i16++) {
                        ArrayList<byte[]> arrayList2 = lxbVar.logout_tokens;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList<>();
                            lxbVar.logout_tokens = arrayList2;
                        }
                        arrayList2.add(((o5d) arrayList.get(i16)).future_auth_token);
                        if (lxbVar.logout_tokens.size() >= 20) {
                            break;
                        }
                    }
                    SharedPreferences sharedPreferences3 = a.b.getSharedPreferences("saved_tokens", 0);
                    ArrayList arrayList3 = new ArrayList();
                    sharedPreferences3.edit().clear().apply();
                    System.currentTimeMillis();
                    for (int i17 = 0; i17 < Math.min(20, arrayList.size()); i17++) {
                        arrayList3.add((o5d) arrayList.get(i17));
                    }
                    if (arrayList3.size() > 0) {
                        SharedPreferences.Editor edit = sharedPreferences3.edit();
                        edit.putInt("count", arrayList3.size());
                        for (int i18 = 0; i18 < arrayList3.size(); i18++) {
                            SerializedData serializedData2 = new SerializedData(((o5d) arrayList3.get(i18)).getObjectSize());
                            ((o5d) arrayList3.get(i18)).serializeToStream(serializedData2);
                            edit.putString("log_out_token_" + i18, Utilities.f(serializedData2.toByteArray()));
                        }
                        edit.apply();
                    }
                }
                if (lxbVar.logout_tokens != null) {
                    lxbVar.flags |= 64;
                }
                SharedPreferences sharedPreferences4 = a.b.getSharedPreferences("mainconfig", 0);
                sharedPreferences4.edit().remove("sms_hash_code").apply();
                if (lxbVar.allow_app_hash) {
                    SharedPreferences.Editor edit2 = sharedPreferences4.edit();
                    a.t();
                    edit2.putString("sms_hash", "O2P2z+/jBpJ").apply();
                } else {
                    sharedPreferences4.edit().remove("sms_hash").apply();
                }
                if (lxbVar.allow_flashcall) {
                    try {
                        HashSet G1 = this.m0.G1();
                        if (!G1.isEmpty()) {
                            lxbVar.unknown_number = false;
                            lxbVar.current_number = Collection.EL.stream(G1).anyMatch(new i66(i8, (byte) 1));
                        } else {
                            lxbVar.unknown_number = true;
                            if (b6f.c() > 0) {
                                lxbVar.allow_flashcall = false;
                            } else {
                                lxbVar.current_number = false;
                            }
                        }
                    } catch (Exception e2) {
                        lxbVar.unknown_number = true;
                        tg4.g(e2, true);
                    }
                }
                po6 po6Var7 = this.m0;
                if (po6Var7.J != 2) {
                    i = ((e) po6Var7).currentAccount;
                    ConnectionsManager.getInstance(i).cleanup(false);
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.api_hash = y21.e;
                    tLMethod2.api_id = y21.d;
                    tLMethod2.phone_number = i8;
                    i2 = ((e) this.m0).currentAccount;
                    eta n = eta.n(i2);
                    if (i8.equals(this.a0) || n.q(i8)) {
                        int i19 = -1;
                        e51 m = t4.m(-1, a.b, i8);
                        if (!m.b && (s7cVar = (s7c) m.c) != null) {
                            s7cVar.fresh = true;
                        } else {
                            Context context2 = a.b;
                            ?? tLObject2 = new TLObject();
                            tLObject2.status = apc.simMatchStatusUnsupported;
                            tLObject2.env = t4.n(context2);
                            tLObject2.active_subscription_count = 0;
                            tLObject2.flags |= 16;
                            s7cVar = tLObject2;
                        }
                        s7cVar.trigger = "login";
                        s7cVar.seq = Math.max(System.currentTimeMillis(), n.N + 1);
                        s7cVar.check_date = (int) (System.currentTimeMillis() / 1000);
                        n.N = s7cVar.seq;
                        s7c s7cVar2 = (s7c) m.c;
                        if (s7cVar2 != null && (s7cVar2.flags & 2) != 0) {
                            i19 = s7cVar2.matched_subscription_id;
                        }
                        n.O = i19;
                        n.P = i8;
                        n.v("login snapshot: ".concat(eta.f(s7cVar)));
                        lxbVar.sim_status = s7cVar;
                    }
                    tLMethod2.settings = lxbVar;
                    tLMethod = tLMethod2;
                } else {
                    ?? tLMethod3 = new TLMethod();
                    tLMethod3.phone_number = i8;
                    tLMethod3.settings = lxbVar;
                    tLMethod = tLMethod3;
                }
                TLMethod<?> tLMethod4 = tLMethod;
                Bundle bundle = new Bundle();
                bundle.putString("phone", "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText()));
                try {
                    bundle.putString("ephone", "+" + sf8.i(this.a.getText().toString(), false) + " " + sf8.i(this.b.getText().toString(), false));
                } catch (Exception e3) {
                    tg4.g(e3, true);
                    bundle.putString("ephone", "+" + i8);
                }
                bundle.putString("phoneFormated", i8);
                b03 b03Var = this.J;
                if (b03Var != null) {
                    bundle.putString("country", b03Var.c);
                }
                this.Q = true;
                bl2 bl2Var = new bl2((byte) 24, false);
                bl2Var.c = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
                bl2Var.b = this.J;
                bl2Var.d = (List) this.M.get(this.a.getText().toString());
                i3 = ((e) this.m0).currentAccount;
                this.m0.R1(ConnectionsManager.getInstance(i3).sendRequest(tLMethod4, new ip0(this, bundle, i8, bl2Var, lxbVar, tLMethod4, (byte) 2), 27), true);
                return;
            }
            po6.U1(this.f, false);
        }
    }

    @Override
    public final void j() {
        q();
        ni2 ni2Var = this.y;
        if (ni2Var != null) {
            ni2Var.c(this.m0.H, false);
        }
        nm.i3(new fo6(this, (byte) 0), po6.G0);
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
        po6 po6Var = this.m0;
        Activity parentActivity = po6Var.getParentActivity();
        if (!this.f0 && !this.Q && po6Var.a == 0 && parentActivity != null && !parentActivity.isFinishing()) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.e().b(this, yv7.r4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.e().n(this, yv7.r4);
    }

    @Override
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (this.N) {
            this.N = false;
            return;
        }
        this.O = true;
        this.a.setText(((b03) this.K.get(i)).c);
        this.O = false;
    }

    public final void q() {
        boolean z;
        boolean z2;
        boolean z3;
        b03 b03Var;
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
                    po6 po6Var = this.m0;
                    if (po6Var.x && (!z || !z2)) {
                        po6Var.s.clear();
                        if (!z) {
                            this.m0.s.add("android.permission.READ_PHONE_STATE");
                        }
                        if (!z2 && i >= 26) {
                            this.m0.s.add("android.permission.READ_PHONE_NUMBERS");
                        }
                        if (!this.m0.s.isEmpty()) {
                            this.m0.h0 = true;
                            new vm6(this, new ArrayList(this.m0.s), (byte) 7).run();
                            return;
                        }
                        return;
                    }
                    this.c0 = true;
                    if (!po6Var.y && z && z2) {
                        this.a.setAlpha(0.0f);
                        this.b.setAlpha(0.0f);
                        String i2 = sf8.i(telephonyManager.getLine1Number(), false);
                        if (!TextUtils.isEmpty(i2)) {
                            int i3 = 4;
                            String str = null;
                            if (i2.length() > 4) {
                                while (true) {
                                    if (i3 >= 1) {
                                        String substring = i2.substring(0, i3);
                                        List list = (List) this.L.get(substring);
                                        if (list == null) {
                                            b03Var = null;
                                        } else if (list.size() > 1) {
                                            String string = gj7.g1().getString("phone_code_last_matched_" + substring, null);
                                            b03Var = (b03) list.get(list.size() - 1);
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
                                                    b03 b03Var2 = (b03) obj;
                                                    if (Objects.equals(b03Var2.d, string)) {
                                                        b03Var = b03Var2;
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            b03Var = (b03) list.get(0);
                                        }
                                        if (b03Var != null) {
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
                                mo6 mo6Var = this.b;
                                mo6Var.setSelection(mo6Var.length());
                            }
                        }
                        if (this.b.length() > 0) {
                            AnimatorSet duration = new AnimatorSet().setDuration(300L);
                            mo6 mo6Var2 = this.a;
                            Property property = View.ALPHA;
                            duration.playTogether(ObjectAnimator.ofFloat(mo6Var2, property, 1.0f), ObjectAnimator.ofFloat(this.b, property, 1.0f));
                            duration.start();
                            this.R = true;
                            return;
                        }
                        this.a.setAlpha(1.0f);
                        this.b.setAlpha(1.0f);
                    }
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }

    public final void r() {
        String str;
        int i;
        String str2 = this.V;
        mo6 mo6Var = this.b;
        if (mo6Var.getText() == null) {
            str = "";
        } else {
            str = mo6Var.getText().toString().replace(" ", "");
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
                int selectionStart = mo6Var.getSelectionStart();
                int selectionEnd = mo6Var.getSelectionEnd();
                if (str5 != null) {
                    str3 = str5.replace('X', '0');
                }
                mo6Var.setHintText(str3);
                mo6Var.setSelection(Math.max(0, Math.min(mo6Var.length(), selectionStart)), Math.max(0, Math.min(mo6Var.length(), selectionEnd)));
                this.W = i;
            }
        } else if (this.W != -1) {
            int selectionStart2 = mo6Var.getSelectionStart();
            int selectionEnd2 = mo6Var.getSelectionEnd();
            mo6Var.setHintText((String) null);
            mo6Var.setSelection(selectionStart2, selectionEnd2);
            this.W = -1;
        }
    }

    public final void s() {
        String country;
        ?? tLMethod = new TLMethod();
        if (ki6.D0().B != null) {
            country = ki6.D0().B.c();
        } else {
            country = Locale.getDefault().getCountry();
        }
        tLMethod.lang_code = country;
        this.m0.getConnectionsManager().sendRequest(tLMethod, new jo6(this, (byte) 0), 10);
    }

    public final void t() {
        int i;
        int i2;
        int i3;
        po6 po6Var = this.m0;
        if (po6Var.J == 0 && !this.d0 && !this.f0 && !po6Var.h0) {
            i = ((e) po6Var).currentAccount;
            gj7 w1 = gj7.w1(i);
            if (!w1.I3) {
                if (!this.e0) {
                    this.e0 = true;
                    i2 = ((e) po6Var).currentAccount;
                    yv7.f(i2).a(this, yv7.K2);
                    i3 = ((e) po6Var).currentAccount;
                    ConnectionsManager.getInstance(i3).updateDcSettings();
                    return;
                }
                return;
            }
            this.d0 = true;
            boolean z = y21.j;
            if (z && w1.J3) {
                en3 en3Var = new en3(this, (byte) 27);
                if (!z) {
                    en3Var.a(Collections.EMPTY_LIST);
                    return;
                }
                tn4 tn4Var = xn4.a;
                if (tn4Var == null) {
                    Object b = dn4.c().b(tn4.class);
                    b.getClass();
                    tn4Var = (tn4) b;
                    xn4.a = tn4Var;
                }
                r2g.b.a("Getting Verification Support Info for all SIM slots", new Object[0]);
                y2g y2gVar = new y2g(nn2.b(0, 1));
                m1g m1gVar = ((r2g) tn4Var).a;
                lj0 lj0Var = m1g.l;
                Log.i(lj0Var.b, lj0Var.b("Requesting verification support info.", new Object[0]));
                xee b2 = yee.b();
                b2.c = new sc4[]{jgg.a};
                b2.a = new fqf(y2gVar, (byte) 11);
                b2.d = (char) 37303;
                Task e = m1gVar.e(0, b2.a());
                e.getClass();
                Task continueWithTask = e.continueWithTask(new Object());
                continueWithTask.getClass();
                continueWithTask.addOnSuccessListener(new lc((byte) 0), new un4(en3Var)).addOnFailureListener(new lc((byte) 0), new un4(en3Var));
                return;
            }
            u(false);
        }
    }

    public final void u(final boolean z) {
        boolean z2;
        final int i;
        de7 de7Var;
        po6 po6Var = this.m0;
        if (po6Var.J == 0 && Build.VERSION.SDK_INT >= 28 && (z2 = y21.i) && !this.k0) {
            if (z || !this.j0) {
                this.k0 = true;
                this.j0 = true;
                final Context context = getContext();
                i = ((e) po6Var).currentAccount;
                final io6 io6Var = new io6(this, (byte) 0);
                if (!z2) {
                    de7Var = null;
                } else {
                    context.getClass();
                    final d43 d43Var = new d43(context);
                    final boolean[] zArr = new boolean[1];
                    ?? tLMethod = new TLMethod();
                    tLMethod.api_id = y21.d;
                    tLMethod.api_hash = y21.e;
                    final Runnable[] runnableArr = {new dv2(i, ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new lc((byte) 0), new w7f() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            k88.b(zArr, io6Var, z, d43Var, context, i, runnableArr, (p5d) obj, (TLRPC.TL_error) obj2);
                        }
                    }, 8), (byte) 6)};
                    de7Var = new de7(zArr, runnableArr, (byte) 2);
                }
                this.l0 = de7Var;
            }
        }
    }

    @Override
    public final void updateColors() {
        this.c.setTextColor(aje.v0(null, aje.A6, false));
        int v0 = aje.v0(null, aje.x6, false);
        kd6 kd6Var = this.n;
        kd6Var.setTextColor(v0);
        kd6Var.setLinkTextColor(aje.v0(null, aje.Rc, false));
        int i = 0;
        while (true) {
            xhe xheVar = this.d;
            if (i >= xheVar.getChildCount()) {
                break;
            }
            TextView textView = (TextView) xheVar.getChildAt(i);
            textView.setTextColor(aje.v0(null, aje.A6, false));
            textView.setHintTextColor(aje.v0(null, aje.B6, false));
            i++;
        }
        int i2 = aje.B6;
        int v02 = aje.v0(null, i2, false);
        int i3 = this.w;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        ImageView imageView = this.s;
        po6.B1(imageView, v02, i3, mode);
        this.w = v02;
        int themedColor = this.m0.getThemedColor(aje.c6);
        po6.C1(imageView, themedColor, this.x);
        this.x = themedColor;
        int i4 = aje.A6;
        this.h.setTextColor(aje.v0(null, i4, false));
        int v03 = aje.v0(null, i4, false);
        mo6 mo6Var = this.a;
        mo6Var.setTextColor(v03);
        int i5 = aje.f6;
        mo6Var.setCursorColor(aje.v0(null, i5, false));
        this.r.setBackgroundColor(aje.v0(null, aje.e6, false));
        int v04 = aje.v0(null, i4, false);
        mo6 mo6Var2 = this.b;
        mo6Var2.setTextColor(v04);
        mo6Var2.setHintTextColor(aje.v0(null, i2, false));
        mo6Var2.setCursorColor(aje.v0(null, i5, false));
        ni2 ni2Var = this.y;
        if (ni2Var != null) {
            int i6 = aje.S6;
            int i7 = aje.Q6;
            int i8 = aje.R6;
            CheckBoxSquare checkBoxSquare = ni2Var.n;
            if (checkBoxSquare != null) {
                checkBoxSquare.s = i6;
                checkBoxSquare.w = i7;
                checkBoxSquare.x = i8;
                checkBoxSquare.invalidate();
            }
            ni2Var.g();
        }
        ni2 ni2Var2 = this.H;
        if (ni2Var2 != null) {
            int i9 = aje.S6;
            int i10 = aje.Q6;
            int i11 = aje.R6;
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

    public final void v(String str, b03 b03Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = ki6.E0(b03Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new a03((byte) 4), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) b03Var.a);
        setCountryButtonText(nz3.m(spannableStringBuilder, this.d.getCurrentView().getPaint().getFontMetricsInt(), false, null, 0));
        this.V = str;
        this.W = -1;
        r();
    }

    @Override
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
