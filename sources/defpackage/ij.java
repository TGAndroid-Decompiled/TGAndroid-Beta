package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.text.Html;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.temporal.ChronoUnit;
import java.io.File;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public abstract class ij {
    public static final Pattern a = Pattern.compile("^([a-zA-Z][a-zA-Z0-9+\\-.]*://)?([a-zA-Z0-9\\-]+\\.)+[a-zA-Z]{2,}(:\\d+)?(/[^\\s]*)?$");

    public static hd A(Activity activity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        SpannableStringBuilder T2 = gl.T2(ue6.M0(2131747021, null));
        hd hdVar = alertDialog$Builder.a;
        hdVar.U = T2;
        int i = etb.L5;
        alertDialog$Builder.l(2131624122, 72, etb.w0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(ue6.M0(2131747017, null), new ne(activity, (byte) 0));
        alertDialog$Builder.g(ue6.M0(2131751729, null), null);
        return hdVar;
    }

    public static hd B(Activity activity, boolean z, TLRPC.User user, oi7 oi7Var, atb atbVar) {
        int i;
        int i2;
        int w0;
        boolean z2;
        int[] iArr = new int[1];
        String[] strArr = {ue6.M0(2131745335, null), ue6.M0(2131745334, null), ue6.M0(2131745333, null), ue6.M0(2131745332, null)};
        LinearLayout l = nf4.l(activity, 1);
        l.setPadding(0, 0, 0, gl.M(4.0f));
        TextView textView = new TextView(activity);
        if (z) {
            textView.setText(ue6.M0(2131748590, null));
        } else if (user != null) {
            textView.setText(ue6.a0(null, null, 2131748587, rgc.k(user, true)));
        } else {
            textView.setText(ue6.M0(2131748588, null));
        }
        cub.X(textView, etb.j5, atbVar);
        textView.setTextSize(1, 16.0f);
        int i3 = 3;
        if (ue6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        if (ue6.a0) {
            i3 = 5;
        }
        int i4 = i3 | 48;
        if (z) {
            i2 = 4;
        } else {
            i2 = 0;
        }
        l.addView(textView, vxe.t(-2, -2, i4, 24, i2, 24, 8));
        for (int i5 = 0; i5 < 4; i5++) {
            b79 b79Var = new b79(activity, atbVar);
            b79Var.d = (byte) 42;
            b79Var.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
            b79Var.setTag(Integer.valueOf(i5));
            a(b79Var, etb.g7, etb.E5, atbVar);
            String str = strArr[i5];
            if (iArr[0] == i5) {
                z2 = true;
            } else {
                z2 = false;
            }
            b79Var.b(str, z2);
            l.addView(b79Var);
            b79Var.setOnClickListener(new mf(iArr, l));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, activity);
        hd hdVar = alertDialog$Builder.a;
        if (z) {
            hdVar.S = ue6.M0(2131748589, null);
        } else {
            int i6 = etb.L5;
            if (atbVar != null) {
                w0 = atbVar.g(i6);
            } else {
                w0 = etb.w0(null, i6, false);
            }
            hdVar.c0 = new nja(activity, 0);
            hdVar.d0 = w0;
            hdVar.e0 = -1;
            if (atbVar == null) {
                alertDialog$Builder.m(i6, null);
            }
        }
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(ue6.M0(2131745177, null), new o(iArr, oi7Var, (byte) 7));
        alertDialog$Builder.h(ue6.M0(2131752562, null), null);
        return hdVar;
    }

    public static yx0 C(final long j, final long j2, final atb atbVar, final e eVar) {
        if (eVar.getParentActivity() == null) {
            return null;
        }
        yx0 i = zo8.i(eVar.getParentActivity(), false, 1, atbVar);
        i.O = ue6.M0(2131747641, null);
        i.P = true;
        CharSequence[] charSequenceArr = {ue6.a0("MuteFor", null, 2131748058, ue6.G(1, "Hours", new Object[0])), ue6.a0("MuteFor", null, 2131748058, ue6.G(8, "Hours", new Object[0])), ue6.a0("MuteFor", null, 2131748058, ue6.G(2, "Days", new Object[0])), ue6.M0(2131748059, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
            @Override
            public final void onClick(DialogInterface dialogInterface, int i2) {
                int i3;
                if (i2 == 0) {
                    i3 = 0;
                } else {
                    int i4 = 1;
                    if (i2 != 1) {
                        i4 = 2;
                        if (i2 != 2) {
                            i4 = 3;
                        }
                    }
                    i3 = i4;
                }
                pt7.n(dgc.t0).T(j, i3, j2);
                e eVar2 = eVar;
                if (p31.a(eVar2)) {
                    p31.z(eVar2, i3, 0, atbVar).j();
                }
            }
        };
        i.L = charSequenceArr;
        i.K = onClickListener;
        return i;
    }

    public static void D(Context context, atb atbVar, gj gjVar) {
        int w0;
        int w02;
        int w03;
        int w04;
        int w05;
        if (context == null) {
            return;
        }
        int i = etb.j5;
        if (atbVar != null) {
            w0 = atbVar.g(i);
            w02 = atbVar.g(etb.h5);
            atbVar.g(etb.Aj);
            atbVar.g(etb.Ej);
            atbVar.g(etb.E8);
            atbVar.g(etb.G8);
            atbVar.g(etb.i6);
            w03 = atbVar.g(etb.Ji);
            w04 = atbVar.g(etb.Fi);
            w05 = atbVar.g(etb.Hi);
        } else {
            w0 = etb.w0(null, i, false);
            w02 = etb.w0(null, etb.h5, false);
            etb.w0(null, etb.Aj, false);
            etb.w0(null, etb.Ej, false);
            etb.w0(null, etb.E8, false);
            etb.w0(null, etb.G8, false);
            etb.w0(null, etb.i6, false);
            w03 = etb.w0(null, etb.Ji, false);
            w04 = etb.w0(null, etb.Fi, false);
            w05 = etb.w0(null, etb.Hi, false);
        }
        int i2 = w04;
        int i3 = w05;
        sed sedVar = new sed(context, atbVar);
        ((yx0) sedVar.a).u0 = false;
        int[] iArr = {30, 60, 120, 180, 480, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        vi viVar = new vi(context, atbVar, iArr);
        viVar.setMinValue(0);
        viVar.setMaxValue(20);
        viVar.setTextColor(w0);
        viVar.setValue(0);
        viVar.setFormatter(new og(iArr, (byte) 1));
        qi qiVar = new qi(context, viVar, (byte) 1);
        qiVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        qiVar.addView(frameLayout, vxe.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(ue6.M0(2131748056, null));
        textView.setTextColor(w0);
        et2.s(textView, 1, 20.0f);
        frameLayout.addView(textView, vxe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 13));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        qiVar.addView(linearLayout, vxe.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        wb wbVar = new wb(context, (byte) 6);
        linearLayout.addView(viVar, vxe.l(1.0f, 0, 270));
        viVar.setOnValueChangedListener(new ag((byte) 18));
        wbVar.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        wbVar.setGravity(17);
        wbVar.setTextColor(w03);
        wbVar.setTextSize(1, 14.0f);
        wbVar.setTypeface(gl.o());
        int M = gl.M(8.0f);
        wbVar.setBackgroundDrawable(etb.i0(M, M, M, M, i2, i3, i3));
        wbVar.setText(ue6.M0(2131753851, null));
        qiVar.addView(wbVar, vxe.t(-1, 48, 83, 16, 15, 16, 16));
        wbVar.setOnClickListener(new bg(iArr, viVar, gjVar, sedVar, (byte) 2));
        yx0 yx0Var = (yx0) sedVar.a;
        yx0Var.N = qiVar;
        yx0Var.show();
        yx0Var.o0(w02);
        yx0Var.H(w02);
    }

    public static AlertDialog$Builder E(Context context, String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = str;
        HashMap hashMap = new HashMap();
        int i = etb.L5;
        hashMap.put("info1", Integer.valueOf(etb.w0(null, i, false)));
        hashMap.put("info2", Integer.valueOf(etb.w0(null, i, false)));
        alertDialog$Builder.l(2131624110, 52, etb.w0(null, i, false), hashMap);
        alertDialog$Builder.m(i, null);
        hdVar.X = true;
        alertDialog$Builder.j(ue6.M0(2131751998, null), null);
        hdVar.U = str2;
        return alertDialog$Builder;
    }

    public static hd F(Activity activity, long j, final long j2, int i, final Runnable runnable, atb atbVar) {
        int i2;
        int i3;
        char c;
        CharSequence[] charSequenceArr;
        boolean z;
        final long j3 = j;
        final int i4 = i;
        final SharedPreferences sharedPreferences = fg7.s1(dgc.t0).X3;
        final int[] iArr = new int[1];
        if (j3 != 0) {
            i3 = 0;
            int i5 = sharedPreferences.getInt("priority_" + j3, 3);
            iArr[0] = i5;
            if (i5 == 3) {
                iArr[0] = 0;
            } else if (i5 == 4) {
                iArr[0] = 1;
            } else if (i5 == 5) {
                iArr[0] = 2;
            } else if (i5 == 0) {
                iArr[0] = 3;
            } else {
                iArr[0] = 4;
            }
            charSequenceArr = new String[]{ue6.M0(2131747597, null), ue6.M0(2131747599, null), ue6.M0(2131747598, null), ue6.M0(2131747600, null), ue6.M0(2131747596, null)};
            i2 = 1;
        } else {
            i2 = 1;
            i3 = 0;
            if (i4 == 1) {
                iArr[0] = sharedPreferences.getInt("priority_messages", 1);
            } else if (i4 == 0) {
                iArr[0] = sharedPreferences.getInt("priority_group", 1);
            } else if (i4 == 2) {
                iArr[0] = sharedPreferences.getInt("priority_channel", 1);
            } else if (i4 == 3) {
                iArr[0] = sharedPreferences.getInt("priority_stories", 1);
            } else if (i4 == 4 || i4 == 5) {
                iArr[0] = sharedPreferences.getInt("priority_react", 1);
            }
            int i6 = iArr[0];
            if (i6 == 4) {
                iArr[0] = 0;
            } else if (i6 == 5) {
                iArr[0] = 1;
            } else {
                c = 2;
                if (i6 == 0) {
                    iArr[0] = 2;
                } else {
                    iArr[0] = 3;
                }
                CharSequence[] charSequenceArr2 = new String[4];
                charSequenceArr2[0] = ue6.M0(2131747599, null);
                charSequenceArr2[1] = ue6.M0(2131747598, null);
                charSequenceArr2[c] = ue6.M0(2131747600, null);
                charSequenceArr2[3] = ue6.M0(2131747596, null);
                charSequenceArr = charSequenceArr2;
            }
            c = 2;
            CharSequence[] charSequenceArr22 = new String[4];
            charSequenceArr22[0] = ue6.M0(2131747599, null);
            charSequenceArr22[1] = ue6.M0(2131747598, null);
            charSequenceArr22[c] = ue6.M0(2131747600, null);
            charSequenceArr22[3] = ue6.M0(2131747596, null);
            charSequenceArr = charSequenceArr22;
        }
        LinearLayout l = nf4.l(activity, i2);
        int i7 = i3;
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, atbVar, activity);
        int i8 = i7;
        while (i8 < charSequenceArr.length) {
            b79 b79Var = new b79(activity, atbVar);
            b79Var.setPadding(gl.M(4.0f), i7, gl.M(4.0f), i7);
            b79Var.setTag(Integer.valueOf(i8));
            a(b79Var, etb.g7, etb.E5, atbVar);
            CharSequence charSequence = charSequenceArr[i8];
            if (iArr[i7] == i8) {
                z = 1;
            } else {
                z = i7;
            }
            b79Var.b(charSequence, z);
            l.addView(b79Var);
            b79Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    int i9;
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    int i10 = 0;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = fg7.s1(dgc.t0).X3.edit();
                    long j4 = j3;
                    if (j4 != 0) {
                        int i11 = iArr2[0];
                        if (i11 == 0) {
                            i10 = 3;
                        } else if (i11 == 1) {
                            i10 = 4;
                        } else if (i11 == 2) {
                            i10 = 5;
                        } else if (i11 != 3) {
                            i10 = 1;
                        }
                        edit.putInt("priority_" + j4, i10);
                        pt7.n(dgc.t0).f(j4, j2);
                    } else {
                        int i12 = iArr2[0];
                        if (i12 == 0) {
                            i9 = 4;
                        } else if (i12 == 1) {
                            i9 = 5;
                        } else if (i12 == 2) {
                            i9 = 0;
                        } else {
                            i9 = 1;
                        }
                        int i13 = i4;
                        SharedPreferences sharedPreferences2 = sharedPreferences;
                        if (i13 == 1) {
                            edit.putInt("priority_messages", i9);
                            iArr2[0] = sharedPreferences2.getInt("priority_messages", 1);
                        } else if (i13 == 0) {
                            edit.putInt("priority_group", i9);
                            iArr2[0] = sharedPreferences2.getInt("priority_group", 1);
                        } else if (i13 == 2) {
                            edit.putInt("priority_channel", i9);
                            iArr2[0] = sharedPreferences2.getInt("priority_channel", 1);
                        } else if (i13 == 3) {
                            edit.putInt("priority_stories", i9);
                            iArr2[0] = sharedPreferences2.getInt("priority_stories", 1);
                        } else if (i13 == 4 || i13 == 5) {
                            edit.putInt("priority_react", i9);
                            iArr2[0] = sharedPreferences2.getInt("priority_react", 1);
                        }
                        pt7.n(dgc.t0).g(i13);
                    }
                    edit.commit();
                    alertDialog$Builder.a.M0.run();
                    runnable.run();
                }
            });
            i8++;
            j3 = j;
            i4 = i;
            i7 = i7;
        }
        String M0 = ue6.M0(2131747623, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(ue6.M0(2131752562, null), null);
        return hdVar;
    }

    public static void G(int i, long j, d73 d73Var, Context context, TLRPC.Photo photo) {
        if (context != null) {
            mg mgVar = new mg(i, j, d73Var, context, photo);
            yx0 yx0Var = new yx0(1, (atb) d73Var, context, true);
            yx0Var.G();
            yx0Var.O = ue6.M0(2131745929, null);
            yx0Var.P = true;
            ng ngVar = new ng(new int[]{0, 6, 1, 2, 3, 4, 5, 100}, context, d73Var, mgVar, (byte) 0);
            yx0Var.L = new CharSequence[]{ue6.M0(2131745938, null), ue6.M0(2131745944, null), ue6.M0(2131745937, null), ue6.M0(2131745946, null), ue6.M0(2131745943, null), ue6.M0(2131745941, null), ue6.M0(2131745940, null), ue6.M0(2131745942, null)};
            yx0Var.M = new int[]{2131232103, 2131232343, 2131232346, 2131232076, 2131232342, 2131232345, 2131232347, 2131232344};
            yx0Var.K = ngVar;
            yx0Var.show();
        }
    }

    public static sed H(final Context context, final long j, long j2, int i, boolean z, final gj gjVar, Runnable runnable, fj fjVar, atb atbVar) {
        int i2;
        ViewGroup viewGroup;
        Context context2;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        boolean[] zArr;
        pu7 pu7Var;
        long j3;
        int i3;
        r7 r7Var;
        boolean[] zArr2;
        int[] iArr;
        String[] strArr;
        TextView textView;
        Calendar calendar;
        boolean[] zArr3;
        int i4;
        int i5;
        ViewGroup viewGroup2;
        String[] strArr2;
        int[] iArr2;
        r7 r7Var2;
        TextView textView2;
        TextView textView3;
        yc7 yc7Var;
        yx0 yx0Var;
        final r7 r7Var3;
        int i6;
        View view;
        TLRPC.User X1;
        TLRPC.UserStatus userStatus;
        int i7;
        if (context == null) {
            return null;
        }
        final int[] iArr3 = {i};
        long e = dgc.h(dgc.t0).e();
        final sed sedVar = new sed(context, atbVar);
        ((yx0) sedVar.a).u0 = false;
        pu7 pu7Var2 = new pu7(context, atbVar);
        int i8 = fjVar.a;
        int i9 = fjVar.c;
        int i10 = fjVar.b;
        pu7Var2.setTextColor(i8);
        pu7Var2.setTextOffset(gl.M(10.0f));
        pu7Var2.setItemCount(5);
        final ?? pu7Var3 = new pu7(context, atbVar);
        pu7Var3.setWrapSelectorWheel(true);
        pu7Var3.setAllItemsCount(24);
        pu7Var3.setItemCount(5);
        pu7Var3.setTextColor(i8);
        pu7Var3.setTextOffset(-gl.M(10.0f));
        final ?? pu7Var4 = new pu7(context, atbVar);
        pu7Var4.setWrapSelectorWheel(true);
        pu7Var4.setAllItemsCount(60);
        pu7Var4.setItemCount(5);
        pu7Var4.setTextColor(i8);
        pu7Var4.setTextOffset(-gl.M(34.0f));
        ?? frameLayout3 = new FrameLayout(context);
        ?? zhVar = new zh(context, pu7Var2, pu7Var3, pu7Var4, (byte) 1);
        zhVar.setClipToPadding(false);
        zhVar.setClipChildren(false);
        zhVar.setOrientation(1);
        frameLayout3.addView(zhVar, vxe.c(-1.0f, -1));
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout3.addView(frameLayout4, vxe.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
        FrameLayout frameLayout5 = new FrameLayout(context);
        zhVar.addView(frameLayout5, vxe.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView4 = new TextView(context);
        if (j == e) {
            i2 = 0;
            textView4.setText(ue6.M0(2131745232, null));
        } else {
            i2 = 0;
            textView4.setText(ue6.M0(2131745577, null));
        }
        textView4.setTextColor(i8);
        textView4.setTextSize(1, 20.0f);
        textView4.setTypeface(gl.o());
        frameLayout5.addView(textView4, vxe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView4.setOnTouchListener(new p8((byte) 12));
        boolean[] zArr4 = new boolean[1];
        zArr4[i2] = true;
        if (!bh3.D(j) || j == e || (X1 = fg7.s1(dgc.t0).X1(Long.valueOf(j))) == null || X1.bot || (userStatus = X1.status) == null || userStatus.expires <= 0) {
            viewGroup = zhVar;
            context2 = context;
            frameLayout = frameLayout5;
            frameLayout2 = frameLayout4;
            zArr = zArr4;
            pu7Var = pu7Var2;
            j3 = e;
            i3 = -1;
            r7Var = null;
        } else {
            String k = rgc.k(X1, true);
            if (k.length() > 10) {
                i7 = i2;
                k = k.substring(i7, 10).concat("…");
            } else {
                i7 = i2;
            }
            String str = k;
            frameLayout2 = frameLayout4;
            zArr = zArr4;
            viewGroup = zhVar;
            pu7Var = pu7Var2;
            j3 = e;
            i3 = -1;
            r7 r7Var4 = new r7(context, null, 0, fjVar.a, false, atbVar);
            context2 = context;
            r7Var4.setLongClickEnabled(i7);
            r7Var4.setSubMenuOpenSide(2);
            r7Var4.setIcon(2131231250);
            r7Var4.setBackground(etb.f0(i9, 1, -1));
            frameLayout = frameLayout5;
            frameLayout.addView(r7Var4, vxe.d(40, 40.0f, 53, 0.0f, 8.0f, 5.0f, 0.0f));
            r7Var4.g(1, ue6.a0(null, null, 2131745568, str));
            r7Var4.setContentDescription(ue6.M0(2131754834, null));
            r7Var = r7Var4;
        }
        if (r7Var != null) {
            r7Var.setOnClickListener(new t(r7Var, fjVar, (byte) 13));
            zArr2 = zArr;
            r7Var.setDelegate(new he(gjVar, zArr2, sedVar, (byte) 0));
        } else {
            zArr2 = zArr;
        }
        ?? imageView = new ImageView(context2);
        final t69 t69Var = new t69(2131624111, gl.M(24.0f), gl.M(24.0f), true, null);
        t69Var.E(true);
        t69Var.h = true;
        t69Var.start();
        t69Var.H(40);
        t69Var.K(40);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAnimation(t69Var);
        imageView.setColorFilter(new PorterDuffColorFilter(i8, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(etb.f0(i9, 1, i3));
        frameLayout.addView(imageView, vxe.d(40, 40.0f, 53, 0.0f, 8.0f, (r7Var != null ? 42 : 0) + 8, 0.0f));
        ?? linearLayout = new LinearLayout(context2);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        ViewGroup viewGroup3 = viewGroup;
        viewGroup3.addView((View) linearLayout, vxe.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar2 = Calendar.getInstance();
        final wb wbVar = new wb(context2, (byte) 1);
        linearLayout.addView(pu7Var, vxe.l(0.5f, 0, 270));
        pu7Var.setMinValue(0);
        pu7Var.setMaxValue(365);
        pu7Var.setWrapSelectorWheel(false);
        pu7Var.setFormatter(new e((byte) 18));
        final pu7 pu7Var5 = pu7Var;
        final long j4 = j3;
        nu7 nu7Var = new nu7() {
            @Override
            public final void e(pu7 pu7Var6, int i11) {
                int i12;
                if (j4 == j) {
                    i12 = 1;
                } else {
                    i12 = 0;
                }
                ij.g(wb.this, null, 0L, 0L, i12, pu7Var5, pu7Var3, pu7Var4);
            }
        };
        pu7Var5.setOnValueChangedListener(nu7Var);
        pu7Var3.setMinValue(0);
        pu7Var3.setMaxValue(23);
        linearLayout.addView(pu7Var3, vxe.l(0.2f, 0, 270));
        pu7Var3.setFormatter(new e((byte) 20));
        pu7Var3.setOnValueChangedListener(nu7Var);
        pu7Var4.setMinValue(0);
        pu7Var4.setMaxValue(59);
        pu7Var4.setValue(0);
        pu7Var4.setFormatter(new e((byte) 21));
        linearLayout.addView(pu7Var4, vxe.l(0.3f, 0, 270));
        pu7Var4.setOnValueChangedListener(nu7Var);
        if (j2 > 0 && j2 != 2147483646) {
            long j5 = 1000 * j2;
            calendar2.setTimeInMillis(System.currentTimeMillis());
            calendar2.set(12, 0);
            calendar2.set(13, 0);
            calendar2.set(14, 0);
            calendar2.set(11, 0);
            int timeInMillis = (int) ((j5 - calendar2.getTimeInMillis()) / 86400000);
            calendar2.setTimeInMillis(j5);
            if (timeInMillis >= 0) {
                pu7Var4.setValue(calendar2.get(12));
                pu7Var3.setValue(calendar2.get(11));
                pu7Var5 = pu7Var5;
                pu7Var5.setValue(timeInMillis);
            } else {
                pu7Var5 = pu7Var5;
            }
        }
        final boolean[] zArr5 = {true};
        g(wbVar, null, 0L, 0L, j4 == j ? 1 : 0, pu7Var5, pu7Var3, pu7Var4);
        if (ConnectionsManager.getInstance(dgc.t0).isTestBackend()) {
            iArr = new int[]{0, 60, 300, 86400, 604800, 1209600, 2592000, 7862400, 15724800, 31536000};
            strArr = new String[]{ue6.M0(2131748246, null), "Every minute", "Every 5 minutes", ue6.M0(2131748248, null), ue6.M0(2131748245, null), ue6.M0(2131748249, null), ue6.M0(2131748247, null), ue6.M0(2131748251, null), ue6.M0(2131748250, null), ue6.M0(2131748244, null)};
            textView = null;
        } else {
            iArr = new int[]{0, 86400, 604800, 1209600, 2592000, 7862400, 15724800, 31536000};
            textView = null;
            strArr = new String[]{ue6.M0(2131748246, null), ue6.M0(2131748248, null), ue6.M0(2131748245, null), ue6.M0(2131748249, null), ue6.M0(2131748247, null), ue6.M0(2131748251, null), ue6.M0(2131748250, null), ue6.M0(2131748244, null)};
        }
        if (z) {
            calendar = calendar2;
            zArr3 = zArr2;
            i4 = i10;
            i5 = 0;
            viewGroup2 = viewGroup3;
            strArr2 = strArr;
            iArr2 = iArr;
            r7Var2 = r7Var;
            textView2 = textView;
            textView3 = textView2;
            yc7Var = textView3;
        } else {
            ?? frameLayout6 = new FrameLayout(context2);
            int v = etb.v(i10, etb.p1(0.075f, i8));
            String[] strArr3 = strArr;
            int p1 = etb.p1(0.1f, i8);
            zArr3 = zArr2;
            textView3 = new TextView(context2);
            int[] iArr4 = iArr;
            calendar = calendar2;
            textView3.setTextSize(1, 13.0f);
            textView3.setTextColor(i8);
            i5 = 0;
            textView3.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
            int M = gl.M(14.0f);
            int v2 = etb.v(v, p1);
            textView3.setBackground(etb.i0(M, M, M, M, v, v2, v2));
            textView3.setGravity(17);
            i4 = i10;
            strArr2 = strArr3;
            yc7 yc7Var2 = new yc7(iArr4, iArr3, strArr2, textView3, (byte) 6);
            iArr2 = iArr4;
            yc7Var2.run();
            frameLayout6.addView(textView3, vxe.d(-2, 28.0f, 1, 32.0f, 4.0f, 32.0f, 5.0f));
            ViewGroup viewGroup4 = viewGroup3;
            viewGroup4.addView((View) frameLayout6, vxe.o(-1, -2));
            r7Var2 = r7Var;
            yc7Var = yc7Var2;
            textView2 = frameLayout6;
            viewGroup2 = viewGroup4;
        }
        wbVar.setPadding(gl.M(34.0f), i5, gl.M(34.0f), i5);
        wbVar.setGravity(17);
        wbVar.setTextColor(fjVar.g);
        wbVar.setTextSize(1, 14.0f);
        wbVar.setTypeface(gl.o());
        int i11 = fjVar.h;
        float[] fArr = new float[1];
        fArr[i5] = 24.0f;
        wbVar.setBackground(wsb.e(i11, fArr));
        viewGroup2.addView(wbVar, vxe.t(-1, 48, 83, 16, 15, 16, 16));
        int i12 = i4;
        final Calendar calendar3 = calendar;
        final boolean[] zArr6 = zArr3;
        wbVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                int i13;
                zArr5[0] = false;
                if (j4 == j) {
                    i13 = 1;
                } else {
                    i13 = 0;
                }
                pu7 pu7Var6 = pu7Var5;
                ci ciVar = pu7Var3;
                di diVar = pu7Var4;
                boolean g = ij.g(null, null, 0L, 0L, i13, pu7Var6, ciVar, diVar);
                long currentTimeMillis = System.currentTimeMillis();
                Calendar calendar4 = calendar3;
                calendar4.setTimeInMillis(currentTimeMillis);
                calendar4.add(6, pu7Var6.getValue());
                calendar4.set(11, ciVar.getValue());
                calendar4.set(12, diVar.getValue());
                if (g) {
                    calendar4.set(13, 0);
                    calendar4.set(14, 0);
                }
                boolean z2 = zArr6[0];
                gjVar.y((int) (calendar4.getTimeInMillis() / 1000), iArr3[0], z2);
                ((yx0) sedVar.a).w0.run();
            }
        });
        yx0 yx0Var2 = (yx0) sedVar.a;
        yx0Var2.N = frameLayout3;
        yx0Var2.show();
        yx0Var2.setOnDismissListener(new vf(runnable, zArr5));
        yx0Var2.o0(i12);
        yx0Var2.H(i12);
        if (textView3 != null) {
            String[] strArr4 = strArr2;
            r7Var3 = r7Var2;
            i6 = 1;
            view = imageView;
            yx0Var = yx0Var2;
            textView3.setOnClickListener(new xg(frameLayout2, atbVar, yx0Var, (FrameLayout) textView2, iArr2, strArr4, iArr3, (yc7) yc7Var));
        } else {
            yx0Var = yx0Var2;
            r7Var3 = r7Var2;
            i6 = 1;
            view = imageView;
        }
        final kj5[] kj5VarArr = new kj5[i6];
        final yx0 yx0Var3 = yx0Var;
        final boolean[] zArr7 = zArr3;
        view.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                int i13;
                String M0;
                int i14;
                int i15;
                int i16;
                int i17;
                boolean[] zArr8 = zArr7;
                boolean z2 = zArr8[0];
                zArr8[0] = !z2;
                t69 t69Var2 = t69Var;
                int i18 = t69Var2.b0;
                if (!z2) {
                    if (i18 >= 40) {
                        t69Var2.H(0);
                    }
                    t69Var2.K(40);
                    t69Var2.start();
                } else {
                    if (i18 < 40) {
                        t69Var2.H(40);
                    }
                    t69Var2.K(80);
                    t69Var2.start();
                }
                kj5[] kj5VarArr2 = kj5VarArr;
                kj5 kj5Var = kj5VarArr2[0];
                if (kj5Var != null) {
                    kj5Var.f(true);
                    kj5VarArr2[0] = null;
                }
                fg7 s1 = fg7.s1(dgc.t0);
                long j6 = j;
                TLRPC.User X12 = s1.X1(Long.valueOf(j6));
                TLRPC.Chat M02 = fg7.s1(dgc.t0).M0(Long.valueOf(-j6));
                kj5 kj5Var2 = new kj5(context, 3);
                kj5VarArr2[0] = kj5Var2;
                kj5Var2.s();
                kj5Var2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                kj5Var2.r(20.0f);
                kj5Var2.t(gl.M(12.0f), gl.M(4.0f), etb.p1(0.25f, -16777216));
                if (ae2.V(M02)) {
                    if (zArr8[0]) {
                        i17 = 2131745572;
                    } else {
                        i17 = 2131745576;
                    }
                    M0 = ue6.M0(i17, null);
                } else if (M02 == null && X12 != null) {
                    if (j6 == j4) {
                        if (zArr8[0]) {
                            i15 = 2131745569;
                        } else {
                            i15 = 2131745573;
                        }
                        M0 = ue6.M0(i15, null);
                    } else {
                        if (zArr8[0]) {
                            i14 = 2131745571;
                        } else {
                            i14 = 2131745575;
                        }
                        M0 = ue6.a0(null, null, i14, rgc.l(X12));
                    }
                } else {
                    if (zArr8[0]) {
                        i13 = 2131745570;
                    } else {
                        i13 = 2131745574;
                    }
                    M0 = ue6.M0(i13, null);
                }
                kj5Var2.u(M0);
                kj5Var2.d = 5000L;
                if (r7Var3 != null) {
                    i16 = 42;
                } else {
                    i16 = -8;
                }
                kj5Var2.o(1.0f, -(i16 + 20));
                kj5Var2.r0 = new tg(kj5Var2, (byte) 0);
                yx0 yx0Var4 = yx0Var3;
                yx0Var4.b.setClipToPadding(false);
                yx0Var4.b.setClipChildren(false);
                yx0Var4.b.addView(kj5Var2, vxe.d(-1, 200.0f, 48, 0.0f, -194.0f, 0.0f, 0.0f));
                kj5Var2.w();
            }
        });
        return sedVar;
    }

    public static sed I(Context context, long j, gj gjVar, atb atbVar) {
        return H(context, j, -1L, 0, false, gjVar, null, new fj(atbVar), atbVar);
    }

    public static void J(Context context, long j, gj gjVar) {
        H(context, j, -1L, 0, false, gjVar, null, new fj(null), null);
    }

    public static AlertDialog$Builder K(Context context, String str, String str2) {
        return L(context, str, str2, null, null, null);
    }

    public static AlertDialog$Builder L(Context context, String str, String str2, String str3, Runnable runnable, atb atbVar) {
        if (context == null || str2 == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
        if (str == null) {
            str = ue6.M0(2131689472, null);
        }
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = str;
        hdVar.U = str2;
        if (str3 == null) {
            alertDialog$Builder.j(ue6.M0(2131747548, null), null);
            return alertDialog$Builder;
        }
        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        alertDialog$Builder.j(str3, new sd(runnable, (byte) 3));
        return alertDialog$Builder;
    }

    public static hd M(Context context, atb atbVar, String str, CharSequence charSequence, String str2, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = str;
        hdVar.U = charSequence;
        alertDialog$Builder.j(str2, new sd(runnable, (byte) 4));
        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        return hdVar;
    }

    public static m8 N(e eVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, View view, float f, float f2) {
        if (view != null) {
            m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
            m8Var.e = true;
            m8Var.c = (short) 220;
            m8Var.setOutsideTouchable(true);
            m8Var.setClippingEnabled(true);
            m8Var.setAnimationStyle(2131755192);
            m8Var.setFocusable(true);
            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), Integer.MIN_VALUE));
            m8Var.setInputMethodMode(2);
            m8Var.getContentView().setFocusableInTouchMode(true);
            float f3 = 0.0f;
            View view2 = view;
            float f4 = 0.0f;
            while (view2 != view.getRootView()) {
                f3 += view2.getX();
                f4 += view2.getY();
                view2 = (View) view2.getParent();
                if (view2 == null) {
                    break;
                }
            }
            m8Var.showAtLocation(view.getRootView(), 0, (int) ((f3 + f) - (actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth() / 2.0f)), (int) ((f4 + f2) - (actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight() / 2.0f)));
            m8Var.b();
            return m8Var;
        }
        return null;
    }

    public static void O(Context context, e eVar, String str, String str2, String str3, String str4, int i, String str5, atb atbVar, ti7 ti7Var) {
        View view;
        Activity X = gl.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        hd[] hdVarArr = new hd[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = str;
        hdVar.U = str2;
        ?? editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i2 = etb.j5;
        cub.X(editTextBoldCursor, i2, atbVar);
        cub.D(editTextBoldCursor, etb.Oi, atbVar);
        editTextBoldCursor.setHint(str3);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setInputType(147457);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setMaxLines(10);
        editTextBoldCursor.setPadding(gl.M(16.0f), gl.M(11.0f), gl.M(16.0f), gl.M(11.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.A(etb.q6, atbVar);
        if (str4 != null) {
            editTextBoldCursor.setText(str4);
        }
        editTextBoldCursor.setOnEditorActionListener(new ze(editTextBoldCursor, i, ti7Var, hdVarArr, view, (byte) 0));
        editTextBoldCursor.addTextChangedListener(new fi(i, editTextBoldCursor));
        ShapeDrawable b0 = etb.b0(gl.M(22.0f), etb.p1(0.06f, etb.v0(i2, atbVar)));
        ytb K = cub.K(0.06f, i2);
        editTextBoldCursor.setBackground(b0);
        cub.j(editTextBoldCursor, b0, K, null, atbVar);
        LinearLayout i3 = nm9.i(context, 1);
        i3.addView((View) editTextBoldCursor, vxe.k(20.0f, 9.0f, 20.0f, 9.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(i3);
        hdVar.a = Math.min(gl.M(320.0f), (gl.q.x * 85) / 100);
        alertDialog$Builder.j(str5, new af((Object) editTextBoldCursor, i, ti7Var, (byte) 0));
        alertDialog$Builder.g(ue6.M0(2131752562, null), new e((byte) 19));
        hdVarArr[0] = hdVar;
        if (eVar != null) {
            gl.V2(X, eVar.getClassGuid());
        }
        hd hdVar2 = hdVarArr[0];
        hdVar2.k0 = false;
        hdVar2.setOnDismissListener(new bf(editTextBoldCursor, eVar, X, (byte) 0));
        hdVarArr[0].setOnShowListener(new cf(editTextBoldCursor, (byte) 0));
        hdVarArr[0].show();
        editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
    }

    public static void P(Context context, e eVar, atb atbVar, ti7 ti7Var) {
        O(context, eVar, ue6.M0(2131744446, null), ue6.M0(2131744453, null), ue6.M0(2131744427, null), null, 12, ue6.M0(2131751710, null), atbVar, ti7Var);
    }

    public static sed Q(Context context, long j, final gj gjVar, atb atbVar, int i) {
        int i2;
        final int i3;
        int i4;
        int i5;
        int i6;
        int w0 = etb.w0(null, etb.j5, false);
        int w02 = etb.w0(null, etb.h5, false);
        etb.w0(null, etb.Aj, false);
        etb.w0(null, etb.Ej, false);
        etb.w0(null, etb.E8, false);
        etb.w0(null, etb.G8, false);
        int i7 = etb.i6;
        etb.w0(null, i7, false);
        int w03 = etb.w0(null, etb.Ji, false);
        int w04 = etb.w0(null, etb.Fi, false);
        etb.w0(null, etb.Hi, false);
        if (context == null) {
            return null;
        }
        final sed sedVar = new sed(context, atbVar);
        ((yx0) sedVar.a).u0 = false;
        final pu7 pu7Var = new pu7(context, atbVar);
        pu7Var.setTextColor(w0);
        pu7Var.setTextOffset(gl.M(10.0f));
        pu7Var.setItemCount(5);
        final ?? pu7Var2 = new pu7(context, atbVar);
        pu7Var2.setWrapSelectorWheel(true);
        pu7Var2.setAllItemsCount(24);
        pu7Var2.setItemCount(5);
        pu7Var2.setTextColor(w0);
        pu7Var2.setTextOffset(-gl.M(10.0f));
        final ?? pu7Var3 = new pu7(context, atbVar);
        pu7Var3.setWrapSelectorWheel(true);
        pu7Var3.setAllItemsCount(60);
        pu7Var3.setItemCount(5);
        pu7Var3.setTextColor(w0);
        pu7Var3.setTextOffset(-gl.M(34.0f));
        zh zhVar = new zh(context, pu7Var, pu7Var2, pu7Var3, (byte) 7);
        zhVar.setOrientation(1);
        LinearLayout i8 = nm9.i(context, 1);
        zhVar.addView(i8, vxe.t(-1, -2, 51, 22, 0, 22, 4));
        TextView textView = new TextView(context);
        if (i == 1) {
            i2 = 2131744017;
        } else {
            i2 = 2131746812;
        }
        textView.setText(ue6.M0(i2, null));
        textView.setTextColor(w0);
        et2.s(textView, 1, 20.0f);
        i8.addView(textView, vxe.t(-2, -2, 51, 0, 12, 0, 0));
        textView.setOnTouchListener(new p8((byte) 2));
        TextView textView2 = new TextView(context);
        cub.X(textView2, etb.z6, atbVar);
        et2.q(14.0f, 1, 2131746811, textView2, null);
        i8.addView(textView2, vxe.t(-2, -2, 51, 0, 2, 0, 0));
        textView2.setOnTouchListener(new p8((byte) 3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        zhVar.addView(linearLayout, vxe.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        long currentTimeMillis = System.currentTimeMillis();
        final Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i9 = calendar.get(1);
        rt2 rt2Var = fg7.s1(dgc.t0).l4.i;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        final long g = rt2Var.g(timeUnit) << 1;
        final long g2 = fg7.s1(dgc.t0).l4.j.g(timeUnit) - 86400;
        final wb wbVar = new wb(context, (byte) 8);
        linearLayout.addView(pu7Var, vxe.l(0.5f, 0, 270));
        pu7Var.setMinValue(0);
        pu7Var.setMaxValue(365);
        pu7Var.setWrapSelectorWheel(false);
        pu7Var.setFormatter(new xd(i9, (byte) 1));
        if (i == 1) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        nu7 nu7Var = new nu7() {
            @Override
            public final void e(pu7 pu7Var4, int i10) {
                ij.g(wb.this, null, g, g2, i3, pu7Var, pu7Var2, pu7Var3);
            }
        };
        pu7Var.setOnValueChangedListener(nu7Var);
        pu7Var2.setMinValue(0);
        pu7Var2.setMaxValue(23);
        linearLayout.addView((View) pu7Var2, vxe.l(0.2f, 0, 270));
        pu7Var2.setFormatter(new e((byte) 23));
        pu7Var2.setOnValueChangedListener(nu7Var);
        pu7Var3.setMinValue(0);
        pu7Var3.setMaxValue(59);
        pu7Var3.setValue(0);
        pu7Var3.setFormatter(new e((byte) 24));
        linearLayout.addView((View) pu7Var3, vxe.l(0.3f, 0, 270));
        pu7Var3.setOnValueChangedListener(nu7Var);
        if (j > 0 && j != 2147483646) {
            long j2 = 1000 * j;
            i4 = w02;
            i5 = i7;
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(11, 0);
            int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
            calendar.setTimeInMillis(j2);
            if (timeInMillis >= 0) {
                pu7Var3.setValue(calendar.get(12));
                pu7Var2.setValue(calendar.get(11));
                pu7Var.setValue(timeInMillis);
            }
        } else {
            i4 = w02;
            i5 = i7;
        }
        final boolean[] zArr = {true};
        g(wbVar, null, g, g2, i3, pu7Var, pu7Var2, pu7Var3);
        wbVar.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        wbVar.setGravity(17);
        wbVar.setTextColor(w03);
        wbVar.setTextSize(1, 14.0f);
        wbVar.setTypeface(gl.o());
        wbVar.setBackground(wsb.e(w04, 8.0f));
        zhVar.addView(wbVar, vxe.t(-1, 48, 83, 16, 15, 16, 4));
        final int i10 = i3;
        wbVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                zArr[0] = false;
                long j3 = g;
                long j4 = g2;
                byte b = i10;
                pu7 pu7Var4 = pu7Var;
                aj ajVar = pu7Var2;
                bj bjVar = pu7Var3;
                boolean g3 = ij.g(null, null, j3, j4, b, pu7Var4, ajVar, bjVar);
                long epochMilli = LocalDate.now().plusDays(pu7Var4.getValue()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
                Calendar calendar2 = calendar;
                calendar2.setTimeInMillis(epochMilli);
                calendar2.set(11, ajVar.getValue());
                calendar2.set(12, bjVar.getValue());
                if (g3) {
                    calendar2.set(13, 0);
                }
                gjVar.y((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                ((yx0) sedVar.a).w0.run();
            }
        });
        g4f.b(wbVar, 0.02f, 1.2f);
        wb wbVar2 = new wb(context, (byte) 9);
        wbVar2.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        wbVar2.setGravity(17);
        if (i == 1) {
            i6 = 2131748217;
        } else {
            i6 = 2131746809;
        }
        wbVar2.setText(ue6.M0(i6, null));
        wbVar2.setTextColor(w04);
        wbVar2.setTextSize(1, 14.0f);
        int M = gl.M(8.0f);
        int i11 = etb.d6;
        int w05 = etb.w0(null, i11, false);
        int w06 = etb.w0(null, i5, false);
        rf0 i0 = etb.i0(M, M, M, M, w05, w06, w06);
        ytb M2 = cub.M(i11);
        ytb M3 = cub.M(i5);
        wbVar2.setBackground(i0);
        cub.j(wbVar2, i0, M2, M3, null);
        zhVar.addView(wbVar2, vxe.t(-1, 48, 83, 16, 0, 16, 16));
        wbVar2.setOnClickListener(new c0(zArr, gjVar, sedVar, (byte) 3));
        g4f.b(wbVar2, 0.02f, 1.2f);
        yx0 yx0Var = (yx0) sedVar.a;
        yx0Var.N = zhVar;
        yx0Var.show();
        yx0Var.setOnDismissListener(new h5(zArr));
        yx0Var.o0(i4);
        yx0Var.H(i4);
        return sedVar;
    }

    public static hd R(e eVar, atb atbVar) {
        URLSpan[] uRLSpanArr;
        if (eVar == null || eVar.getParentActivity() == null) {
            return null;
        }
        t96 t96Var = new t96(eVar.getParentActivity(), eVar.getResourceProvider());
        SpannableString spannableString = new SpannableString(Html.fromHtml(ue6.M0(2131753970, null).replace("\n", "<br>")));
        for (URLSpan uRLSpan : (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class)) {
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            spannableString.setSpan(new ui(uRLSpan.getURL(), eVar), spanStart, spanEnd, 0);
        }
        t96Var.setText(spannableString);
        t96Var.setTextSize(1, 16.0f);
        cub.G(t96Var, etb.k5, atbVar);
        cub.C(t96Var, etb.l5, atbVar);
        t96Var.setPadding(gl.M(23.0f), 0, gl.M(23.0f), 0);
        t96Var.setMovementMethod(new cl((byte) 0));
        cub.X(t96Var, etb.j5, atbVar);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, eVar.getParentActivity());
        alertDialog$Builder.n(t96Var);
        String M0 = ue6.M0(2131753971, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        alertDialog$Builder.j(ue6.M0(2131753969, null), new h6(eVar, (byte) 3));
        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        return hdVar;
    }

    public static AlertDialog$Builder S(Context context, TLRPC.EncryptedChat encryptedChat, atb atbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
        alertDialog$Builder.a.S = ue6.M0(2131748333, null);
        pu7 pu7Var = new pu7(context, null);
        pu7Var.setMinValue(0);
        pu7Var.setMaxValue(20);
        int i = encryptedChat.ttl;
        if (i > 0 && i < 16) {
            pu7Var.setValue(i);
        } else if (i == 30) {
            pu7Var.setValue(16);
        } else if (i == 60) {
            pu7Var.setValue(17);
        } else if (i == 3600) {
            pu7Var.setValue(18);
        } else if (i == 86400) {
            pu7Var.setValue(19);
        } else if (i == 604800) {
            pu7Var.setValue(20);
        } else if (i == 0) {
            pu7Var.setValue(0);
        }
        pu7Var.setFormatter(new ag((byte) 8));
        alertDialog$Builder.n(pu7Var);
        alertDialog$Builder.g(ue6.M0(2131751311, null), new o(encryptedChat, pu7Var, (byte) 9));
        return alertDialog$Builder;
    }

    public static void T(e eVar, int i, dtb dtbVar, ctb ctbVar) {
        ctb ctbVar2;
        int i2;
        String str;
        if (eVar.getParentActivity() == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        ?? editTextBoldCursor = new EditTextBoldCursor(parentActivity);
        String str2 = null;
        editTextBoldCursor.setBackground(null);
        cub.F(editTextBoldCursor, etb.u5, etb.v5, etb.q7, null);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
        alertDialog$Builder.a.S = ue6.M0(2131748004, null);
        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        alertDialog$Builder.j(ue6.M0(2131751710, null), new ew9((byte) 27));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(parentActivity);
        if (i != 0) {
            textView.setText(gl.T2(ue6.M0(2131751071, null)));
        } else {
            textView.setText(ue6.M0(2131751072, null));
        }
        textView.setTextSize(1, 16.0f);
        textView.setPadding(gl.M(23.0f), gl.M(12.0f), gl.M(23.0f), gl.M(6.0f));
        int i3 = etb.j5;
        cub.X(textView, i3, null);
        linearLayout.addView(textView, vxe.o(-1, -2));
        editTextBoldCursor.setTextSize(1, 16.0f);
        cub.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.A(etb.G6, null);
        editTextBoldCursor.setCursorSize(gl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, gl.M(4.0f), 0, 0);
        linearLayout.addView((View) editTextBoldCursor, vxe.t(-1, 36, 51, 24, 6, 24, 0));
        editTextBoldCursor.setOnEditorActionListener(new lh((byte) 0));
        List asList = Arrays.asList("Ancient", "Antique", "Autumn", "Baby", "Barely", "Baroque", "Blazing", "Blushing", "Bohemian", "Bubbly", "Burning", "Buttered", "Classic", "Clear", "Cool", "Cosmic", "Cotton", "Cozy", "Crystal", "Dark", "Daring", "Darling", "Dawn", "Dazzling", "Deep", "Deepest", "Delicate", "Delightful", "Divine", "Double", "Downtown", "Dreamy", "Dusky", "Dusty", "Electric", "Enchanted", "Endless", "Evening", "Fantastic", "Flirty", "Forever", "Frigid", "Frosty", "Frozen", "Gentle", "Heavenly", "Hyper", "Icy", "Infinite", "Innocent", "Instant", "Luscious", "Lunar", "Lustrous", "Magic", "Majestic", "Mambo", "Midnight", "Millenium", "Morning", "Mystic", "Natural", "Neon", "Night", "Opaque", "Paradise", "Perfect", "Perky", "Polished", "Powerful", "Rich", "Royal", "Sheer", "Simply", "Sizzling", "Solar", "Sparkling", "Splendid", "Spicy", "Spring", "Stellar", "Sugared", "Summer", "Sunny", "Super", "Sweet", "Tender", "Tenacious", "Tidal", "Toasted", "Totally", "Tranquil", "Tropical", "True", "Twilight", "Twinkling", "Ultimate", "Ultra", "Velvety", "Vibrant", "Vintage", "Virtual", "Warm", "Warmest", "Whipped", "Wild", "Winsome");
        List asList2 = Arrays.asList("Ambrosia", "Attack", "Avalanche", "Blast", "Bliss", "Blossom", "Blush", "Burst", "Butter", "Candy", "Carnival", "Charm", "Chiffon", "Cloud", "Comet", "Delight", "Dream", "Dust", "Fantasy", "Flame", "Flash", "Fire", "Freeze", "Frost", "Glade", "Glaze", "Gleam", "Glimmer", "Glitter", "Glow", "Grande", "Haze", "Highlight", "Ice", "Illusion", "Intrigue", "Jewel", "Jubilee", "Kiss", "Lights", "Lollypop", "Love", "Luster", "Madness", "Matte", "Mirage", "Mist", "Moon", "Muse", "Myth", "Nectar", "Nova", "Parfait", "Passion", "Pop", "Rain", "Reflection", "Rhapsody", "Romance", "Satin", "Sensation", "Silk", "Shine", "Shadow", "Shimmer", "Sky", "Spice", "Star", "Sugar", "Sunrise", "Sunset", "Sun", "Twist", "Unbound", "Velvet", "Vibrant", "Waters", "Wine", "Wink", "Wonder", "Zone");
        HashMap hashMap = new HashMap();
        m00.r(9306112, hashMap, "Berry", 14598550, "Brandy");
        m00.r(8391495, hashMap, "Cherry", 16744272, "Coral");
        m00.r(14372985, hashMap, "Cranberry", 14423100, "Crimson");
        m00.r(14725375, hashMap, "Mauve", 16761035, "Pink");
        m00.r(16711680, hashMap, "Red", 16711807, "Rose");
        m00.r(8406555, hashMap, "Russet", 16720896, "Scarlet");
        m00.r(15856113, hashMap, "Seashell", 16724889, "Strawberry");
        m00.r(16760576, hashMap, "Amber", 15438707, "Apricot");
        m00.r(16508850, hashMap, "Banana", 10601738, "Citrus");
        m00.r(11560192, hashMap, "Ginger", 16766720, "Gold");
        m00.r(16640272, hashMap, "Lemon", 16753920, "Orange");
        m00.r(16770484, hashMap, "Peach", 16739155, "Persimmon");
        m00.r(14996514, hashMap, "Sunflower", 15893760, "Tangerine");
        m00.r(16763004, hashMap, "Topaz", 16776960, "Yellow");
        m00.r(3688720, hashMap, "Clover", 8628829, "Cucumber");
        m00.r(5294200, hashMap, "Emerald", 11907932, "Olive");
        m00.r(65280, hashMap, "Green", 43115, "Jade");
        m00.r(2730887, hashMap, "Jungle", 12582656, "Lime");
        m00.r(776785, hashMap, "Malachite", 10026904, "Mint");
        m00.r(11394989, hashMap, "Moss", 3234721, "Azure");
        m00.r(255, hashMap, "Blue", 18347, "Cobalt");
        m00.r(5204422, hashMap, "Indigo", 96647, "Lagoon");
        m00.r(7461346, hashMap, "Aquamarine", 1182351, "Ultramarine");
        m00.r(128, hashMap, "Navy", 3101086, "Sapphire");
        m00.r(7788522, hashMap, "Sky", 32896, "Teal");
        m00.r(4251856, hashMap, "Turquoise", 10053324, "Amethyst");
        m00.r(5046581, hashMap, "Blackberry", 6373457, "Eggplant");
        m00.r(13148872, hashMap, "Lilac", 11894492, "Lavender");
        m00.r(13421823, hashMap, "Periwinkle", 8663417, "Plum");
        m00.r(6684825, hashMap, "Purple", 14204888, "Thistle");
        m00.r(14315734, hashMap, "Orchid", 2361920, "Violet");
        m00.r(4137225, hashMap, "Bronze", 3604994, "Chocolate");
        m00.r(8077056, hashMap, "Cinnamon", 3153694, "Cocoa");
        m00.r(7365973, hashMap, "Coffee", 7956873, "Rum");
        m00.r(5113350, hashMap, "Mahogany", 7875865, "Mocha");
        m00.r(12759680, hashMap, "Sand", 8924439, "Sienna");
        m00.r(7864585, hashMap, "Maple", 15787660, "Khaki");
        m00.r(12088115, hashMap, "Copper", 12144200, "Chestnut");
        m00.r(15653316, hashMap, "Almond", 16776656, "Cream");
        m00.r(12186367, hashMap, "Diamond", 11109127, "Honey");
        m00.r(16777200, hashMap, "Ivory", 15392968, "Pearl");
        m00.r(15725299, hashMap, "Porcelain", 13745832, "Vanilla");
        m00.r(16777215, hashMap, "White", 8421504, "Gray");
        m00.r(0, hashMap, "Black", 15266260, "Chrome");
        m00.r(3556687, hashMap, "Charcoal", 789277, "Ebony");
        m00.r(12632256, hashMap, "Silver", 16119285, "Smoke");
        m00.r(2499381, hashMap, "Steel", 5220413, "Apple");
        m00.r(8434628, hashMap, "Glacier", 16693933, "Melon");
        m00.r(12929932, hashMap, "Mulberry", 11126466, "Opal");
        hashMap.put(5547512, "Blue");
        if (ctbVar == null) {
            ctbVar2 = etb.B0().i(false);
        } else {
            ctbVar2 = ctbVar;
        }
        if (ctbVar2 == null || (i2 = ctbVar2.c) == 0) {
            i2 = gl.q(etb.r0())[0];
        }
        int red = Color.red(i2);
        int green = Color.green(i2);
        int blue = Color.blue(i2);
        int i4 = Integer.MAX_VALUE;
        for (Map.Entry entry : hashMap.entrySet()) {
            Integer num = (Integer) entry.getKey();
            int red2 = Color.red(num.intValue());
            int i5 = (red + red2) / 2;
            int i6 = red - red2;
            int green2 = green - Color.green(num.intValue());
            int blue2 = blue - Color.blue(num.intValue());
            int i7 = ((green2 << 2) * green2) + ((((i5 + 512) * i6) * i6) >> 8) + ((((767 - i5) * blue2) * blue2) >> 8);
            if (i7 < i4) {
                str2 = (String) entry.getValue();
                i4 = i7;
            }
        }
        SecureRandom secureRandom = Utilities.b;
        if (secureRandom.nextInt() % 2 == 0) {
            str = rw6.p((String) asList.get(secureRandom.nextInt(asList.size())), " ", str2, new StringBuilder());
        } else {
            str = str2 + " " + ((String) asList2.get(secureRandom.nextInt(asList2.size())));
        }
        editTextBoldCursor.setText(str);
        editTextBoldCursor.setSelection(editTextBoldCursor.length());
        cf cfVar = new cf(editTextBoldCursor, (byte) 2);
        hd hdVar = alertDialog$Builder.a;
        hdVar.setOnShowListener(cfVar);
        eVar.showDialog(hdVar);
        editTextBoldCursor.requestFocus();
        hdVar.c(-1).setOnClickListener(new mh(eVar, editTextBoldCursor, ctbVar, dtbVar, hdVar, (byte) 0));
    }

    public static void U(Activity activity, String str, int i, int i2, int i3, vhc vhcVar) {
        if (activity == null) {
            return;
        }
        int w0 = etb.w0(null, etb.j5, false);
        int w02 = etb.w0(null, etb.h5, false);
        etb.w0(null, etb.Aj, false);
        etb.w0(null, etb.Ej, false);
        etb.w0(null, etb.E8, false);
        etb.w0(null, etb.G8, false);
        etb.w0(null, etb.i6, false);
        etb.w0(null, etb.Ji, false);
        etb.w0(null, etb.Fi, false);
        etb.w0(null, etb.Hi, false);
        yx0 i4 = zo8.i(activity, false, 1, null);
        i4.u0 = false;
        ?? pu7Var = new pu7(activity, null);
        zh zhVar = new zh(activity, pu7Var);
        zhVar.setOrientation(0);
        zhVar.setWeightSum(1.0f);
        pu7Var.setAllItemsCount(24);
        pu7Var.setItemCount(5);
        pu7Var.setTextColor(w0);
        pu7Var.setGravity(5);
        pu7Var.setTextOffset(-gl.M(12.0f));
        ?? pu7Var2 = new pu7(activity, null);
        pu7Var2.setWrapSelectorWheel(true);
        pu7Var2.setAllItemsCount(60);
        pu7Var2.setItemCount(5);
        pu7Var2.setTextColor(w0);
        pu7Var2.setGravity(3);
        pu7Var2.setTextOffset(gl.M(12.0f));
        final ig igVar = new ig(i2, i3, (yh) pu7Var, (ai) pu7Var2, i, zhVar);
        zhVar.addView((View) pu7Var, vxe.l(0.5f, 0, 270));
        pu7Var.setFormatter(new ag((byte) 9));
        pu7Var.setOnValueChangedListener(new nu7() {
            @Override
            public final void e(pu7 pu7Var3, int i5) {
                byte b = r2;
                ig igVar2 = igVar;
                switch (b) {
                    case 0:
                        igVar2.a(Boolean.TRUE);
                        return;
                    default:
                        igVar2.a(Boolean.TRUE);
                        return;
                }
            }
        });
        zhVar.addView((View) pu7Var2, vxe.l(0.5f, 0, 270));
        pu7Var2.setFormatter(new ag((byte) 10));
        pu7Var2.setOnValueChangedListener(new nu7() {
            @Override
            public final void e(pu7 pu7Var3, int i5) {
                byte b = r2;
                ig igVar2 = igVar;
                switch (b) {
                    case 0:
                        igVar2.a(Boolean.TRUE);
                        return;
                    default:
                        igVar2.a(Boolean.TRUE);
                        return;
                }
            }
        });
        igVar.a(Boolean.FALSE);
        bi biVar = new bi(activity, pu7Var, pu7Var2);
        biVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextColor(w0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        frameLayout.addView(textView, vxe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 8));
        biVar.addView(frameLayout, vxe.t(-1, -2, 51, 22, 0, 0, 4));
        biVar.addView(zhVar, vxe.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        o51 o51Var = new o51(null, activity, true);
        o51Var.setRoundRadius(24);
        o51Var.i(ue6.M0(2131745390, null), false, true);
        o51Var.setOnClickListener(new g5(r1, (byte) 1));
        biVar.addView(o51Var, vxe.t(-1, 48, 0, 16, 12, 16, 12));
        i4.N = biVar;
        i4.show();
        i4.setOnDismissListener(new bf(vhcVar, pu7Var, pu7Var2, (byte) 1));
        i4.o0(w02);
        i4.H(w02);
        yx0[] yx0VarArr = {i4};
    }

    public static hd V(Activity activity, final long j, final long j2, String str, final Runnable runnable, atb atbVar) {
        String[] strArr;
        boolean z;
        final String str2 = str;
        SharedPreferences sharedPreferences = fg7.s1(dgc.t0).X3;
        boolean z2 = true;
        final int[] iArr = new int[1];
        if (j != 0) {
            int i = sharedPreferences.getInt(str2, 0);
            iArr[0] = i;
            if (i == 3) {
                iArr[0] = 2;
            } else if (i == 2) {
                iArr[0] = 3;
            }
            strArr = new String[]{ue6.M0(2131743258, null), ue6.M0(2131745084, null), ue6.M0(2131748469, null), ue6.M0(2131743257, null)};
        } else {
            int i2 = sharedPreferences.getInt(str2, 0);
            iArr[0] = i2;
            if (i2 == 0) {
                iArr[0] = 1;
            } else if (i2 == 1) {
                iArr[0] = 2;
            } else if (i2 == 2) {
                iArr[0] = 0;
            }
            strArr = new String[]{ue6.M0(2131743257, null), ue6.M0(2131743258, null), ue6.M0(2131745084, null), ue6.M0(2131748469, null), ue6.M0(2131747538, null)};
        }
        String[] strArr2 = strArr;
        LinearLayout l = nf4.l(activity, 1);
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, activity);
        int i3 = 0;
        while (i3 < strArr2.length) {
            b79 b79Var = new b79(activity, atbVar);
            b79Var.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
            b79Var.setTag(Integer.valueOf(i3));
            a(b79Var, etb.g7, etb.E5, atbVar);
            String str3 = strArr2[i3];
            if (iArr[0] == i3) {
                z = z2;
            } else {
                z = false;
            }
            b79Var.b(str3, z);
            l.addView(b79Var);
            b79Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = fg7.s1(dgc.t0).X3.edit();
                    long j3 = j;
                    int i4 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                    String str4 = str2;
                    if (i4 != 0) {
                        int i5 = iArr2[0];
                        if (i5 == 0) {
                            edit.putInt(str4, 0);
                        } else if (i5 == 1) {
                            edit.putInt(str4, 1);
                        } else if (i5 == 2) {
                            edit.putInt(str4, 3);
                        } else if (i5 == 3) {
                            edit.putInt(str4, 2);
                        }
                        pt7.n(dgc.t0).f(j3, j2);
                    } else {
                        int i6 = iArr2[0];
                        if (i6 == 0) {
                            edit.putInt(str4, 2);
                        } else if (i6 == 1) {
                            edit.putInt(str4, 0);
                        } else if (i6 == 2) {
                            edit.putInt(str4, 1);
                        } else if (i6 == 3) {
                            edit.putInt(str4, 3);
                        } else if (i6 == 4) {
                            edit.putInt(str4, 4);
                        }
                        if (str4.equals("vibrate_channel")) {
                            pt7.n(dgc.t0).g(2);
                        } else if (str4.equals("vibrate_group")) {
                            pt7.n(dgc.t0).g(0);
                        } else {
                            boolean equals = str4.equals("vibrate_react");
                            int i7 = dgc.t0;
                            if (equals) {
                                pt7.n(i7).g(4);
                            } else {
                                pt7.n(i7).g(1);
                            }
                        }
                    }
                    edit.commit();
                    alertDialog$Builder.a.M0.run();
                    runnable.run();
                }
            });
            i3++;
            str2 = str;
            z2 = true;
        }
        String M0 = ue6.M0(2131743259, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(ue6.M0(2131752562, null), null);
        return hdVar;
    }

    public static hd W(Context context, atb atbVar, String[] strArr, int i, String str, String str2, su2 su2Var) {
        atb atbVar2;
        boolean z;
        int i2;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            for (String str3 : strArr) {
                if (activity.checkSelfPermission(str3) != 0 && activity.shouldShowRequestPermissionRationale(str3)) {
                    atbVar2 = atbVar;
                    z = true;
                    break;
                }
            }
        }
        atbVar2 = atbVar;
        z = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar2, context);
        int i3 = etb.L5;
        alertDialog$Builder.l(i, 72, etb.w0(null, i3, false), null);
        alertDialog$Builder.m(i3, null);
        if (z) {
            str = str2;
        }
        SpannableStringBuilder T2 = gl.T2(str);
        hd hdVar = alertDialog$Builder.a;
        hdVar.U = T2;
        if (z) {
            i2 = 2131747017;
        } else {
            i2 = 2131752882;
        }
        alertDialog$Builder.j(ue6.M0(i2, null), new zf(z, context, atomicBoolean, su2Var, (byte) 0));
        alertDialog$Builder.g(ue6.M0(2131752877, null), new o(atomicBoolean, su2Var, (byte) 6));
        hdVar.setOnDismissListener(new ff(atomicBoolean, su2Var, (byte) 1));
        return hdVar;
    }

    public static void X(int i, long j, int i2, vhc vhcVar) {
        Y(i, j, i2, vhcVar, 0L);
    }

    public static boolean Y(final int r24, final long r25, int r27, defpackage.vhc r28, long r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij.Y(int, long, int, vhc, long):boolean");
    }

    public static boolean Z(int i, ArrayList arrayList, int i2, vhc vhcVar) {
        atb d73Var;
        atb atbVar;
        if (arrayList.isEmpty()) {
            vhcVar.a(new HashMap());
            return false;
        }
        HashMap hashMap = new HashMap();
        int size = arrayList.size();
        long j = 0;
        int i3 = 0;
        int i4 = 0;
        long j2 = 0;
        boolean z = true;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            Long l = (Long) obj;
            int i5 = i3;
            long longValue = l.longValue();
            long M1 = fg7.s1(i).M1(longValue);
            if (M1 <= j && longValue > j) {
                M1 = bh3.j(fg7.s1(i).P2(longValue));
            }
            hashMap.put(l, Long.valueOf(M1));
            j2 += M1;
            long j3 = j;
            j2b.v(i, false).P.put(l, Integer.valueOf(i2));
            int i6 = (M1 > j3 ? 1 : (M1 == j3 ? 0 : -1));
            if (i6 > 0) {
                i5++;
            }
            if (i6 > 0 && z && fg7.s1(i).Y3.getLong(zo8.n(longValue, "ask_paid_message_", "_price"), j3) < M1) {
                z = false;
            }
            i3 = i5;
            j = 0;
        }
        int i7 = i3;
        long max = j2 * Math.max(1, i2);
        if (!z && max > 0) {
            Activity v0 = gl.v0();
            e S = LaunchActivity.S();
            if (!PhotoViewer.r0().V0()) {
                if (S != null) {
                    if (!S.hasShownSheet()) {
                        d73Var = S.getResourceProvider();
                        atbVar = d73Var;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) gl.T2(ue6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
                        spannableStringBuilder.append((CharSequence) " ");
                        spannableStringBuilder.append((CharSequence) gl.T2(ue6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', ue6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
                        f0(v0, ue6.M0(2131748300, null), spannableStringBuilder, ue6.M0(2131748313, null), ue6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new ke(i, max, atbVar, vhcVar, v0, arrayList, hashMap), atbVar, true);
                        return true;
                    }
                } else {
                    atbVar = null;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    spannableStringBuilder2.append((CharSequence) gl.T2(ue6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
                    spannableStringBuilder2.append((CharSequence) " ");
                    spannableStringBuilder2.append((CharSequence) gl.T2(ue6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', ue6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
                    f0(v0, ue6.M0(2131748300, null), spannableStringBuilder2, ue6.M0(2131748313, null), ue6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new ke(i, max, atbVar, vhcVar, v0, arrayList, hashMap), atbVar, true);
                    return true;
                }
            }
            d73Var = new d73();
            atbVar = d73Var;
            SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
            spannableStringBuilder22.append((CharSequence) gl.T2(ue6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
            spannableStringBuilder22.append((CharSequence) " ");
            spannableStringBuilder22.append((CharSequence) gl.T2(ue6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', ue6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
            f0(v0, ue6.M0(2131748300, null), spannableStringBuilder22, ue6.M0(2131748313, null), ue6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new ke(i, max, atbVar, vhcVar, v0, arrayList, hashMap), atbVar, true);
            return true;
        }
        vhcVar.a(hashMap);
        return false;
    }

    public static void a(b79 b79Var, int i, int i2, atb atbVar) {
        for (int i3 = 0; i3 < b79Var.getChildCount(); i3++) {
            View childAt = b79Var.getChildAt(i3);
            if (childAt instanceof RadioButton) {
                cub.O((RadioButton) childAt, i, i2, atbVar);
                return;
            }
        }
        b79Var.a(etb.v0(i, atbVar), etb.v0(i2, atbVar));
    }

    public static boolean a0(int i, long j) {
        long M1 = fg7.s1(i).M1(j);
        if (M1 <= 0 && j > 0) {
            M1 = bh3.j(fg7.s1(i).P2(j));
        }
        if (M1 > 0 && M1 > fg7.s1(i).Y3.getLong(zo8.n(j, "ask_paid_message_", "_price"), 0L)) {
            return true;
        }
        return false;
    }

    public static void b(pu7 pu7Var, pu7 pu7Var2, pu7 pu7Var3) {
        int i;
        int i2;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(1375315200000L);
        int i3 = 1;
        int i4 = calendar.get(1);
        int i5 = calendar.get(2);
        int i6 = calendar.get(5);
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i7 = calendar.get(1);
        int i8 = calendar.get(2);
        int i9 = calendar.get(5);
        pu7Var3.setMaxValue(i7);
        pu7Var3.setMinValue(i4);
        int value = pu7Var3.getValue();
        if (value == i7) {
            i = i8;
        } else {
            i = 11;
        }
        pu7Var2.setMaxValue(i);
        if (value == i4) {
            i2 = i5;
        } else {
            i2 = 0;
        }
        pu7Var2.setMinValue(i2);
        int value2 = pu7Var2.getValue();
        calendar.set(1, value);
        calendar.set(2, value2);
        int actualMaximum = calendar.getActualMaximum(5);
        if (value == i7 && value2 == i8) {
            actualMaximum = Math.min(i9, actualMaximum);
        }
        pu7Var.setMaxValue(actualMaximum);
        if (value == i4 && value2 == i5) {
            i3 = i6;
        }
        pu7Var.setMinValue(i3);
    }

    public static void b0(hj hjVar, hd hdVar, e eVar) {
        if (eVar.getParentActivity() != null) {
            gl.u1(hjVar);
            String obj = hjVar.getText().toString();
            int i = etb.a;
            dtb dtbVar = new dtb();
            File h = a.h();
            dtbVar.b = new File(h, "theme" + Utilities.b.nextLong() + ".attheme").getAbsolutePath();
            dtbVar.a = obj;
            etb.g0 = etb.Z0(etb.I.j0);
            dtbVar.F = dgc.t0;
            etb.v1(dtbVar, true, true, false);
            or7.e().k(or7.r4, new Object[0]);
            new ThemeEditorView().d(eVar.getParentActivity(), dtbVar);
            hdVar.dismiss();
            SharedPreferences e1 = fg7.e1();
            if (e1.getBoolean("themehint", false)) {
                return;
            }
            e1.edit().putBoolean("themehint", true).commit();
            try {
                Toast.makeText(eVar.getParentActivity(), ue6.M0(2131751667, null), 1).show();
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }

    public static long c(o51 o51Var, pu7 pu7Var, pu7 pu7Var2, pu7 pu7Var3, pu7 pu7Var4) {
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i = 1;
        int i2 = calendar.get(1);
        int value = ((pu7Var2.getValue() - 120) / 12) + i2;
        calendar.clear();
        calendar.set(1, value);
        calendar.set(2, (pu7Var2.getValue() - 120) % 12);
        pu7Var.setMinValue(1);
        pu7Var.setMaxValue(calendar.getActualMaximum(5));
        int value2 = pu7Var.getValue();
        int value3 = pu7Var3.getValue();
        int value4 = pu7Var4.getValue();
        calendar.set(5, value2);
        calendar.set(11, value3);
        calendar.set(12, value4);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.setTimeInMillis(timeInMillis);
        if (o51Var != null) {
            if (value2 == 0) {
                i = 0;
            } else if (i2 != value) {
                i = 2;
            }
            o51Var.setText(ue6.D0().w0(i + 9).format(timeInMillis));
        }
        return timeInMillis;
    }

    public static defpackage.hd c0(final int r23, org.telegram.tgnet.TLRPC.TL_error r24, org.telegram.ui.ActionBar.e r25, org.telegram.tgnet.TLObject r26, java.lang.Object... r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij.c0(int, org.telegram.tgnet.TLRPC$TL_error, org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLObject, java.lang.Object[]):hd");
    }

    public static void d(pu7 pu7Var, pu7 pu7Var2, pu7 pu7Var3) {
        int i;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i2 = 1;
        int i3 = calendar.get(1);
        int i4 = calendar.get(2);
        int i5 = calendar.get(5);
        pu7Var3.setMinValue(i3);
        int value = pu7Var3.getValue();
        if (value == i3) {
            i = i4;
        } else {
            i = 0;
        }
        pu7Var2.setMinValue(i);
        int value2 = pu7Var2.getValue();
        if (value == i3 && value2 == i4) {
            i2 = i5;
        }
        pu7Var.setMinValue(i2);
    }

    public static void d0(Context context, atb atbVar, String str, TLRPC.WebPage webPage, final vhc vhcVar, f72 f72Var) {
        final View view;
        Activity X = gl.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        final hd[] hdVarArr = new hd[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
        String M0 = ue6.M0(2131746870, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ue6.M0(2131746871, null);
        final ?? editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = etb.j5;
        cub.X(editTextBoldCursor, i, atbVar);
        cub.D(editTextBoldCursor, etb.Oi, atbVar);
        editTextBoldCursor.setHint(ue6.M0(2131746869, null));
        editTextBoldCursor.setInputType(17);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setMaxLines(10);
        editTextBoldCursor.setSingleLine(false);
        editTextBoldCursor.setPadding(gl.M(16.0f), gl.M(13.0f), gl.M(16.0f), gl.M(13.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.A(etb.q6, atbVar);
        if (str != null) {
            editTextBoldCursor.setText(str);
            editTextBoldCursor.setSelection(str.length());
        }
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                boolean matches;
                if (i2 != 6) {
                    return false;
                }
                mi miVar = mi.this;
                String trim = miVar.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    matches = false;
                } else {
                    matches = ij.a.matcher(trim.trim()).matches();
                }
                if (!matches) {
                    gl.A3(miVar);
                    return true;
                }
                vhcVar.a(trim);
                hd hdVar2 = hdVarArr[0];
                if (hdVar2 != null) {
                    hdVar2.dismiss();
                }
                View view2 = view;
                if (view2 != null) {
                    view2.requestFocus();
                }
                return true;
            }
        });
        ShapeDrawable b0 = etb.b0(gl.M(22.0f), etb.p1(0.06f, etb.v0(i, atbVar)));
        ytb K = cub.K(0.06f, i);
        editTextBoldCursor.setBackground(b0);
        cub.j(editTextBoldCursor, b0, K, null, atbVar);
        LinearLayout i2 = nm9.i(context, 1);
        i2.addView((View) editTextBoldCursor, vxe.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
        int i3 = r3d.f;
        if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
            r3d r3dVar = new r3d(context, atbVar);
            r3dVar.setWebPage(webPage);
            i2.addView(r3dVar, vxe.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
        }
        alertDialog$Builder.b();
        alertDialog$Builder.n(i2);
        hdVar.a = Math.min(gl.M(320.0f), (gl.q.x * 85) / 100);
        alertDialog$Builder.j(ue6.M0(2131751311, null), new o(editTextBoldCursor, vhcVar, (byte) 8));
        alertDialog$Builder.g(ue6.M0(2131752562, null), new ag((byte) 7));
        if (f72Var != null) {
            alertDialog$Builder.h(ue6.M0(2131751555, null), new m0(f72Var, (byte) 14));
        }
        hdVarArr[0] = hdVar;
        hdVar.k0 = false;
        hdVar.setOnDismissListener(new o1(editTextBoldCursor, (byte) 2));
        hdVarArr[0].setOnShowListener(new hg(editTextBoldCursor, (byte) 0));
        hdVarArr[0].show();
        TextView textView = (TextView) hdVarArr[0].c(-3);
        if (textView != null) {
            cub.X(textView, etb.q7, null);
        }
    }

    public static void e(TextView textView, pu7 pu7Var, ki kiVar, li liVar) {
        String str;
        String str2;
        int value = pu7Var.getValue();
        int value2 = kiVar.getValue();
        int value3 = liVar.getValue();
        Calendar calendar = Calendar.getInstance();
        long currentTimeMillis = System.currentTimeMillis();
        calendar.setTimeInMillis(currentTimeMillis);
        calendar.add(6, value);
        calendar.set(11, value2);
        calendar.set(12, value3);
        calendar.set(13, 0);
        calendar.set(14, 0);
        int timeInMillis = (int) ((calendar.getTimeInMillis() - currentTimeMillis) / 1000);
        int i = timeInMillis / 86400;
        int i2 = (timeInMillis % 86400) / 3600;
        int i3 = (timeInMillis % 3600) / 60;
        String str3 = "";
        if (i <= 0) {
            str = "";
        } else {
            str = ue6.G(i, "Days", new Object[0]);
        }
        if (i2 <= 0) {
            str2 = "";
        } else {
            str2 = ue6.G(i2, "Hours", new Object[0]);
        }
        if (i3 > 0) {
            str3 = ue6.G(i3, "Minutes", new Object[0]);
        }
        textView.setText(ue6.a0(null, null, 2131746891, ue6.a0(null, null, 2131746890, str, str2, str3).trim()));
    }

    public static void e0(TLRPC.TL_error tL_error, e eVar, boolean z, boolean z2, TLObject tLObject) {
        if (tL_error != null && tL_error.code != 406 && tL_error.text != null && eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
            String M0 = ue6.M0(2131689472, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            String str = tL_error.text;
            str.getClass();
            char c = 65535;
            switch (str.hashCode()) {
                case -2120721660:
                    if (str.equals("CHANNELS_ADMIN_LOCATED_TOO_MUCH")) {
                        c = 0;
                        break;
                    }
                    break;
                case -2012133105:
                    if (str.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1763467626:
                    if (str.equals("USERS_TOO_FEW")) {
                        c = 2;
                        break;
                    }
                    break;
                case -538116776:
                    if (str.equals("USER_BLOCKED")) {
                        c = 3;
                        break;
                    }
                    break;
                case -512775857:
                    if (str.equals("USER_RESTRICTED")) {
                        c = 4;
                        break;
                    }
                    break;
                case -454039871:
                    if (str.equals("PEER_FLOOD")) {
                        c = 5;
                        break;
                    }
                    break;
                case -420079733:
                    if (str.equals("BOTS_TOO_MUCH")) {
                        c = 6;
                        break;
                    }
                    break;
                case 98635865:
                    if (str.equals("USER_KICKED")) {
                        c = 7;
                        break;
                    }
                    break;
                case 517420851:
                    if (str.equals("USER_BOT")) {
                        c = '\b';
                        break;
                    }
                    break;
                case 845559454:
                    if (str.equals("YOU_BLOCKED_USER")) {
                        c = '\t';
                        break;
                    }
                    break;
                case 916342611:
                    if (str.equals("USER_ADMIN_INVALID")) {
                        c = '\n';
                        break;
                    }
                    break;
                case 1047173446:
                    if (str.equals("CHAT_ADMIN_BAN_REQUIRED")) {
                        c = 11;
                        break;
                    }
                    break;
                case 1167301807:
                    if (str.equals("USERS_TOO_MUCH")) {
                        c = '\f';
                        break;
                    }
                    break;
                case 1227003815:
                    if (str.equals("USER_ID_INVALID")) {
                        c = '\r';
                        break;
                    }
                    break;
                case 1253103379:
                    if (str.equals("ADMINS_TOO_MUCH")) {
                        c = 14;
                        break;
                    }
                    break;
                case 1355367367:
                    if (str.equals("CHANNELS_TOO_MUCH")) {
                        c = 15;
                        break;
                    }
                    break;
                case 1377621075:
                    if (str.equals("USER_CHANNELS_TOO_MUCH")) {
                        c = 16;
                        break;
                    }
                    break;
                case 1623167701:
                    if (str.equals("USER_NOT_MUTUAL_CONTACT")) {
                        c = 17;
                        break;
                    }
                    break;
                case 1754587486:
                    if (str.equals("CHAT_ADMIN_INVITE_REQUIRED")) {
                        c = 18;
                        break;
                    }
                    break;
                case 1916725894:
                    if (str.equals("USER_PRIVACY_RESTRICTED")) {
                        c = 19;
                        break;
                    }
                    break;
                case 1965565720:
                    if (str.equals("USER_ALREADY_PARTICIPANT")) {
                        c = 20;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    hdVar.U = ue6.M0(2131748504, null);
                    break;
                case 1:
                    hdVar.U = ue6.M0(2131746309, null);
                    break;
                case 2:
                    hdVar.U = ue6.M0(2131751705, null);
                    break;
                case 3:
                case '\b':
                case '\r':
                    if (z) {
                        hdVar.U = ue6.M0(2131752228, null);
                        break;
                    } else {
                        hdVar.U = ue6.M0(2131749135, null);
                        break;
                    }
                case 4:
                    hdVar.U = ue6.M0(2131743373, null);
                    break;
                case 5:
                    hdVar.U = ue6.M0(2131747847, null);
                    alertDialog$Builder.g(ue6.M0(2131748077, null), new h6(eVar, (byte) 2));
                    break;
                case 6:
                    if (z) {
                        hdVar.U = ue6.M0(2131752226, null);
                        break;
                    } else {
                        hdVar.U = ue6.M0(2131749133, null);
                        break;
                    }
                case 7:
                case 11:
                    if (tLObject instanceof TLRPC.TL_channels_inviteToChannel) {
                        hdVar.U = ue6.M0(2131754357, null);
                        break;
                    } else {
                        hdVar.U = ue6.M0(2131754470, null);
                        break;
                    }
                case '\t':
                    hdVar.U = ue6.M0(2131742390, null);
                    break;
                case '\n':
                    hdVar.U = ue6.M0(2131754458, null);
                    break;
                case '\f':
                    if (z) {
                        hdVar.U = ue6.M0(2131752229, null);
                        break;
                    } else {
                        hdVar.U = ue6.M0(2131749136, null);
                        break;
                    }
                case 14:
                    if (z) {
                        hdVar.U = ue6.M0(2131752227, null);
                        break;
                    } else {
                        hdVar.U = ue6.M0(2131749134, null);
                        break;
                    }
                case 15:
                    hdVar.S = ue6.M0(2131752240, null);
                    if (tLObject instanceof TLRPC.TL_channels_createChannel) {
                        hdVar.U = ue6.M0(2131752242, null);
                        break;
                    } else {
                        hdVar.U = ue6.M0(2131752241, null);
                        break;
                    }
                case 16:
                    hdVar.S = ue6.M0(2131752240, null);
                    hdVar.U = ue6.M0(2131743402, null);
                    break;
                case 17:
                    if (z) {
                        hdVar.U = ue6.M0(2131752225, null);
                        break;
                    } else {
                        hdVar.U = ue6.M0(2131749132, null);
                        break;
                    }
                case 18:
                    hdVar.U = ue6.M0(2131754469, null);
                    break;
                case 19:
                    if (z2) {
                        hdVar.U = ue6.M0(2131748857, null);
                        break;
                    } else if (z) {
                        hdVar.U = ue6.M0(2131748858, null);
                        break;
                    } else {
                        hdVar.U = ue6.M0(2131748855, null);
                        break;
                    }
                case 20:
                    hdVar.S = ue6.M0(2131742948, null);
                    hdVar.U = ue6.M0(2131743018, null);
                    break;
                default:
                    hdVar.U = ue6.M0(2131751062, null) + "\n" + tL_error.text;
                    break;
            }
            m00.u(null, 2131747548, alertDialog$Builder, null);
        }
    }

    public static void f(int i, TLRPC.Chat chat, TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers) {
        TLRPC.User user;
        if (tL_messages_invitedUsers != null && !tL_messages_invitedUsers.missing_invitees.isEmpty() && chat != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList<TLRPC.TL_missingInvitee> arrayList4 = tL_messages_invitedUsers.missing_invitees;
            int size = arrayList4.size();
            int i2 = 0;
            while (i2 < size) {
                TLRPC.TL_missingInvitee tL_missingInvitee = arrayList4.get(i2);
                i2++;
                TLRPC.TL_missingInvitee tL_missingInvitee2 = tL_missingInvitee;
                if (tL_messages_invitedUsers.updates != null) {
                    for (int i3 = 0; i3 < tL_messages_invitedUsers.updates.users.size(); i3++) {
                        user = tL_messages_invitedUsers.updates.users.get(i3);
                        if (user.id == tL_missingInvitee2.user_id) {
                            break;
                        }
                    }
                }
                user = null;
                if (user == null) {
                    user = fg7.s1(i).X1(Long.valueOf(tL_missingInvitee2.user_id));
                }
                if (user != null) {
                    arrayList.add(user);
                    if (tL_missingInvitee2.premium_required_for_pm) {
                        arrayList2.add(Long.valueOf(user.id));
                    }
                    if (tL_missingInvitee2.premium_would_allow_invite) {
                        arrayList3.add(Long.valueOf(user.id));
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                gl.e3(new va7(i, chat, arrayList, arrayList2, arrayList3, (byte) 1), 200L);
            }
        }
    }

    public static hd f0(Activity activity, String str, CharSequence charSequence, CharSequence charSequence2, String str2, vhc vhcVar, atb atbVar, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int M;
        if (activity == null) {
            vhcVar.a(Boolean.FALSE);
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, activity);
        vh2[] vh2VarArr = new vh2[1];
        boolean[] zArr = {false};
        wb wbVar = new wb(activity, (byte) 10);
        or7.i(wbVar);
        cub.X(wbVar, etb.j5, atbVar);
        wbVar.setTextSize(1, 16.0f);
        if (ue6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        wbVar.setGravity(i | 48);
        wbVar.setText(charSequence);
        rh rhVar = new rh(activity, vh2VarArr, (byte) 1);
        hd hdVar = alertDialog$Builder.a;
        hdVar.H = (byte) 6;
        alertDialog$Builder.n(rhVar);
        TextView textView = new TextView(activity);
        nf4.x(textView, etb.E8, atbVar, 1, 20.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        if (ue6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(str);
        if (ue6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        rhVar.addView(textView, vxe.d(-1, -2.0f, i3 | 48, 24.0f, 8.0f, 24.0f, 0.0f));
        if (ue6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        rhVar.addView(wbVar, vxe.d(-2, -2.0f, i4 | 48, 24.0f, 48.0f, 24.0f, 6.0f));
        if (!TextUtils.isEmpty(charSequence2)) {
            vh2 vh2Var = new vh2(1, atbVar, activity);
            vh2VarArr[0] = vh2Var;
            int i7 = etb.i6;
            rf0 f0 = etb.f0(etb.v0(i7, atbVar), 7, gl.M(12.0f));
            ytb M2 = cub.M(i7);
            vh2Var.setBackground(f0);
            cub.j(vh2Var, f0, null, M2, atbVar);
            vh2VarArr[0].setMultiline(true);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) vh2VarArr[0].getCheckBoxView().getLayoutParams();
            layoutParams.topMargin = 0;
            if (ue6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            layoutParams.gravity = i5 | 16;
            vh2VarArr[0].getCheckBoxView().setLayoutParams(layoutParams);
            vh2VarArr[0].e(charSequence2, "", false, false, false);
            vh2 vh2Var2 = vh2VarArr[0];
            if (ue6.a0) {
                i6 = gl.M(4.0f);
            } else {
                i6 = 0;
            }
            int M3 = gl.M(12.0f);
            if (ue6.a0) {
                M = 0;
            } else {
                M = gl.M(4.0f);
            }
            vh2Var2.setPadding(i6, M3, M, gl.M(12.0f));
            rhVar.addView(vh2VarArr[0], vxe.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 0.0f));
            vh2VarArr[0].setOnClickListener(new ce(zArr, (byte) 0));
        }
        alertDialog$Builder.j(str2, new de((byte) 0, vhcVar, zArr));
        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        if (z) {
            hdVar.Y0 = true;
        }
        hdVar.show();
        return hdVar;
    }

    public static boolean g(TextView textView, TextView textView2, long j, long j2, int i, pu7 pu7Var, pu7 pu7Var2, pu7 pu7Var3) {
        long j3;
        int i2;
        long j4;
        int i3;
        int i4;
        int i5;
        long j5;
        int i6;
        int i7;
        boolean z;
        boolean z2;
        String G;
        int i8;
        int i9;
        int i10;
        int value = pu7Var.getValue();
        int value2 = pu7Var2.getValue();
        int value3 = pu7Var3.getValue();
        Calendar calendar = Calendar.getInstance();
        long currentTimeMillis = System.currentTimeMillis();
        calendar.setTimeInMillis(currentTimeMillis);
        int i11 = calendar.get(1);
        calendar.get(6);
        if (j2 > 0) {
            i2 = i11;
            calendar.setTimeInMillis((j2 * 1000) + currentTimeMillis);
            calendar.set(11, 23);
            calendar.set(12, 59);
            calendar.set(13, 59);
            calendar.set(14, 0);
            j3 = currentTimeMillis;
            i3 = (int) ChronoUnit.DAYS.between(Instant.ofEpochMilli(currentTimeMillis).atZone(ZoneId.systemDefault()).f(), Instant.ofEpochMilli(calendar.getTimeInMillis()).atZone(ZoneId.systemDefault()).f());
            j4 = calendar.getTimeInMillis();
            i4 = 23;
            i5 = 59;
        } else {
            j3 = currentTimeMillis;
            i2 = i11;
            j4 = j2;
            i3 = 0;
            i4 = 0;
            i5 = 0;
        }
        int i12 = i5;
        if (j > 0) {
            j5 = TimeUnit.SECONDS.toMillis(j);
        } else {
            j5 = 60000;
        }
        long j6 = j5;
        long j7 = j3 + j6;
        calendar.setTimeInMillis(j7);
        int i13 = calendar.get(11);
        int i14 = calendar.get(12);
        long j8 = j4;
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.add(6, value);
        calendar.set(11, value2);
        calendar.set(12, value3);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis();
        pu7Var.setMinValue(0);
        int i15 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
        if (i15 > 0) {
            pu7Var.setMaxValue(i3);
        }
        int value4 = pu7Var.getValue();
        if (value4 == 0) {
            i6 = i13;
        } else {
            i6 = 0;
        }
        pu7Var2.setMinValue(i6);
        if (i15 > 0) {
            if (value4 == i3) {
                i10 = i4;
            } else {
                i10 = 23;
            }
            pu7Var2.setMaxValue(i10);
        }
        int value5 = pu7Var2.getValue();
        if (value4 == 0 && value5 == i13) {
            i7 = i14;
        } else {
            i7 = 0;
        }
        pu7Var3.setMinValue(i7);
        if (i15 > 0) {
            if (value4 == i3 && value5 == i4) {
                i9 = i12;
            } else {
                i9 = 59;
            }
            pu7Var3.setMaxValue(i9);
        }
        int value6 = pu7Var3.getValue();
        if (timeInMillis <= j7) {
            calendar.setTimeInMillis(j7);
        } else if (i15 > 0 && timeInMillis > j8) {
            calendar.setTimeInMillis(j8);
        }
        int i16 = calendar.get(1);
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.add(6, value4);
        calendar.set(11, value5);
        calendar.set(12, value6);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis2 = calendar.getTimeInMillis();
        if (textView != null) {
            if (value4 == 0) {
                i8 = 0;
            } else if (i2 == i16) {
                i8 = 1;
            } else {
                i8 = 2;
            }
            textView.setText(ue6.D0().w0((i * 3) + i8).format(timeInMillis2));
        }
        if (textView2 != null) {
            int i17 = (int) ((timeInMillis2 - j3) / 1000);
            if (i17 > 86400) {
                z2 = false;
                G = ue6.G(Math.round(i17 / 86400.0f), "DaysSchedule", new Object[0]);
            } else {
                z2 = false;
                z2 = false;
                z2 = false;
                if (i17 >= 3600) {
                    G = ue6.G(Math.round(i17 / 3600.0f), "HoursSchedule", new Object[0]);
                } else if (i17 >= 60) {
                    G = ue6.G(Math.round(i17 / 60.0f), "MinutesSchedule", new Object[0]);
                } else {
                    G = ue6.G(i17, "SecondsSchedule", new Object[0]);
                }
            }
            if (textView2.getTag() != null) {
                z = true;
                Object[] objArr = new Object[1];
                objArr[z2 ? 1 : 0] = G;
                textView2.setText(ue6.a0("VoipChannelScheduleInfo", null, 2131743105, objArr));
            } else {
                z = true;
                Object[] objArr2 = new Object[1];
                objArr2[z2 ? 1 : 0] = G;
                textView2.setText(ue6.a0("VoipGroupScheduleInfo", null, 2131742984, objArr2));
            }
        } else {
            z = true;
            z2 = false;
        }
        if (timeInMillis - j3 > j6) {
            return z;
        }
        return z2;
    }

    public static void g0(org.telegram.ui.ActionBar.e r29, long r30, final org.telegram.tgnet.TLRPC.User r32, final org.telegram.tgnet.TLRPC.Chat r33, final org.telegram.tgnet.TLRPC.EncryptedChat r34, final boolean r35, org.telegram.tgnet.TLRPC.ChatFull r36, final defpackage.oi7 r37, defpackage.atb r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij.g0(org.telegram.ui.ActionBar.e, long, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$EncryptedChat, boolean, org.telegram.tgnet.TLRPC$ChatFull, oi7, atb):void");
    }

    public static boolean h(Context context, int i, long j, boolean z) {
        TLRPC.Chat M0;
        if (bh3.y(j) && (M0 = fg7.s1(i).M0(Long.valueOf(-j))) != null && M0.slowmode_enabled && !ae2.N(M0)) {
            if (!z) {
                TLRPC.ChatFull N0 = fg7.s1(i).N0(M0.id);
                if (N0 == null) {
                    N0 = vi7.a0(i).F0(M0.id, ae2.T(M0), new CountDownLatch(1), false, false, 0);
                }
                if (N0 != null && N0.slowmode_next_send_date >= ConnectionsManager.getInstance(i).getCurrentTime()) {
                    z = true;
                }
            }
            if (z) {
                K(context, M0.title, ue6.M0(2131745020, null)).o();
                return true;
            }
            return false;
        }
        return false;
    }

    public static void h0(ov1 ov1Var, z77 z77Var, long j, atb atbVar, vm1 vm1Var) {
        TLRPC.User user;
        TLRPC.Chat chat;
        int M;
        int M2;
        if (ov1Var.getParentActivity() != null && z77Var != null) {
            k5 accountInstance = ov1Var.getAccountInstance();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i > 0) {
                user = fg7.s1(accountInstance.a).X1(Long.valueOf(j));
            } else {
                user = null;
            }
            if (i < 0) {
                chat = fg7.s1(accountInstance.a).M0(Long.valueOf(-j));
            } else {
                chat = null;
            }
            if (user != null || chat != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, ov1Var.getParentActivity());
                hd hdVar = alertDialog$Builder.a;
                hdVar.Q0 = false;
                hdVar.O = new o1(vm1Var, (byte) 3);
                hdVar.S = ue6.M0(2131753677, null);
                if (user != null) {
                    hdVar.U = gl.T2(ue6.a0("BlockUserReplyAlert", null, 2131753671, rgc.k(user, true)));
                } else {
                    hdVar.U = gl.T2(ue6.a0("BlockUserReplyAlert", null, 2131753671, chat.title));
                }
                LinearLayout linearLayout = new LinearLayout(ov1Var.getParentActivity());
                linearLayout.setOrientation(1);
                vh2[] vh2VarArr = {new vh2(1, atbVar, ov1Var.getParentActivity())};
                vh2VarArr[0].setBackgroundDrawable(etb.L0(false));
                vh2VarArr[0].setTag(0);
                vh2VarArr[0].e(ue6.M0(2131751459, null), "", true, false, false);
                vh2 vh2Var = vh2VarArr[0];
                if (ue6.a0) {
                    M = gl.M(16.0f);
                } else {
                    M = gl.M(8.0f);
                }
                if (ue6.a0) {
                    M2 = gl.M(8.0f);
                } else {
                    M2 = gl.M(16.0f);
                }
                vh2Var.setPadding(M, 0, M2, 0);
                linearLayout.addView(vh2VarArr[0], vxe.o(-1, -2));
                vh2VarArr[0].setOnClickListener(new ie(vh2VarArr, (byte) 1));
                alertDialog$Builder.n(linearLayout);
                alertDialog$Builder.j(ue6.M0(2131753680, null), new jh(user, accountInstance, ov1Var, chat, z77Var, vh2VarArr, atbVar));
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                ov1Var.showDialog(hdVar);
                TextView textView = (TextView) hdVar.c(-1);
                if (textView != null) {
                    cub.X(textView, etb.q7, null);
                }
            }
        }
    }

    public static hd i(Activity activity, ej ejVar) {
        if (dgc.c() < 2) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        hd hdVar = alertDialog$Builder.a;
        tc tcVar = hdVar.M0;
        hd[] hdVarArr = new hd[1];
        LinearLayout l = nf4.l(activity, 1);
        for (int i = 0; i < 4; i++) {
            if (dgc.h(i).f() != null) {
                l5 l5Var = new l5(activity, false);
                l5Var.f = i;
                TLRPC.User f = dgc.h(i).f();
                bc0 bc0Var = l5Var.e;
                bc0Var.q(f);
                l5Var.a.l(pw2.m(0, f.first_name, f.last_name), false);
                ne0 ne0Var = l5Var.c;
                ne0Var.getImageReceiver().d = i;
                ne0Var.g(f, bc0Var);
                l5Var.d.setVisibility(4);
                l5Var.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
                l5Var.setBackgroundDrawable(etb.L0(false));
                l.addView(l5Var, vxe.o(-1, 50));
                l5Var.setOnClickListener(new c0(hdVarArr, tcVar, ejVar, (byte) 4));
            }
        }
        hdVar.S = ue6.M0(2131745389, null);
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(ue6.M0(2131752562, null), null);
        hdVarArr[0] = hdVar;
        return hdVar;
    }

    public static void i0(Context context, int i, long j) {
        yx0 h = nm9.h(1, null, context, false);
        LinearLayout i2 = nm9.i(context, 1);
        i2.setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        i2.addView(frameLayout, vxe.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232793);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, vxe.e(-1, -1, 17));
        int M = gl.M(80.0f);
        int i3 = etb.Fi;
        ShapeDrawable K = etb.K(M, etb.w0(null, i3, false));
        ytb M2 = cub.M(i3);
        frameLayout2.setBackground(K);
        cub.j(frameLayout2, K, M2, null, null);
        frameLayout.addView(frameLayout2, vxe.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        int i4 = etb.G6;
        nf4.x(textView, i4, null, 1, 20.0f);
        textView.setText(ue6.M0(2131752597, null));
        textView.setGravity(17);
        TextView m = zo8.m(i2, textView, vxe.k(32.0f, 16.0f, 32.0f, 8.0f, -1, -2), context);
        cub.X(m, i4, null);
        m.setTextSize(1, 14.0f);
        nm9.q(null, null, 2131752598, new Object[]{bh3.k(i, j)}, m);
        m.setGravity(17);
        i2.addView(m, vxe.k(32.0f, 0.0f, 32.0f, 18.0f, -1, -2));
        o51 o51Var = new o51(null, context, true);
        o51Var.i(ue6.M0(2131752599, null), false, true);
        i2.addView(o51Var, vxe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
        h.N = i2;
        o51Var.setOnClickListener(new ih(i, o51Var, h, j));
        h.G();
        h.show();
    }

    public static hd j(Context context, atb atbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
        String M0 = ue6.M0(2131754228, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.U = M0;
        int i = etb.L5;
        alertDialog$Builder.l(2131624118, 72, etb.w0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(ue6.M0(2131747017, null), new pg(context, (byte) 0));
        alertDialog$Builder.g(ue6.M0(2131751729, null), null);
        return hdVar;
    }

    public static void j0(String str, e eVar) {
        String G;
        if (str != null && str.startsWith("FLOOD_WAIT") && eVar != null && eVar.getParentActivity() != null) {
            int intValue = Utilities.z(str).intValue();
            if (intValue < 60) {
                G = ue6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = ue6.G(intValue / 60, "Minutes", new Object[0]);
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
            String M0 = ue6.M0(2131689472, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ue6.a0("FloodWaitTime", null, 2131750638, G);
            alertDialog$Builder.j(ue6.M0(2131747548, null), null);
            eVar.showDialog(hdVar, true, null);
        }
    }

    public static void k(Context context, atb atbVar, gj gjVar) {
        int w0;
        int w02;
        int w03;
        int w04;
        int w05;
        if (context == null) {
            return;
        }
        int i = etb.j5;
        if (atbVar != null) {
            w0 = atbVar.g(i);
            w02 = atbVar.g(etb.h5);
            atbVar.g(etb.Aj);
            atbVar.g(etb.Ej);
            atbVar.g(etb.E8);
            atbVar.g(etb.G8);
            atbVar.g(etb.i6);
            w03 = atbVar.g(etb.Ji);
            w04 = atbVar.g(etb.Fi);
            w05 = atbVar.g(etb.Hi);
        } else {
            w0 = etb.w0(null, i, false);
            w02 = etb.w0(null, etb.h5, false);
            etb.w0(null, etb.Aj, false);
            etb.w0(null, etb.Ej, false);
            etb.w0(null, etb.E8, false);
            etb.w0(null, etb.G8, false);
            etb.w0(null, etb.i6, false);
            w03 = etb.w0(null, etb.Ji, false);
            w04 = etb.w0(null, etb.Fi, false);
            w05 = etb.w0(null, etb.Hi, false);
        }
        int i2 = w04;
        int i3 = w05;
        int i4 = w02;
        int i5 = w03;
        sed sedVar = new sed(context, atbVar);
        ((yx0) sedVar.a).u0 = false;
        int[] iArr = {0, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        pi piVar = new pi(context, atbVar, iArr);
        piVar.setMinValue(0);
        piVar.setMaxValue(16);
        piVar.setTextColor(w0);
        piVar.setValue(0);
        piVar.setFormatter(new og(iArr, (byte) 0));
        qi qiVar = new qi(context, piVar, (byte) 0);
        qiVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        qiVar.addView(frameLayout, vxe.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(ue6.M0(2131753862, null));
        textView.setTextColor(w0);
        et2.s(textView, 1, 20.0f);
        frameLayout.addView(textView, vxe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 9));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        qiVar.addView(linearLayout, vxe.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        ri riVar = new ri(context, true, true, false, (byte) 0);
        linearLayout.addView(piVar, vxe.l(1.0f, 0, 270));
        riVar.setPadding(0, 0, 0, 0);
        riVar.setGravity(17);
        riVar.setTextColor(i5);
        riVar.setTextSize(gl.M(14.0f));
        riVar.setTypeface(gl.o());
        int M = gl.M(8.0f);
        riVar.setBackgroundDrawable(etb.i0(M, M, M, M, i2, i3, i3));
        qiVar.addView(riVar, vxe.t(-1, 48, 83, 16, 15, 16, 16));
        riVar.setText(ue6.M0(2131751391, null));
        piVar.setOnValueChangedListener(new m0(riVar, (byte) 15));
        riVar.setOnClickListener(new bg(iArr, piVar, gjVar, sedVar, (byte) 1));
        yx0 yx0Var = (yx0) sedVar.a;
        yx0Var.N = qiVar;
        yx0Var.show();
        yx0Var.o0(i4);
        yx0Var.H(i4);
    }

    public static void k0(Context context, atb atbVar, int i, TL_stars.StarGift starGift, long j, Runnable runnable) {
        TLObject b2 = fg7.s1(i).b2(j);
        LinearLayout i2 = nm9.i(context, 1);
        i2.addView(new xya(context, starGift, b2), vxe.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(context);
        cub.X(textView, etb.j5, atbVar);
        textView.setTextSize(1, 16.0f);
        nm9.q(null, null, 2131749357, new Object[]{bh3.G(null, null, b2)}, textView);
        i2.addView(textView, vxe.t(-1, -2, 48, 24, 0, 24, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
        alertDialog$Builder.n(i2);
        alertDialog$Builder.j(ue6.M0(2131749358, null), new sd(runnable, (byte) 1));
        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        alertDialog$Builder.o();
    }

    public static sed l(Context context, String str, String str2, TL_account.TL_birthday tL_birthday, vhc vhcVar, Runnable runnable, boolean z, boolean z2, atb atbVar) {
        int i;
        int i2;
        if (context == null) {
            return null;
        }
        sed sedVar = new sed(context, atbVar);
        ((yx0) sedVar.a).u0 = false;
        pu7 pu7Var = new pu7(context, atbVar);
        pu7Var.setTextOffset(gl.M(10.0f));
        pu7Var.setItemCount(5);
        pu7 pu7Var2 = new pu7(context, atbVar);
        pu7Var2.setItemCount(5);
        pu7Var2.setTextOffset(-gl.M(10.0f));
        pu7 pu7Var3 = new pu7(context, atbVar);
        pu7Var3.setItemCount(5);
        pu7Var3.setTextOffset(-gl.M(24.0f));
        hi hiVar = new hi(context, pu7Var, pu7Var2, pu7Var3);
        hiVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        hiVar.addView(frameLayout, vxe.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(str);
        nf4.x(textView, etb.j5, atbVar, 1, 20.0f);
        frameLayout.addView(textView, vxe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        hiVar.addView(linearLayout, vxe.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar = Calendar.getInstance();
        int i3 = calendar.get(1) - 149;
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i4 = calendar.get(5);
        int i5 = calendar.get(2);
        int i6 = calendar.get(1);
        int i7 = i6 + 1;
        wd wdVar = new wd(pu7Var3, i7, pu7Var, pu7Var2, i6, i5, i4);
        System.currentTimeMillis();
        TextView textView2 = new TextView(context);
        linearLayout.addView(pu7Var, vxe.l(0.25f, 0, 270));
        pu7Var.setMinValue(1);
        pu7Var.setMaxValue(31);
        pu7Var.setWrapSelectorWheel(false);
        pu7Var.setFormatter(new e((byte) 16));
        m0 m0Var = new m0(wdVar, (byte) 9);
        pu7Var.setOnScrollListener(m0Var);
        pu7Var2.setMinValue(0);
        pu7Var2.setMaxValue(11);
        pu7Var2.setWrapSelectorWheel(false);
        linearLayout.addView(pu7Var2, vxe.l(0.5f, 0, 270));
        pu7Var2.setFormatter(new e((byte) 17));
        pu7Var2.setOnScrollListener(m0Var);
        pu7Var3.setMinValue(i3);
        pu7Var3.setMaxValue(i7);
        pu7Var3.setWrapSelectorWheel(false);
        pu7Var3.setFormatter(new xd(i7, (byte) 0));
        linearLayout.addView(pu7Var3, vxe.l(0.25f, 0, 270));
        pu7Var3.setOnScrollListener(m0Var);
        if (tL_birthday != null) {
            pu7Var.setValue(tL_birthday.day);
            pu7Var2.setValue(tL_birthday.month - 1);
            if ((tL_birthday.flags & 1) != 0) {
                pu7Var3.setValue(tL_birthday.year);
            } else {
                pu7Var3.setValue(i7);
            }
        } else {
            pu7Var.setValue(calendar.get(5));
            pu7Var2.setValue(calendar.get(2));
            pu7Var3.setValue(i7);
        }
        wdVar.run();
        if (runnable != null) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            t96 t96Var = new t96(context, null);
            t96Var.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
            t96Var.setTextSize(1, 13.0f);
            cub.X(t96Var, etb.q5, atbVar);
            cub.G(t96Var, etb.Xc, atbVar);
            t96Var.setGravity(17);
            frameLayout2.addView(t96Var, vxe.e(-2, -2, 17));
            hiVar.addView(frameLayout2, vxe.o(-1, -2));
            int i8 = dgc.t0;
            yd ydVar = new yd(i8, t96Var, (byte) 0);
            ydVar.run();
            or7.f(i8).h(frameLayout2, or7.k0, new wf2(ydVar, (byte) 3));
            pw2.r(i8).D(false);
        }
        if (z) {
            o51 o51Var = new o51(atbVar, context, false);
            o51Var.i(ue6.M0(2131751627, null), false, true);
            o51Var.setOnClickListener(new zd(pu7Var3, i7, wdVar, (byte) 0));
            hiVar.addView(o51Var, vxe.t(-1, 48, 83, 16, 15, 16, 4));
        }
        textView2.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        textView2.setGravity(17);
        cub.X(textView2, etb.Ji, atbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(gl.o());
        textView2.setText(str2);
        int M = gl.M(24.0f);
        int i9 = etb.Fi;
        int v0 = etb.v0(i9, atbVar);
        int i10 = etb.Hi;
        int v02 = etb.v0(i10, atbVar);
        rf0 i0 = etb.i0(M, M, M, M, v0, v02, v02);
        ytb M2 = cub.M(i9);
        ytb M3 = cub.M(i10);
        textView2.setBackground(i0);
        cub.j(textView2, i0, M2, M3, atbVar);
        g4f.b(textView2, 0.02f, 1.2f);
        if (z) {
            i = 0;
        } else {
            i = 15;
        }
        if (z2) {
            i2 = 0;
        } else {
            i2 = 16;
        }
        hiVar.addView(textView2, vxe.t(-1, 48, 83, 16, i, 16, i2));
        textView2.setOnClickListener(new ae(pu7Var, pu7Var2, pu7Var3, i7, sedVar, vhcVar));
        if (z2) {
            o51 o51Var2 = new o51(atbVar, context, false);
            o51Var2.i(ue6.M0(2131753700, null), false, true);
            o51Var2.f();
            o51Var2.setOnClickListener(new t(sedVar, vhcVar, (byte) 12));
            hiVar.addView(o51Var2, vxe.t(-1, 48, 83, 16, 4, 16, 16));
        }
        ((yx0) sedVar.a).N = hiVar;
        return sedVar;
    }

    public static void l0(Context context, atb atbVar, String str, boolean z, final ohc ohcVar) {
        int i;
        if (!gl.D1(context)) {
            return;
        }
        final hd[] hdVarArr = new hd[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
        String M0 = ue6.M0(2131747496, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextSize(1, 14.0f);
        int i2 = etb.j5;
        cub.X(textView, i2, atbVar);
        textView.setGravity(17);
        textView.setMaxLines(5);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(gl.M(14.0f), gl.M(12.0f), gl.M(14.0f), gl.M(12.0f));
        ShapeDrawable b0 = etb.b0(gl.M(22.0f), etb.p1(0.06f, etb.v0(i2, atbVar)));
        ytb K = cub.K(0.06f, i2);
        textView.setBackground(b0);
        cub.j(textView, b0, K, null, atbVar);
        final vh2 vh2Var = new vh2(1, atbVar, context);
        vh2Var.setMultiline(true);
        vh2Var.getTextView().getLayoutParams().width = -1;
        vh2Var.getTextView().setSingleLine(false);
        vh2Var.getTextView().setMaxLines(3);
        vh2Var.getTextView().setTextSize(1, 16.0f);
        if (z) {
            i = 2131752850;
        } else {
            i = 2131752849;
        }
        vh2Var.e(ue6.M0(i, null), "", false, false, false);
        vh2Var.setOnClickListener(new pd(vh2Var, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(textView, vxe.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
        linearLayout.addView(vh2Var, vxe.t(-1, -2, 3, 8, 6, 8, 4));
        alertDialog$Builder.n(linearLayout);
        hdVar.a = Math.min(gl.M(320.0f), (gl.q.x * 85) / 100);
        alertDialog$Builder.j(ue6.M0(2131747534, null), new ed() {
            @Override
            public final void r(hd hdVar2, int i3) {
                byte b = r4;
                hd[] hdVarArr2 = hdVarArr;
                vh2 vh2Var2 = vh2Var;
                ohc ohcVar2 = ohcVar;
                switch (b) {
                    case 0:
                        ohcVar2.a(Boolean.TRUE, Boolean.valueOf(vh2Var2.b()));
                        hd hdVar3 = hdVarArr2[0];
                        if (hdVar3 != null) {
                            hdVar3.dismiss();
                            return;
                        }
                        return;
                    default:
                        ohcVar2.a(Boolean.FALSE, Boolean.valueOf(vh2Var2.b()));
                        hd hdVar4 = hdVarArr2[0];
                        if (hdVar4 != null) {
                            hdVar4.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        alertDialog$Builder.g(ue6.M0(2131752562, null), new ed() {
            @Override
            public final void r(hd hdVar2, int i3) {
                byte b = r4;
                hd[] hdVarArr2 = hdVarArr;
                vh2 vh2Var2 = vh2Var;
                ohc ohcVar2 = ohcVar;
                switch (b) {
                    case 0:
                        ohcVar2.a(Boolean.TRUE, Boolean.valueOf(vh2Var2.b()));
                        hd hdVar3 = hdVarArr2[0];
                        if (hdVar3 != null) {
                            hdVar3.dismiss();
                            return;
                        }
                        return;
                    default:
                        ohcVar2.a(Boolean.FALSE, Boolean.valueOf(vh2Var2.b()));
                        hd hdVar4 = hdVarArr2[0];
                        if (hdVar4 != null) {
                            hdVar4.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        hdVarArr[0] = alertDialog$Builder.o();
    }

    public static void m(org.telegram.ui.ActionBar.e r30, java.util.concurrent.atomic.AtomicBoolean r31, org.telegram.tgnet.TLRPC.User r32, java.lang.Runnable r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij.m(org.telegram.ui.ActionBar.e, java.util.concurrent.atomic.AtomicBoolean, org.telegram.tgnet.TLRPC$User, java.lang.Runnable):void");
    }

    public static void m0(Context context, String str, boolean z, boolean z2, boolean z3, boolean z4, long j, x01 x01Var, TLRPC.WebPage webPage, atb atbVar) {
        String scheme;
        boolean z5;
        boolean z6;
        if (!gl.D1(context)) {
            return;
        }
        if (str == null) {
            scheme = null;
        } else {
            scheme = Uri.parse(str).getScheme();
        }
        if (!y01.h(str) && z3 && !"mailto".equalsIgnoreCase(scheme)) {
            String d = y01.d(str, z);
            uf2 uf2Var = new uf2(context, str, j, z2, x01Var);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
            String M0 = ue6.M0(2131747496, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            TextView textView = new TextView(context);
            textView.setText(d);
            textView.setTextSize(1, 14.0f);
            int i = etb.j5;
            cub.X(textView, i, atbVar);
            textView.setGravity(17);
            textView.setMaxLines(5);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(gl.M(14.0f), gl.M(12.0f), gl.M(14.0f), gl.M(12.0f));
            ShapeDrawable b0 = etb.b0(gl.M(22.0f), etb.p1(0.06f, etb.v0(i, atbVar)));
            ytb K = cub.K(0.06f, i);
            textView.setBackground(b0);
            cub.j(textView, b0, K, null, atbVar);
            LinearLayout i2 = nm9.i(context, 1);
            i2.addView(textView, vxe.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
            int i3 = r3d.f;
            if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
                r3d r3dVar = new r3d(context, atbVar);
                r3dVar.setWebPage(webPage);
                i2.addView(r3dVar, vxe.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
            }
            alertDialog$Builder.n(i2);
            hdVar.a = Math.min(gl.M(320.0f), (gl.q.x * 85) / 100);
            alertDialog$Builder.j(ue6.M0(2131747534, null), new m0(uf2Var, (byte) 16));
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
            alertDialog$Builder.o();
            return;
        }
        Uri parse = Uri.parse(str);
        if (j == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z4 && Uri.parse(str).getPath().matches("^/\\w*/[^\\d]*(?:\\?startapp=.*?|)$")) {
            z6 = true;
        } else {
            z6 = false;
        }
        y01.t(context, parse, z5, z2, z6, x01Var, null, false, true, false, false);
    }

    public static void n(e eVar, TLRPC.User user, Runnable runnable, Runnable runnable2) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        ?? r5;
        Context context = eVar.getContext();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        t96 t96Var = new t96(context, null);
        or7.i(t96Var);
        cub.X(t96Var, etb.j5, null);
        cub.G(t96Var, etb.Xc, null);
        t96Var.setTextSize(1, 16.0f);
        if (ue6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        t96Var.setGravity(i | 48);
        FrameLayout frameLayout = new FrameLayout(context);
        hd hdVar = alertDialog$Builder.a;
        hdVar.H = (byte) 6;
        alertDialog$Builder.n(frameLayout);
        bc0 bc0Var = new bc0((atb) null);
        bc0Var.s(gl.M(18.0f));
        ne0 ne0Var = new ne0(context);
        ne0Var.setRoundRadius(gl.M(20.0f));
        if (ue6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(ne0Var, vxe.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        era eraVar = new era(context);
        cub.W(eraVar, etb.E8, null);
        eraVar.setTextSize(20);
        eraVar.setTypeface(gl.o());
        if (ue6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        eraVar.setGravity(i3 | 16);
        eraVar.setEllipsizeByGradient(true);
        eraVar.l(user.first_name, false);
        if (user.scam) {
            eraVar.i(etb.f1);
        } else if (user.fake) {
            eraVar.i(etb.g1);
        } else if (user.verified) {
            Drawable e = m00.e(context, 2131232819);
            int i11 = etb.z9;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            cub.x(eraVar, e, i11, null, mode);
            Drawable e2 = m00.e(context, 2131232820);
            cub.x(eraVar, e2, etb.A9, null, mode);
            eraVar.i(new co2(e, e2));
        }
        TextView textView = new TextView(context);
        cub.X(textView, etb.m5, null);
        zo8.w(textView, 1, 14.0f, 1, 1);
        textView.setSingleLine(true);
        if (ue6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        textView.setGravity(i4 | 16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new rd(user, eVar, alertDialog$Builder, (byte) 0));
        SpannableString valueOf = SpannableString.valueOf(ue6.M0(2131748081, null).concat("  "));
        zn2 zn2Var = new zn2(2131230878, 0);
        zn2Var.n = 1;
        zn2Var.c(gl.M(10.0f));
        valueOf.setSpan(zn2Var, valueOf.length() - 1, valueOf.length(), 33);
        textView.setText(valueOf);
        boolean z = ue6.a0;
        if (z) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        int i12 = i5 | 48;
        int i13 = 76;
        if (z) {
            i6 = 21;
        } else {
            i6 = 76;
        }
        float f = i6;
        if (z) {
            i7 = 76;
        } else {
            i7 = 21;
        }
        frameLayout.addView(eraVar, vxe.d(-1, -2.0f, i12, f, 0.0f, i7, 0.0f));
        boolean z2 = ue6.a0;
        if (z2) {
            i8 = 5;
        } else {
            i8 = 3;
        }
        int i14 = i8 | 48;
        if (z2) {
            i9 = 21;
        } else {
            i9 = 76;
        }
        float f2 = i9;
        if (!z2) {
            i13 = 21;
        }
        frameLayout.addView(textView, vxe.d(-1, -2.0f, i14, f2, 24.0f, i13, 0.0f));
        if (ue6.a0) {
            i10 = 5;
        } else {
            i10 = 3;
        }
        frameLayout.addView(t96Var, vxe.d(-2, -2.0f, i10 | 48, 24.0f, 57.0f, 24.0f, 1.0f));
        if (rgc.B(user)) {
            bc0Var.p = 0.8f;
            bc0Var.f(12);
            r5 = 0;
            ne0Var.n(null, null, bc0Var, user);
        } else {
            r5 = 0;
            bc0Var.p = 1.0f;
            eVar.getCurrentAccount();
            bc0Var.q(user);
            ne0Var.g(user, bc0Var);
        }
        alertDialog$Builder.j(ue6.M0(2131744562, r5), new sd(runnable, (byte) 0));
        alertDialog$Builder.g(ue6.M0(2131752562, r5), r5);
        eVar.showDialog(hdVar, false, new td(runnable2, (byte) 0));
        t96Var.setText(gl.O2(ue6.M0(2131752869, r5), -1, 0, new ud(hdVar, context, (byte) 0), r5));
    }

    public static void n0(e eVar, String str, boolean z, boolean z2) {
        o0(eVar, str, z, true, z2, false, null, null, null);
    }

    public static sed o(Activity activity, oi7 oi7Var, atb atbVar) {
        if (activity == null) {
            return null;
        }
        sed sedVar = new sed(activity, atbVar);
        ((yx0) sedVar.a).u0 = false;
        pu7 pu7Var = new pu7(activity, atbVar);
        pu7Var.setTextOffset(gl.M(10.0f));
        pu7Var.setItemCount(5);
        pu7 pu7Var2 = new pu7(activity, atbVar);
        pu7Var2.setItemCount(5);
        pu7Var2.setTextOffset(-gl.M(10.0f));
        pu7 pu7Var3 = new pu7(activity, atbVar);
        pu7Var3.setItemCount(5);
        pu7Var3.setTextOffset(-gl.M(24.0f));
        zh zhVar = new zh(activity, pu7Var, pu7Var2, pu7Var3, (byte) 6);
        zhVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        zhVar.addView(frameLayout, vxe.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(activity);
        textView.setText(ue6.M0(2131752089, null));
        nf4.x(textView, etb.j5, atbVar, 1, 20.0f);
        frameLayout.addView(textView, vxe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 10));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        zhVar.addView(linearLayout, vxe.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        System.currentTimeMillis();
        wb wbVar = new wb(activity, (byte) 7);
        linearLayout.addView(pu7Var, vxe.l(0.25f, 0, 270));
        pu7Var.setMinValue(1);
        pu7Var.setMaxValue(31);
        pu7Var.setWrapSelectorWheel(false);
        pu7Var.setFormatter(new ag((byte) 11));
        qf qfVar = new qf(pu7Var, pu7Var2, pu7Var3, (byte) 2);
        pu7Var.setOnValueChangedListener(qfVar);
        pu7Var2.setMinValue(0);
        pu7Var2.setMaxValue(11);
        pu7Var2.setWrapSelectorWheel(false);
        linearLayout.addView(pu7Var2, vxe.l(0.5f, 0, 270));
        pu7Var2.setFormatter(new ag((byte) 12));
        pu7Var2.setOnValueChangedListener(qfVar);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(1375315200000L);
        int i = calendar.get(1);
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i2 = calendar.get(1);
        pu7Var3.setMinValue(i);
        pu7Var3.setMaxValue(i2);
        pu7Var3.setWrapSelectorWheel(false);
        pu7Var3.setFormatter(new ag((byte) 13));
        linearLayout.addView(pu7Var3, vxe.l(0.25f, 0, 270));
        pu7Var3.setOnValueChangedListener(qfVar);
        pu7Var.setValue(31);
        pu7Var2.setValue(12);
        pu7Var3.setValue(i2);
        b(pu7Var, pu7Var2, pu7Var3);
        wbVar.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        wbVar.setGravity(17);
        cub.X(wbVar, etb.Ji, atbVar);
        wbVar.setTextSize(1, 14.0f);
        wbVar.setTypeface(gl.o());
        wbVar.setText(ue6.M0(2131748811, null));
        int M = gl.M(8.0f);
        int i3 = etb.Fi;
        int v0 = etb.v0(i3, atbVar);
        int i4 = etb.Hi;
        int v02 = etb.v0(i4, atbVar);
        rf0 i0 = etb.i0(M, M, M, M, v0, v02, v02);
        ytb M2 = cub.M(i3);
        ytb M3 = cub.M(i4);
        wbVar.setBackground(i0);
        cub.j(wbVar, i0, M2, M3, atbVar);
        zhVar.addView(wbVar, vxe.t(-1, 48, 83, 16, 15, 16, 16));
        wbVar.setOnClickListener(new wf(pu7Var, pu7Var2, pu7Var3, calendar, oi7Var, sedVar, (byte) 2));
        ((yx0) sedVar.a).N = zhVar;
        return sedVar;
    }

    public static void o0(e eVar, String str, boolean z, boolean z2, boolean z3, boolean z4, x01 x01Var, TLRPC.WebPage webPage, atb atbVar) {
        long j;
        if (eVar != null && eVar.getParentActivity() != null) {
            if (eVar instanceof ov1) {
                j = ((ov1) eVar).y8;
            } else {
                j = 0;
            }
            m0(eVar.getParentActivity(), str, z, z2, z3, z4, j, x01Var, webPage, atbVar);
        }
    }

    public static void p(e eVar, TLRPC.User user, boolean z) {
        String M0;
        String a0;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        if (eVar.getParentActivity() != null && user != null && !rgc.z(user) && dgc.h(eVar.getCurrentAccount()).e() != user.id) {
            eVar.getCurrentAccount();
            Activity parentActivity = eVar.getParentActivity();
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            if (z) {
                M0 = ue6.M0(2131743254, null);
                a0 = ue6.a0("VideoCallAlert", null, 2131743255, rgc.r(user));
            } else {
                M0 = ue6.M0(2131752604, null);
                a0 = ue6.a0("CallAlert", null, 2131752605, rgc.r(user));
            }
            TextView textView = new TextView(parentActivity);
            or7.i(textView);
            cub.X(textView, etb.j5, null);
            textView.setTextSize(1, 16.0f);
            int i6 = 3;
            if (ue6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(gl.T2(a0));
            bc0 bc0Var = new bc0((atb) null);
            bc0Var.s(gl.M(12.0f));
            bc0Var.p = 1.0f;
            eVar.getCurrentAccount();
            bc0Var.q(user);
            ne0 ne0Var = new ne0(parentActivity);
            ne0Var.setRoundRadius(gl.M(20.0f));
            ne0Var.g(user, bc0Var);
            if (ue6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            frameLayout.addView(ne0Var, vxe.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
            TextView textView2 = new TextView(parentActivity);
            nf4.x(textView2, etb.E8, null, 1, 20.0f);
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            if (ue6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 16);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(M0);
            boolean z2 = ue6.a0;
            if (z2) {
                i4 = 5;
            } else {
                i4 = 3;
            }
            int i7 = i4 | 48;
            int i8 = 76;
            if (z2) {
                i5 = 21;
            } else {
                i5 = 76;
            }
            float f = i5;
            if (!z2) {
                i8 = 21;
            }
            frameLayout.addView(textView2, vxe.d(-1, -2.0f, i7, f, 11.0f, i8, 0.0f));
            if (ue6.a0) {
                i6 = 5;
            }
            frameLayout.addView(textView, vxe.d(-2, -2.0f, i6 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
            alertDialog$Builder.n(frameLayout);
            alertDialog$Builder.j(ue6.M0(2131752607, null), new ah(eVar, user, z, (byte) 0));
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
            eVar.showDialog(alertDialog$Builder.a);
        }
    }

    public static void p0(Activity activity, int i, Runnable runnable, boolean z, atb atbVar) {
        boolean z2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i2 = fg7.s1(i).g3;
        if ((i2 & 1) != 0) {
            m00.s(null, 2131748432, arrayList, 0, arrayList2);
        }
        if ((i2 & 2) != 0) {
            m00.s(null, 2131748434, arrayList, 1, arrayList2);
        }
        if ((i2 & 4) != 0) {
            m00.s(null, 2131748430, arrayList, 3, arrayList2);
        }
        arrayList.add(ue6.M0(2131748433, null));
        arrayList2.add(2);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, activity);
        alertDialog$Builder.a.S = ue6.M0(2131748431, null);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            b79 b79Var = new b79(activity, atbVar);
            b79Var.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
            b79Var.setTag(Integer.valueOf(i3));
            a(b79Var, etb.g7, etb.E5, null);
            CharSequence charSequence = (CharSequence) arrayList.get(i3);
            if (wja.l0 == ((Integer) arrayList2.get(i3)).intValue()) {
                z2 = true;
            } else {
                z2 = false;
            }
            b79Var.b(charSequence, z2);
            int i4 = etb.i6;
            rf0 f0 = etb.f0(etb.w0(null, i4, false), 2, -1);
            ytb M = cub.M(i4);
            b79Var.setBackground(f0);
            cub.j(b79Var, f0, null, M, null);
            linearLayout.addView(b79Var);
            b79Var.setOnClickListener(new c0(arrayList2, runnable, alertDialog$Builder, (byte) 2));
        }
        if (!z) {
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        }
        hd o = alertDialog$Builder.o();
        if (z) {
            o.setCanceledOnTouchOutside(false);
        }
    }

    public static void q(org.telegram.ui.ActionBar.e r32, int r33, org.telegram.tgnet.TLRPC.User r34, org.telegram.tgnet.TLRPC.Chat r35, boolean r36, defpackage.mi7 r37, defpackage.atb r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij.q(org.telegram.ui.ActionBar.e, int, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, boolean, mi7, atb):void");
    }

    public static void q0(int i, atb atbVar, e eVar) {
        if (i != 0 && eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, eVar.getParentActivity());
            String M0 = ue6.M0(2131743561, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            if (i == 1) {
                hdVar.U = ue6.M0(2131751044, null);
            } else if (i == 2) {
                hdVar.U = ue6.M0(2131751056, null);
            } else if (i == 3) {
                hdVar.U = ue6.M0(2131751050, null);
            } else if (i == 4) {
                hdVar.U = ue6.M0(2131751043, null);
            } else if (i == 5) {
                hdVar.U = ue6.M0(2131751055, null);
            } else if (i == 6) {
                hdVar.U = ue6.M0(2131751049, null);
            } else if (i == 7) {
                hdVar.U = ue6.M0(2131751047, null);
            } else if (i == 8) {
                hdVar.U = ue6.M0(2131751048, null);
            } else if (i == 9) {
                hdVar.U = ue6.M0(2131751039, null);
            } else if (i == 10) {
                hdVar.U = ue6.M0(2131751051, null);
            } else if (i == 11) {
                hdVar.U = ue6.M0(2131751040, null);
            } else if (i == 12) {
                hdVar.U = ue6.M0(2131751052, null);
            } else if (i == 13) {
                hdVar.U = ue6.M0(2131751037, null);
            } else if (i == 14) {
                hdVar.U = ue6.M0(2131751038, null);
            } else if (i == 15) {
                hdVar.U = ue6.M0(2131751045, null);
            } else if (i == 16) {
                hdVar.U = ue6.M0(2131751046, null);
            } else if (i == 17) {
                hdVar.U = ue6.M0(2131751057, null);
            } else if (i == 18) {
                hdVar.U = ue6.M0(2131751058, null);
            } else if (i == 19) {
                hdVar.U = ue6.M0(2131751053, null);
            } else if (i == 20) {
                hdVar.U = ue6.M0(2131751054, null);
            } else if (i == 21) {
                hdVar.U = ue6.M0(2131751041, null);
            } else if (i == 22) {
                hdVar.U = ue6.M0(2131751042, null);
            }
            alertDialog$Builder.j(ue6.M0(2131747548, null), null);
            eVar.showDialog(hdVar, true, null);
        }
    }

    public static void r(e eVar, boolean z, TLRPC.Chat chat, TLRPC.User user, boolean z2, boolean z3, boolean z4, boolean z5, mi7 mi7Var) {
        atb atbVar;
        if (eVar != null) {
            atbVar = eVar.getResourceProvider();
        } else {
            atbVar = null;
        }
        s(eVar, z, false, chat, user, z2, z3, z4, z5, mi7Var, atbVar);
    }

    public static hd r0(e eVar, String str, String str2, atb atbVar) {
        if (eVar == null) {
            eVar = LaunchActivity.S();
        }
        if (str2 != null && eVar != null && eVar.getParentActivity() != null) {
            hd hdVar = L(eVar.getParentActivity(), str, str2, null, null, atbVar).a;
            eVar.showDialog(hdVar);
            return hdVar;
        }
        return null;
    }

    public static void s(final org.telegram.ui.ActionBar.e r44, final boolean r45, final boolean r46, final org.telegram.tgnet.TLRPC.Chat r47, final org.telegram.tgnet.TLRPC.User r48, final boolean r49, final boolean r50, boolean r51, final boolean r52, final defpackage.mi7 r53, final defpackage.atb r54) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij.s(org.telegram.ui.ActionBar.e, boolean, boolean, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$User, boolean, boolean, boolean, boolean, mi7, atb):void");
    }

    public static hd s0(e eVar, String str, CharSequence charSequence, String str2, boolean z, Runnable runnable) {
        TextView textView;
        hd M = M(eVar.getContext(), eVar.getResourceProvider(), str, charSequence, str2, runnable);
        eVar.showDialog(M);
        if (z && (textView = (TextView) M.c(-1)) != null) {
            cub.X(textView, etb.q7, null);
        }
        return M;
    }

    public static hd t(Activity activity, final long j, final long j2, final int i, final Runnable runnable, atb atbVar) {
        int i2;
        boolean z;
        SharedPreferences sharedPreferences = fg7.s1(dgc.t0).X3;
        final String p = pt7.p(j, j2, false);
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i3 != 0) {
            if (sharedPreferences.contains("color_" + p)) {
                i2 = rw6.g("color_", p, sharedPreferences, -16776961);
            } else if (bh3.y(j)) {
                i2 = sharedPreferences.getInt("GroupLed", -16776961);
            } else {
                i2 = sharedPreferences.getInt("MessagesLed", -16776961);
            }
        } else if (i == 1) {
            i2 = sharedPreferences.getInt("MessagesLed", -16776961);
        } else if (i == 0) {
            i2 = sharedPreferences.getInt("GroupLed", -16776961);
        } else if (i == 3) {
            i2 = sharedPreferences.getInt("StoriesLed", -16776961);
        } else if (i != 5 && i != 4) {
            i2 = sharedPreferences.getInt("ChannelLed", -16776961);
        } else {
            i2 = sharedPreferences.getInt("ReactionsLed", -16776961);
        }
        LinearLayout l = nf4.l(activity, 1);
        String[] strArr = {ue6.M0(2131751969, null), ue6.M0(2131751974, null), ue6.M0(2131751963, null), ue6.M0(2131751975, null), ue6.M0(2131751976, null), ue6.M0(2131751977, null), ue6.M0(2131751965, null), ue6.M0(2131751970, null), ue6.M0(2131751964, null)};
        final int[] iArr = {i2};
        for (int i4 = 0; i4 < 9; i4++) {
            b79 b79Var = new b79(activity, atbVar);
            b79Var.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
            b79Var.setTag(Integer.valueOf(i4));
            int i5 = dqb.e[i4];
            b79Var.a(i5, i5);
            String str = strArr[i4];
            if (i2 == dqb.f[i4]) {
                z = true;
            } else {
                z = false;
            }
            b79Var.b(str, z);
            l.addView(b79Var);
            b79Var.setOnClickListener(new mf(l, iArr));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, activity);
        String M0 = ue6.M0(2131748735, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(ue6.M0(2131745268, null), new ed() {
            @Override
            public final void r(hd hdVar2, int i6) {
                SharedPreferences.Editor edit = fg7.s1(dgc.t0).X3.edit();
                long j3 = j;
                int i7 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                int[] iArr2 = iArr;
                if (i7 != 0) {
                    edit.putInt(m00.i("color_", p), iArr2[0]);
                    pt7.n(dgc.t0).f(j3, j2);
                } else {
                    int i8 = i;
                    if (i8 == 1) {
                        edit.putInt("MessagesLed", iArr2[0]);
                    } else if (i8 == 0) {
                        edit.putInt("GroupLed", iArr2[0]);
                    } else if (i8 == 3) {
                        edit.putInt("StoriesLed", iArr2[0]);
                    } else if (i8 != 5 && i8 != 4) {
                        edit.putInt("ChannelLed", iArr2[0]);
                    } else {
                        edit.putInt("ReactionLed", iArr2[0]);
                    }
                    pt7.n(dgc.t0).g(i8);
                }
                edit.commit();
                runnable.run();
            }
        });
        alertDialog$Builder.h(ue6.M0(2131748734, null), new kf(j, i, runnable, (byte) 1));
        if (i3 != 0) {
            alertDialog$Builder.g(ue6.M0(2131751557, null), new o(p, runnable, (byte) 5));
        }
        return hdVar;
    }

    public static void t0(String str, e eVar) {
        Context context;
        if (str == null) {
            return;
        }
        if (eVar != null && eVar.getParentActivity() != null) {
            context = eVar.getParentActivity();
        } else {
            context = a.b;
        }
        Toast.makeText(context, str, 1).show();
    }

    public static void u(e eVar, String str, String str2, String str3) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
        String M0 = ue6.M0(2131751745, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ue6.a0("ContactNotRegistered", null, 2131751746, pw2.m(0, str, str2));
        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        alertDialog$Builder.j(ue6.M0(2131748920, null), new ye((byte) 0, str3, eVar));
        eVar.showDialog(hdVar);
    }

    public static hd u0(Context context, String str, boolean z) {
        if (context == null || str == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = ue6.M0(2131689472, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = str;
        alertDialog$Builder.j(ue6.M0(2131747548, null), null);
        if (z) {
            alertDialog$Builder.g(ue6.M0(2131743466, null), new pg(context, (byte) 1));
        }
        return alertDialog$Builder.o();
    }

    public static AlertDialog$Builder v(Activity activity, final oi7 oi7Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        int i = etb.L5;
        alertDialog$Builder.l(2131624120, 72, etb.w0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.a.U = gl.T2(ue6.M0(2131751731, null));
        alertDialog$Builder.j(ue6.M0(2131751730, null), new ed() {
            @Override
            public final void r(hd hdVar, int i2) {
                byte b = r2;
                oi7 oi7Var2 = oi7Var;
                switch (b) {
                    case 0:
                        oi7Var2.a(1);
                        return;
                    default:
                        oi7Var2.a(0);
                        return;
                }
            }
        });
        alertDialog$Builder.g(ue6.M0(2131751729, null), new ed() {
            @Override
            public final void r(hd hdVar, int i2) {
                byte b = r2;
                oi7 oi7Var2 = oi7Var;
                switch (b) {
                    case 0:
                        oi7Var2.a(1);
                        return;
                    default:
                        oi7Var2.a(0);
                        return;
                }
            }
        });
        return alertDialog$Builder;
    }

    public static void v0(pu7 pu7Var, pu7 pu7Var2, pu7 pu7Var3) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(2, pu7Var2.getValue());
        calendar.set(1, pu7Var3.getValue());
        pu7Var.setMinValue(1);
        pu7Var.setMaxValue(calendar.getActualMaximum(5));
    }

    public static AlertDialog$Builder w(Context context, int i, int i2, int i3, int i4, int i5, int i6, String str, final boolean z, af afVar) {
        if (context == null) {
            return null;
        }
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        final pu7 pu7Var = new pu7(context, null);
        final pu7 pu7Var2 = new pu7(context, null);
        final pu7 pu7Var3 = new pu7(context, null);
        linearLayout.addView(pu7Var2, vxe.l(0.3f, 0, -2));
        pu7Var2.setOnScrollListener(new mu7() {
            @Override
            public final void b(int i7) {
                byte b = r5;
                pu7 pu7Var4 = pu7Var3;
                pu7 pu7Var5 = pu7Var;
                pu7 pu7Var6 = pu7Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i7 == 0) {
                            ij.d(pu7Var6, pu7Var5, pu7Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i7 == 0) {
                            ij.d(pu7Var6, pu7Var5, pu7Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i7 == 0) {
                            ij.d(pu7Var6, pu7Var5, pu7Var4);
                            return;
                        }
                        return;
                }
            }
        });
        pu7Var.setMinValue(0);
        pu7Var.setMaxValue(11);
        linearLayout.addView(pu7Var, vxe.l(0.3f, 0, -2));
        pu7Var.setFormatter(new e((byte) 22));
        pu7Var.setOnValueChangedListener(new qf(pu7Var2, pu7Var, pu7Var3, (byte) 0));
        pu7Var.setOnScrollListener(new mu7() {
            @Override
            public final void b(int i7) {
                byte b = r5;
                pu7 pu7Var4 = pu7Var3;
                pu7 pu7Var5 = pu7Var;
                pu7 pu7Var6 = pu7Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i7 == 0) {
                            ij.d(pu7Var6, pu7Var5, pu7Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i7 == 0) {
                            ij.d(pu7Var6, pu7Var5, pu7Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i7 == 0) {
                            ij.d(pu7Var6, pu7Var5, pu7Var4);
                            return;
                        }
                        return;
                }
            }
        });
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i7 = calendar.get(1);
        pu7Var3.setMinValue(i + i7);
        pu7Var3.setMaxValue(i2 + i7);
        pu7Var3.setValue(i7 + i3);
        linearLayout.addView(pu7Var3, vxe.l(0.4f, 0, -2));
        pu7Var3.setOnValueChangedListener(new qf(pu7Var2, pu7Var, pu7Var3, (byte) 1));
        pu7Var3.setOnScrollListener(new mu7() {
            @Override
            public final void b(int i72) {
                byte b = r5;
                pu7 pu7Var4 = pu7Var3;
                pu7 pu7Var5 = pu7Var;
                pu7 pu7Var6 = pu7Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i72 == 0) {
                            ij.d(pu7Var6, pu7Var5, pu7Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i72 == 0) {
                            ij.d(pu7Var6, pu7Var5, pu7Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i72 == 0) {
                            ij.d(pu7Var6, pu7Var5, pu7Var4);
                            return;
                        }
                        return;
                }
            }
        });
        v0(pu7Var2, pu7Var, pu7Var3);
        if (z) {
            d(pu7Var2, pu7Var, pu7Var3);
        }
        if (i4 != -1) {
            pu7Var2.setValue(i4);
            pu7Var.setValue(i5);
            pu7Var3.setValue(i6);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(linearLayout);
        alertDialog$Builder.j(ue6.M0(2131745268, null), new rf(z, pu7Var2, pu7Var, pu7Var3, afVar));
        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        return alertDialog$Builder;
    }

    public static void x(Context context, String str, String str2, long j, gj gjVar) {
        if (context == null) {
            return;
        }
        int w0 = etb.w0(null, etb.j5, false);
        int w02 = etb.w0(null, etb.h5, false);
        etb.w0(null, etb.Aj, false);
        etb.w0(null, etb.Ej, false);
        etb.w0(null, etb.E8, false);
        etb.w0(null, etb.G8, false);
        etb.w0(null, etb.i6, false);
        int w03 = etb.w0(null, etb.Ji, false);
        int w04 = etb.w0(null, etb.Fi, false);
        int w05 = etb.w0(null, etb.Hi, false);
        sed sedVar = new sed(context, null);
        ((yx0) sedVar.a).u0 = false;
        pu7 pu7Var = new pu7(context, null);
        pu7Var.setTextColor(w0);
        pu7Var.setTextOffset(gl.M(10.0f));
        pu7Var.setItemCount(5);
        pu7 pu7Var2 = new pu7(context, null);
        pu7Var2.setItemCount(5);
        pu7Var2.setTextColor(w0);
        pu7Var2.setTextOffset(-gl.M(10.0f));
        pu7 pu7Var3 = new pu7(context, null);
        pu7Var3.setItemCount(5);
        pu7Var3.setTextColor(w0);
        pu7Var3.setTextOffset(-gl.M(34.0f));
        pu7 pu7Var4 = pu7Var;
        zh zhVar = new zh(context, pu7Var4, pu7Var2, pu7Var3, (byte) 2);
        zhVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        zhVar.addView(frameLayout, vxe.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextColor(w0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        frameLayout.addView(textView, vxe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 4));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        zhVar.addView(linearLayout, vxe.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar = Calendar.getInstance();
        wb wbVar = new wb(context, (byte) 2);
        linearLayout.addView(pu7Var4, vxe.l(0.5f, 0, 270));
        pu7Var4.setMinValue(0);
        pu7Var4.setMaxValue(365);
        pu7Var4.setWrapSelectorWheel(false);
        pu7Var4.setFormatter(new e((byte) 25));
        he heVar = new he(pu7Var4, pu7Var2, pu7Var3, (byte) 1);
        pu7Var4.setOnValueChangedListener(heVar);
        pu7Var2.setMinValue(0);
        pu7Var2.setMaxValue(23);
        linearLayout.addView(pu7Var2, vxe.l(0.2f, 0, 270));
        pu7Var2.setFormatter(new e((byte) 26));
        pu7Var2.setOnValueChangedListener(heVar);
        pu7Var3.setMinValue(0);
        pu7Var3.setMaxValue(59);
        pu7Var3.setValue(0);
        pu7Var3.setFormatter(new e((byte) 27));
        linearLayout.addView(pu7Var3, vxe.l(0.3f, 0, 270));
        pu7Var3.setOnValueChangedListener(heVar);
        if (j > 0 && j != 2147483646) {
            long j2 = j * 1000;
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(11, 0);
            int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
            calendar.setTimeInMillis(j2);
            if (timeInMillis >= 0) {
                pu7Var3.setValue(calendar.get(12));
                pu7Var2.setValue(calendar.get(11));
                pu7Var4 = pu7Var4;
                pu7Var4.setValue(timeInMillis);
            } else {
                pu7Var4 = pu7Var4;
            }
        }
        g(null, null, 0L, 0L, 0, pu7Var4, pu7Var2, pu7Var3);
        wbVar.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        wbVar.setGravity(17);
        wbVar.setTextColor(w03);
        wbVar.setTextSize(1, 14.0f);
        wbVar.setTypeface(gl.o());
        int M = gl.M(8.0f);
        wbVar.setBackgroundDrawable(etb.i0(M, M, M, M, w04, w05, w05));
        wbVar.setText(str2);
        zhVar.addView(wbVar, vxe.t(-1, 48, 83, 16, 15, 16, 16));
        wbVar.setOnClickListener(new wf(pu7Var4, pu7Var2, pu7Var3, calendar, gjVar, sedVar, (byte) 0));
        yx0 yx0Var = (yx0) sedVar.a;
        yx0Var.N = zhVar;
        yx0Var.show();
        yx0Var.o0(w02);
        yx0Var.H(w02);
    }

    public static void y(final org.telegram.ui.ActionBar.e r44, final org.telegram.tgnet.TLRPC.User r45, final org.telegram.tgnet.TLRPC.Chat r46, final org.telegram.tgnet.TLRPC.EncryptedChat r47, final org.telegram.tgnet.TLRPC.ChatFull r48, final long r49, final defpackage.z77 r51, final android.util.SparseArray[] r52, final defpackage.u77 r53, final int r54, final int r55, org.telegram.tgnet.TLRPC.ChannelParticipant[] r56, final java.lang.Runnable r57, final defpackage.vm1 r58, final defpackage.atb r59) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij.y(org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$EncryptedChat, org.telegram.tgnet.TLRPC$ChatFull, long, z77, android.util.SparseArray[], u77, int, int, org.telegram.tgnet.TLRPC$ChannelParticipant[], java.lang.Runnable, vm1, atb):void");
    }

    public static hd z(LaunchActivity launchActivity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
        String M0 = ue6.M0(2131748463, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ue6.M0(2131748464, null);
        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        alertDialog$Builder.j(ue6.M0(2131748466, null), new od(launchActivity, (byte) 2));
        return hdVar;
    }
}
