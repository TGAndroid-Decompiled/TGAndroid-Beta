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
public abstract class qj {
    public static final Pattern a = Pattern.compile("^([a-zA-Z][a-zA-Z0-9+\\-.]*://)?([a-zA-Z0-9\\-]+\\.)+[a-zA-Z]{2,}(:\\d+)?(/[^\\s]*)?$");

    public static pd A(Activity activity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        SpannableStringBuilder T2 = ol.T2(pf6.M0(2131747018, null));
        pd pdVar = alertDialog$Builder.a;
        pdVar.U = T2;
        int i = xtb.L5;
        alertDialog$Builder.l(2131624122, 72, xtb.w0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(pf6.M0(2131747014, null), new ve(activity, (byte) 0));
        alertDialog$Builder.g(pf6.M0(2131751729, null), null);
        return pdVar;
    }

    public static pd B(Activity activity, boolean z, TLRPC.User user, ij7 ij7Var, stb stbVar) {
        int i;
        int i2;
        int w0;
        boolean z2;
        int[] iArr = new int[1];
        String[] strArr = {pf6.M0(2131745332, null), pf6.M0(2131745331, null), pf6.M0(2131745330, null), pf6.M0(2131745329, null)};
        LinearLayout m = wt2.m(activity, 1);
        m.setPadding(0, 0, 0, ol.M(4.0f));
        TextView textView = new TextView(activity);
        if (z) {
            textView.setText(pf6.M0(2131748587, null));
        } else if (user != null) {
            textView.setText(pf6.a0(null, null, 2131748584, mhc.k(user, true)));
        } else {
            textView.setText(pf6.M0(2131748585, null));
        }
        vub.X(textView, xtb.j5, stbVar);
        textView.setTextSize(1, 16.0f);
        int i3 = 3;
        if (pf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        if (pf6.a0) {
            i3 = 5;
        }
        int i4 = i3 | 48;
        if (z) {
            i2 = 4;
        } else {
            i2 = 0;
        }
        m.addView(textView, tye.t(-2, -2, i4, 24, i2, 24, 8));
        for (int i5 = 0; i5 < 4; i5++) {
            t79 t79Var = new t79(activity, stbVar);
            t79Var.d = (byte) 42;
            t79Var.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
            t79Var.setTag(Integer.valueOf(i5));
            a(t79Var, xtb.g7, xtb.E5, stbVar);
            String str = strArr[i5];
            if (iArr[0] == i5) {
                z2 = true;
            } else {
                z2 = false;
            }
            t79Var.b(str, z2);
            m.addView(t79Var);
            t79Var.setOnClickListener(new uf(iArr, m));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, activity);
        pd pdVar = alertDialog$Builder.a;
        if (z) {
            pdVar.S = pf6.M0(2131748586, null);
        } else {
            int i6 = xtb.L5;
            if (stbVar != null) {
                w0 = stbVar.g(i6);
            } else {
                w0 = xtb.w0(null, i6, false);
            }
            pdVar.c0 = new dka(activity, 0);
            pdVar.d0 = w0;
            pdVar.e0 = -1;
            if (stbVar == null) {
                alertDialog$Builder.m(i6, null);
            }
        }
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(pf6.M0(2131745174, null), new o(iArr, ij7Var, (byte) 7));
        alertDialog$Builder.h(pf6.M0(2131752562, null), null);
        return pdVar;
    }

    public static ky0 C(final long j, final long j2, final stb stbVar, final e eVar) {
        if (eVar.getParentActivity() == null) {
            return null;
        }
        ky0 i = op8.i(eVar.getParentActivity(), false, 1, stbVar);
        i.O = pf6.M0(2131747638, null);
        i.P = true;
        CharSequence[] charSequenceArr = {pf6.a0("MuteFor", null, 2131748055, pf6.G(1, "Hours", new Object[0])), pf6.a0("MuteFor", null, 2131748055, pf6.G(8, "Hours", new Object[0])), pf6.a0("MuteFor", null, 2131748055, pf6.G(2, "Days", new Object[0])), pf6.M0(2131748056, null)};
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
                fu7.n(ygc.t0).T(j, i3, j2);
                e eVar2 = eVar;
                if (b41.a(eVar2)) {
                    b41.z(eVar2, i3, 0, stbVar).j();
                }
            }
        };
        i.L = charSequenceArr;
        i.K = onClickListener;
        return i;
    }

    public static void D(Context context, stb stbVar, oj ojVar) {
        int w0;
        int w02;
        int w03;
        int w04;
        int w05;
        if (context == null) {
            return;
        }
        int i = xtb.j5;
        if (stbVar != null) {
            w0 = stbVar.g(i);
            w02 = stbVar.g(xtb.h5);
            stbVar.g(xtb.Aj);
            stbVar.g(xtb.Ej);
            stbVar.g(xtb.E8);
            stbVar.g(xtb.G8);
            stbVar.g(xtb.i6);
            w03 = stbVar.g(xtb.Ji);
            w04 = stbVar.g(xtb.Fi);
            w05 = stbVar.g(xtb.Hi);
        } else {
            w0 = xtb.w0(null, i, false);
            w02 = xtb.w0(null, xtb.h5, false);
            xtb.w0(null, xtb.Aj, false);
            xtb.w0(null, xtb.Ej, false);
            xtb.w0(null, xtb.E8, false);
            xtb.w0(null, xtb.G8, false);
            xtb.w0(null, xtb.i6, false);
            w03 = xtb.w0(null, xtb.Ji, false);
            w04 = xtb.w0(null, xtb.Fi, false);
            w05 = xtb.w0(null, xtb.Hi, false);
        }
        int i2 = w04;
        int i3 = w05;
        sfd sfdVar = new sfd(context, stbVar);
        ((ky0) sfdVar.a).u0 = false;
        int[] iArr = {30, 60, 120, 180, 480, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        dj djVar = new dj(context, stbVar, iArr);
        djVar.setMinValue(0);
        djVar.setMaxValue(20);
        djVar.setTextColor(w0);
        djVar.setValue(0);
        djVar.setFormatter(new wg(iArr, (byte) 1));
        yi yiVar = new yi(context, djVar, (byte) 1);
        yiVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        yiVar.addView(frameLayout, tye.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(pf6.M0(2131748053, null));
        textView.setTextColor(w0);
        wt2.t(textView, 1, 20.0f);
        frameLayout.addView(textView, tye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 13));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        yiVar.addView(linearLayout, tye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        xb xbVar = new xb(context, (byte) 6);
        linearLayout.addView(djVar, tye.l(1.0f, 0, 270));
        djVar.setOnValueChangedListener(new ig((byte) 18));
        xbVar.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
        xbVar.setGravity(17);
        xbVar.setTextColor(w03);
        xbVar.setTextSize(1, 14.0f);
        xbVar.setTypeface(ol.o());
        int M = ol.M(8.0f);
        xbVar.setBackgroundDrawable(xtb.i0(M, M, M, M, i2, i3, i3));
        xbVar.setText(pf6.M0(2131753851, null));
        yiVar.addView(xbVar, tye.t(-1, 48, 83, 16, 15, 16, 16));
        xbVar.setOnClickListener(new jg(iArr, djVar, ojVar, sfdVar, (byte) 2));
        ky0 ky0Var = (ky0) sfdVar.a;
        ky0Var.N = yiVar;
        ky0Var.show();
        ky0Var.o0(w02);
        ky0Var.H(w02);
    }

    public static AlertDialog$Builder E(Context context, String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = str;
        HashMap hashMap = new HashMap();
        int i = xtb.L5;
        hashMap.put("info1", Integer.valueOf(xtb.w0(null, i, false)));
        hashMap.put("info2", Integer.valueOf(xtb.w0(null, i, false)));
        alertDialog$Builder.l(2131624110, 52, xtb.w0(null, i, false), hashMap);
        alertDialog$Builder.m(i, null);
        pdVar.X = true;
        alertDialog$Builder.j(pf6.M0(2131751998, null), null);
        pdVar.U = str2;
        return alertDialog$Builder;
    }

    public static pd F(Activity activity, long j, final long j2, int i, final Runnable runnable, stb stbVar) {
        int i2;
        int i3;
        char c;
        CharSequence[] charSequenceArr;
        boolean z;
        final long j3 = j;
        final int i4 = i;
        final SharedPreferences sharedPreferences = zg7.s1(ygc.t0).X3;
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
            charSequenceArr = new String[]{pf6.M0(2131747594, null), pf6.M0(2131747596, null), pf6.M0(2131747595, null), pf6.M0(2131747597, null), pf6.M0(2131747593, null)};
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
                charSequenceArr2[0] = pf6.M0(2131747596, null);
                charSequenceArr2[1] = pf6.M0(2131747595, null);
                charSequenceArr2[c] = pf6.M0(2131747597, null);
                charSequenceArr2[3] = pf6.M0(2131747593, null);
                charSequenceArr = charSequenceArr2;
            }
            c = 2;
            CharSequence[] charSequenceArr22 = new String[4];
            charSequenceArr22[0] = pf6.M0(2131747596, null);
            charSequenceArr22[1] = pf6.M0(2131747595, null);
            charSequenceArr22[c] = pf6.M0(2131747597, null);
            charSequenceArr22[3] = pf6.M0(2131747593, null);
            charSequenceArr = charSequenceArr22;
        }
        LinearLayout m = wt2.m(activity, i2);
        int i7 = i3;
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, stbVar, activity);
        int i8 = i7;
        while (i8 < charSequenceArr.length) {
            t79 t79Var = new t79(activity, stbVar);
            t79Var.setPadding(ol.M(4.0f), i7, ol.M(4.0f), i7);
            t79Var.setTag(Integer.valueOf(i8));
            a(t79Var, xtb.g7, xtb.E5, stbVar);
            CharSequence charSequence = charSequenceArr[i8];
            if (iArr[i7] == i8) {
                z = 1;
            } else {
                z = i7;
            }
            t79Var.b(charSequence, z);
            m.addView(t79Var);
            t79Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    int i9;
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    int i10 = 0;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = zg7.s1(ygc.t0).X3.edit();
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
                        fu7.n(ygc.t0).f(j4, j2);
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
                        fu7.n(ygc.t0).g(i13);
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
        String M0 = pf6.M0(2131747620, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(pf6.M0(2131752562, null), null);
        return pdVar;
    }

    public static void G(int i, long j, w73 w73Var, Context context, TLRPC.Photo photo) {
        if (context != null) {
            ug ugVar = new ug(i, j, w73Var, context, photo);
            ky0 ky0Var = new ky0(1, (stb) w73Var, context, true);
            ky0Var.F();
            ky0Var.O = pf6.M0(2131745926, null);
            ky0Var.P = true;
            vg vgVar = new vg(new int[]{0, 6, 1, 2, 3, 4, 5, 100}, context, w73Var, ugVar, (byte) 0);
            ky0Var.L = new CharSequence[]{pf6.M0(2131745935, null), pf6.M0(2131745941, null), pf6.M0(2131745934, null), pf6.M0(2131745943, null), pf6.M0(2131745940, null), pf6.M0(2131745938, null), pf6.M0(2131745937, null), pf6.M0(2131745939, null)};
            ky0Var.M = new int[]{2131232103, 2131232343, 2131232346, 2131232076, 2131232342, 2131232345, 2131232347, 2131232344};
            ky0Var.K = vgVar;
            ky0Var.show();
        }
    }

    public static sfd H(final Context context, final long j, long j2, int i, boolean z, final oj ojVar, Runnable runnable, nj njVar, stb stbVar) {
        int i2;
        ViewGroup viewGroup;
        Context context2;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        boolean[] zArr;
        fv7 fv7Var;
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
        rd7 rd7Var;
        ky0 ky0Var;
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
        long e = ygc.h(ygc.t0).e();
        final sfd sfdVar = new sfd(context, stbVar);
        ((ky0) sfdVar.a).u0 = false;
        fv7 fv7Var2 = new fv7(context, stbVar);
        int i8 = njVar.a;
        int i9 = njVar.c;
        int i10 = njVar.b;
        fv7Var2.setTextColor(i8);
        fv7Var2.setTextOffset(ol.M(10.0f));
        fv7Var2.setItemCount(5);
        final ?? fv7Var3 = new fv7(context, stbVar);
        fv7Var3.setWrapSelectorWheel(true);
        fv7Var3.setAllItemsCount(24);
        fv7Var3.setItemCount(5);
        fv7Var3.setTextColor(i8);
        fv7Var3.setTextOffset(-ol.M(10.0f));
        final ?? fv7Var4 = new fv7(context, stbVar);
        fv7Var4.setWrapSelectorWheel(true);
        fv7Var4.setAllItemsCount(60);
        fv7Var4.setItemCount(5);
        fv7Var4.setTextColor(i8);
        fv7Var4.setTextOffset(-ol.M(34.0f));
        ?? frameLayout3 = new FrameLayout(context);
        ?? hiVar = new hi(context, fv7Var2, fv7Var3, fv7Var4, (byte) 1);
        hiVar.setClipToPadding(false);
        hiVar.setClipChildren(false);
        hiVar.setOrientation(1);
        frameLayout3.addView(hiVar, tye.c(-1.0f, -1));
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout3.addView(frameLayout4, tye.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
        FrameLayout frameLayout5 = new FrameLayout(context);
        hiVar.addView(frameLayout5, tye.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView4 = new TextView(context);
        if (j == e) {
            i2 = 0;
            textView4.setText(pf6.M0(2131745229, null));
        } else {
            i2 = 0;
            textView4.setText(pf6.M0(2131745574, null));
        }
        textView4.setTextColor(i8);
        textView4.setTextSize(1, 20.0f);
        textView4.setTypeface(ol.o());
        frameLayout5.addView(textView4, tye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView4.setOnTouchListener(new p8((byte) 12));
        boolean[] zArr4 = new boolean[1];
        zArr4[i2] = true;
        if (!uh3.D(j) || j == e || (X1 = zg7.s1(ygc.t0).X1(Long.valueOf(j))) == null || X1.bot || (userStatus = X1.status) == null || userStatus.expires <= 0) {
            viewGroup = hiVar;
            context2 = context;
            frameLayout = frameLayout5;
            frameLayout2 = frameLayout4;
            zArr = zArr4;
            fv7Var = fv7Var2;
            j3 = e;
            i3 = -1;
            r7Var = null;
        } else {
            String k = mhc.k(X1, true);
            if (k.length() > 10) {
                i7 = i2;
                k = k.substring(i7, 10).concat("…");
            } else {
                i7 = i2;
            }
            String str = k;
            frameLayout2 = frameLayout4;
            zArr = zArr4;
            viewGroup = hiVar;
            fv7Var = fv7Var2;
            j3 = e;
            i3 = -1;
            r7 r7Var4 = new r7(context, null, 0, njVar.a, false, stbVar);
            context2 = context;
            r7Var4.setLongClickEnabled(i7);
            r7Var4.setSubMenuOpenSide(2);
            r7Var4.setIcon(2131231250);
            r7Var4.setBackground(xtb.f0(i9, 1, -1));
            frameLayout = frameLayout5;
            frameLayout.addView(r7Var4, tye.d(40, 40.0f, 53, 0.0f, 8.0f, 5.0f, 0.0f));
            r7Var4.g(1, pf6.a0(null, null, 2131745565, str));
            r7Var4.setContentDescription(pf6.M0(2131754834, null));
            r7Var = r7Var4;
        }
        if (r7Var != null) {
            r7Var.setOnClickListener(new t(r7Var, njVar, (byte) 13));
            zArr2 = zArr;
            r7Var.setDelegate(new pe(ojVar, zArr2, sfdVar, (byte) 0));
        } else {
            zArr2 = zArr;
        }
        ?? imageView = new ImageView(context2);
        final l79 l79Var = new l79(2131624111, ol.M(24.0f), ol.M(24.0f), true, null);
        l79Var.E(true);
        l79Var.h = true;
        l79Var.start();
        l79Var.H(40);
        l79Var.K(40);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAnimation(l79Var);
        imageView.setColorFilter(new PorterDuffColorFilter(i8, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(xtb.f0(i9, 1, i3));
        frameLayout.addView(imageView, tye.d(40, 40.0f, 53, 0.0f, 8.0f, (r7Var != null ? 42 : 0) + 8, 0.0f));
        ?? linearLayout = new LinearLayout(context2);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        ViewGroup viewGroup3 = viewGroup;
        viewGroup3.addView((View) linearLayout, tye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar2 = Calendar.getInstance();
        final xb xbVar = new xb(context2, (byte) 1);
        linearLayout.addView(fv7Var, tye.l(0.5f, 0, 270));
        fv7Var.setMinValue(0);
        fv7Var.setMaxValue(365);
        fv7Var.setWrapSelectorWheel(false);
        fv7Var.setFormatter(new e((byte) 18));
        final fv7 fv7Var5 = fv7Var;
        final long j4 = j3;
        dv7 dv7Var = new dv7() {
            @Override
            public final void e(fv7 fv7Var6, int i11) {
                int i12;
                if (j4 == j) {
                    i12 = 1;
                } else {
                    i12 = 0;
                }
                qj.g(xb.this, null, 0L, 0L, i12, fv7Var5, fv7Var3, fv7Var4);
            }
        };
        fv7Var5.setOnValueChangedListener(dv7Var);
        fv7Var3.setMinValue(0);
        fv7Var3.setMaxValue(23);
        linearLayout.addView(fv7Var3, tye.l(0.2f, 0, 270));
        fv7Var3.setFormatter(new e((byte) 20));
        fv7Var3.setOnValueChangedListener(dv7Var);
        fv7Var4.setMinValue(0);
        fv7Var4.setMaxValue(59);
        fv7Var4.setValue(0);
        fv7Var4.setFormatter(new e((byte) 21));
        linearLayout.addView(fv7Var4, tye.l(0.3f, 0, 270));
        fv7Var4.setOnValueChangedListener(dv7Var);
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
                fv7Var4.setValue(calendar2.get(12));
                fv7Var3.setValue(calendar2.get(11));
                fv7Var5 = fv7Var5;
                fv7Var5.setValue(timeInMillis);
            } else {
                fv7Var5 = fv7Var5;
            }
        }
        final boolean[] zArr5 = {true};
        g(xbVar, null, 0L, 0L, j4 == j ? 1 : 0, fv7Var5, fv7Var3, fv7Var4);
        if (ConnectionsManager.getInstance(ygc.t0).isTestBackend()) {
            iArr = new int[]{0, 60, 300, 86400, 604800, 1209600, 2592000, 7862400, 15724800, 31536000};
            strArr = new String[]{pf6.M0(2131748243, null), "Every minute", "Every 5 minutes", pf6.M0(2131748245, null), pf6.M0(2131748242, null), pf6.M0(2131748246, null), pf6.M0(2131748244, null), pf6.M0(2131748248, null), pf6.M0(2131748247, null), pf6.M0(2131748241, null)};
            textView = null;
        } else {
            iArr = new int[]{0, 86400, 604800, 1209600, 2592000, 7862400, 15724800, 31536000};
            textView = null;
            strArr = new String[]{pf6.M0(2131748243, null), pf6.M0(2131748245, null), pf6.M0(2131748242, null), pf6.M0(2131748246, null), pf6.M0(2131748244, null), pf6.M0(2131748248, null), pf6.M0(2131748247, null), pf6.M0(2131748241, null)};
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
            rd7Var = textView3;
        } else {
            ?? frameLayout6 = new FrameLayout(context2);
            int v = xtb.v(i10, xtb.p1(0.075f, i8));
            String[] strArr3 = strArr;
            int p1 = xtb.p1(0.1f, i8);
            zArr3 = zArr2;
            textView3 = new TextView(context2);
            int[] iArr4 = iArr;
            calendar = calendar2;
            textView3.setTextSize(1, 13.0f);
            textView3.setTextColor(i8);
            i5 = 0;
            textView3.setPadding(ol.M(12.0f), 0, ol.M(12.0f), 0);
            int M = ol.M(14.0f);
            int v2 = xtb.v(v, p1);
            textView3.setBackground(xtb.i0(M, M, M, M, v, v2, v2));
            textView3.setGravity(17);
            i4 = i10;
            strArr2 = strArr3;
            rd7 rd7Var2 = new rd7(iArr4, iArr3, strArr2, textView3, (byte) 6);
            iArr2 = iArr4;
            rd7Var2.run();
            frameLayout6.addView(textView3, tye.d(-2, 28.0f, 1, 32.0f, 4.0f, 32.0f, 5.0f));
            ViewGroup viewGroup4 = viewGroup3;
            viewGroup4.addView((View) frameLayout6, tye.o(-1, -2));
            r7Var2 = r7Var;
            rd7Var = rd7Var2;
            textView2 = frameLayout6;
            viewGroup2 = viewGroup4;
        }
        xbVar.setPadding(ol.M(34.0f), i5, ol.M(34.0f), i5);
        xbVar.setGravity(17);
        xbVar.setTextColor(njVar.g);
        xbVar.setTextSize(1, 14.0f);
        xbVar.setTypeface(ol.o());
        int i11 = njVar.h;
        float[] fArr = new float[1];
        fArr[i5] = 24.0f;
        xbVar.setBackground(otb.e(i11, fArr));
        viewGroup2.addView(xbVar, tye.t(-1, 48, 83, 16, 15, 16, 16));
        int i12 = i4;
        final Calendar calendar3 = calendar;
        final boolean[] zArr6 = zArr3;
        xbVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                int i13;
                zArr5[0] = false;
                if (j4 == j) {
                    i13 = 1;
                } else {
                    i13 = 0;
                }
                fv7 fv7Var6 = fv7Var5;
                ki kiVar = fv7Var3;
                li liVar = fv7Var4;
                boolean g = qj.g(null, null, 0L, 0L, i13, fv7Var6, kiVar, liVar);
                long currentTimeMillis = System.currentTimeMillis();
                Calendar calendar4 = calendar3;
                calendar4.setTimeInMillis(currentTimeMillis);
                calendar4.add(6, fv7Var6.getValue());
                calendar4.set(11, kiVar.getValue());
                calendar4.set(12, liVar.getValue());
                if (g) {
                    calendar4.set(13, 0);
                    calendar4.set(14, 0);
                }
                boolean z2 = zArr6[0];
                ojVar.y((int) (calendar4.getTimeInMillis() / 1000), iArr3[0], z2);
                ((ky0) sfdVar.a).w0.run();
            }
        });
        ky0 ky0Var2 = (ky0) sfdVar.a;
        ky0Var2.N = frameLayout3;
        ky0Var2.show();
        ky0Var2.setOnDismissListener(new dg(runnable, zArr5));
        ky0Var2.o0(i12);
        ky0Var2.H(i12);
        if (textView3 != null) {
            String[] strArr4 = strArr2;
            r7Var3 = r7Var2;
            i6 = 1;
            view = imageView;
            ky0Var = ky0Var2;
            textView3.setOnClickListener(new fh(frameLayout2, stbVar, ky0Var, (FrameLayout) textView2, iArr2, strArr4, iArr3, (rd7) rd7Var));
        } else {
            ky0Var = ky0Var2;
            r7Var3 = r7Var2;
            i6 = 1;
            view = imageView;
        }
        final fk5[] fk5VarArr = new fk5[i6];
        final ky0 ky0Var3 = ky0Var;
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
                l79 l79Var2 = l79Var;
                int i18 = l79Var2.b0;
                if (!z2) {
                    if (i18 >= 40) {
                        l79Var2.H(0);
                    }
                    l79Var2.K(40);
                    l79Var2.start();
                } else {
                    if (i18 < 40) {
                        l79Var2.H(40);
                    }
                    l79Var2.K(80);
                    l79Var2.start();
                }
                fk5[] fk5VarArr2 = fk5VarArr;
                fk5 fk5Var = fk5VarArr2[0];
                if (fk5Var != null) {
                    fk5Var.f(true);
                    fk5VarArr2[0] = null;
                }
                zg7 s1 = zg7.s1(ygc.t0);
                long j6 = j;
                TLRPC.User X12 = s1.X1(Long.valueOf(j6));
                TLRPC.Chat M02 = zg7.s1(ygc.t0).M0(Long.valueOf(-j6));
                fk5 fk5Var2 = new fk5(context, 3);
                fk5VarArr2[0] = fk5Var2;
                fk5Var2.s();
                fk5Var2.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
                fk5Var2.r(20.0f);
                fk5Var2.t(ol.M(12.0f), ol.M(4.0f), xtb.p1(0.25f, -16777216));
                if (ne2.V(M02)) {
                    if (zArr8[0]) {
                        i17 = 2131745569;
                    } else {
                        i17 = 2131745573;
                    }
                    M0 = pf6.M0(i17, null);
                } else if (M02 == null && X12 != null) {
                    if (j6 == j4) {
                        if (zArr8[0]) {
                            i15 = 2131745566;
                        } else {
                            i15 = 2131745570;
                        }
                        M0 = pf6.M0(i15, null);
                    } else {
                        if (zArr8[0]) {
                            i14 = 2131745568;
                        } else {
                            i14 = 2131745572;
                        }
                        M0 = pf6.a0(null, null, i14, mhc.l(X12));
                    }
                } else {
                    if (zArr8[0]) {
                        i13 = 2131745567;
                    } else {
                        i13 = 2131745571;
                    }
                    M0 = pf6.M0(i13, null);
                }
                fk5Var2.u(M0);
                fk5Var2.d = 5000L;
                if (r7Var3 != null) {
                    i16 = 42;
                } else {
                    i16 = -8;
                }
                fk5Var2.o(1.0f, -(i16 + 20));
                fk5Var2.r0 = new bh(fk5Var2, (byte) 0);
                ky0 ky0Var4 = ky0Var3;
                ky0Var4.b.setClipToPadding(false);
                ky0Var4.b.setClipChildren(false);
                ky0Var4.b.addView(fk5Var2, tye.d(-1, 200.0f, 48, 0.0f, -194.0f, 0.0f, 0.0f));
                fk5Var2.w();
            }
        });
        return sfdVar;
    }

    public static sfd I(Context context, long j, oj ojVar, stb stbVar) {
        return H(context, j, -1L, 0, false, ojVar, null, new nj(stbVar), stbVar);
    }

    public static void J(Context context, long j, oj ojVar) {
        H(context, j, -1L, 0, false, ojVar, null, new nj(null), null);
    }

    public static AlertDialog$Builder K(Context context, String str, String str2) {
        return L(context, str, str2, null, null, null);
    }

    public static AlertDialog$Builder L(Context context, String str, String str2, String str3, Runnable runnable, stb stbVar) {
        if (context == null || str2 == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
        if (str == null) {
            str = pf6.M0(2131689472, null);
        }
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = str;
        pdVar.U = str2;
        if (str3 == null) {
            alertDialog$Builder.j(pf6.M0(2131747545, null), null);
            return alertDialog$Builder;
        }
        alertDialog$Builder.g(pf6.M0(2131752562, null), null);
        alertDialog$Builder.j(str3, new ae(runnable, (byte) 3));
        return alertDialog$Builder;
    }

    public static pd M(Context context, stb stbVar, String str, CharSequence charSequence, String str2, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = str;
        pdVar.U = charSequence;
        alertDialog$Builder.j(str2, new ae(runnable, (byte) 4));
        alertDialog$Builder.g(pf6.M0(2131752562, null), null);
        return pdVar;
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
            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), Integer.MIN_VALUE));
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

    public static void O(Context context, e eVar, String str, String str2, String str3, String str4, int i, String str5, stb stbVar, nj7 nj7Var) {
        View view;
        Activity X = ol.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        pd[] pdVarArr = new pd[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = str;
        pdVar.U = str2;
        ?? editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i2 = xtb.j5;
        vub.X(editTextBoldCursor, i2, stbVar);
        vub.D(editTextBoldCursor, xtb.Oi, stbVar);
        editTextBoldCursor.setHint(str3);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setInputType(147457);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setMaxLines(10);
        editTextBoldCursor.setPadding(ol.M(16.0f), ol.M(11.0f), ol.M(16.0f), ol.M(11.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.B(xtb.q6, stbVar);
        if (str4 != null) {
            editTextBoldCursor.setText(str4);
        }
        editTextBoldCursor.setOnEditorActionListener(new hf(editTextBoldCursor, i, nj7Var, pdVarArr, view, (byte) 0));
        editTextBoldCursor.addTextChangedListener(new ni(i, editTextBoldCursor));
        ShapeDrawable b0 = xtb.b0(ol.M(22.0f), xtb.p1(0.06f, xtb.v0(i2, stbVar)));
        rub K = vub.K(0.06f, i2);
        editTextBoldCursor.setBackground(b0);
        vub.j(editTextBoldCursor, b0, K, null, stbVar);
        LinearLayout j = dn9.j(context, 1);
        j.addView((View) editTextBoldCursor, tye.k(20.0f, 9.0f, 20.0f, 9.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(j);
        pdVar.a = Math.min(ol.M(320.0f), (ol.q.x * 85) / 100);
        alertDialog$Builder.j(str5, new jf((Object) editTextBoldCursor, i, nj7Var, (byte) 0));
        alertDialog$Builder.g(pf6.M0(2131752562, null), new e((byte) 19));
        pdVarArr[0] = pdVar;
        if (eVar != null) {
            ol.V2(X, eVar.getClassGuid());
        }
        pd pdVar2 = pdVarArr[0];
        pdVar2.k0 = false;
        pdVar2.setOnDismissListener(new kf(editTextBoldCursor, eVar, X, (byte) 0));
        pdVarArr[0].setOnShowListener(new lf(editTextBoldCursor, (byte) 0));
        pdVarArr[0].show();
        editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
    }

    public static void P(Context context, e eVar, stb stbVar, nj7 nj7Var) {
        O(context, eVar, pf6.M0(2131744442, null), pf6.M0(2131744449, null), pf6.M0(2131744423, null), null, 12, pf6.M0(2131751710, null), stbVar, nj7Var);
    }

    public static sfd Q(Context context, long j, final oj ojVar, stb stbVar, int i) {
        int i2;
        final int i3;
        int i4;
        int i5;
        int i6;
        int w0 = xtb.w0(null, xtb.j5, false);
        int w02 = xtb.w0(null, xtb.h5, false);
        xtb.w0(null, xtb.Aj, false);
        xtb.w0(null, xtb.Ej, false);
        xtb.w0(null, xtb.E8, false);
        xtb.w0(null, xtb.G8, false);
        int i7 = xtb.i6;
        xtb.w0(null, i7, false);
        int w03 = xtb.w0(null, xtb.Ji, false);
        int w04 = xtb.w0(null, xtb.Fi, false);
        xtb.w0(null, xtb.Hi, false);
        if (context == null) {
            return null;
        }
        final sfd sfdVar = new sfd(context, stbVar);
        ((ky0) sfdVar.a).u0 = false;
        final fv7 fv7Var = new fv7(context, stbVar);
        fv7Var.setTextColor(w0);
        fv7Var.setTextOffset(ol.M(10.0f));
        fv7Var.setItemCount(5);
        final ?? fv7Var2 = new fv7(context, stbVar);
        fv7Var2.setWrapSelectorWheel(true);
        fv7Var2.setAllItemsCount(24);
        fv7Var2.setItemCount(5);
        fv7Var2.setTextColor(w0);
        fv7Var2.setTextOffset(-ol.M(10.0f));
        final ?? fv7Var3 = new fv7(context, stbVar);
        fv7Var3.setWrapSelectorWheel(true);
        fv7Var3.setAllItemsCount(60);
        fv7Var3.setItemCount(5);
        fv7Var3.setTextColor(w0);
        fv7Var3.setTextOffset(-ol.M(34.0f));
        hi hiVar = new hi(context, fv7Var, fv7Var2, fv7Var3, (byte) 7);
        hiVar.setOrientation(1);
        LinearLayout j2 = dn9.j(context, 1);
        hiVar.addView(j2, tye.t(-1, -2, 51, 22, 0, 22, 4));
        TextView textView = new TextView(context);
        if (i == 1) {
            i2 = 2131744013;
        } else {
            i2 = 2131746809;
        }
        textView.setText(pf6.M0(i2, null));
        textView.setTextColor(w0);
        wt2.t(textView, 1, 20.0f);
        j2.addView(textView, tye.t(-2, -2, 51, 0, 12, 0, 0));
        textView.setOnTouchListener(new p8((byte) 2));
        TextView textView2 = new TextView(context);
        vub.X(textView2, xtb.z6, stbVar);
        wt2.r(14.0f, 1, 2131746808, textView2, null);
        j2.addView(textView2, tye.t(-2, -2, 51, 0, 2, 0, 0));
        textView2.setOnTouchListener(new p8((byte) 3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        hiVar.addView(linearLayout, tye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        long currentTimeMillis = System.currentTimeMillis();
        final Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i8 = calendar.get(1);
        ju2 ju2Var = zg7.s1(ygc.t0).l4.i;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        final long g = ju2Var.g(timeUnit) << 1;
        final long g2 = zg7.s1(ygc.t0).l4.j.g(timeUnit) - 86400;
        final xb xbVar = new xb(context, (byte) 8);
        linearLayout.addView(fv7Var, tye.l(0.5f, 0, 270));
        fv7Var.setMinValue(0);
        fv7Var.setMaxValue(365);
        fv7Var.setWrapSelectorWheel(false);
        fv7Var.setFormatter(new fe(i8, (byte) 1));
        if (i == 1) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        dv7 dv7Var = new dv7() {
            @Override
            public final void e(fv7 fv7Var4, int i9) {
                qj.g(xb.this, null, g, g2, i3, fv7Var, fv7Var2, fv7Var3);
            }
        };
        fv7Var.setOnValueChangedListener(dv7Var);
        fv7Var2.setMinValue(0);
        fv7Var2.setMaxValue(23);
        linearLayout.addView((View) fv7Var2, tye.l(0.2f, 0, 270));
        fv7Var2.setFormatter(new e((byte) 23));
        fv7Var2.setOnValueChangedListener(dv7Var);
        fv7Var3.setMinValue(0);
        fv7Var3.setMaxValue(59);
        fv7Var3.setValue(0);
        fv7Var3.setFormatter(new e((byte) 24));
        linearLayout.addView((View) fv7Var3, tye.l(0.3f, 0, 270));
        fv7Var3.setOnValueChangedListener(dv7Var);
        if (j > 0 && j != 2147483646) {
            long j3 = 1000 * j;
            i4 = w02;
            i5 = i7;
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(11, 0);
            int timeInMillis = (int) ((j3 - calendar.getTimeInMillis()) / 86400000);
            calendar.setTimeInMillis(j3);
            if (timeInMillis >= 0) {
                fv7Var3.setValue(calendar.get(12));
                fv7Var2.setValue(calendar.get(11));
                fv7Var.setValue(timeInMillis);
            }
        } else {
            i4 = w02;
            i5 = i7;
        }
        final boolean[] zArr = {true};
        g(xbVar, null, g, g2, i3, fv7Var, fv7Var2, fv7Var3);
        xbVar.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
        xbVar.setGravity(17);
        xbVar.setTextColor(w03);
        xbVar.setTextSize(1, 14.0f);
        xbVar.setTypeface(ol.o());
        xbVar.setBackground(otb.e(w04, 8.0f));
        hiVar.addView(xbVar, tye.t(-1, 48, 83, 16, 15, 16, 4));
        final int i9 = i3;
        xbVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                zArr[0] = false;
                long j4 = g;
                long j5 = g2;
                byte b = i9;
                fv7 fv7Var4 = fv7Var;
                ij ijVar = fv7Var2;
                jj jjVar = fv7Var3;
                boolean g3 = qj.g(null, null, j4, j5, b, fv7Var4, ijVar, jjVar);
                long epochMilli = LocalDate.now().plusDays(fv7Var4.getValue()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
                Calendar calendar2 = calendar;
                calendar2.setTimeInMillis(epochMilli);
                calendar2.set(11, ijVar.getValue());
                calendar2.set(12, jjVar.getValue());
                if (g3) {
                    calendar2.set(13, 0);
                }
                ojVar.y((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                ((ky0) sfdVar.a).w0.run();
            }
        });
        e5f.b(xbVar, 0.02f, 1.2f);
        xb xbVar2 = new xb(context, (byte) 9);
        xbVar2.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
        xbVar2.setGravity(17);
        if (i == 1) {
            i6 = 2131748214;
        } else {
            i6 = 2131746806;
        }
        xbVar2.setText(pf6.M0(i6, null));
        xbVar2.setTextColor(w04);
        xbVar2.setTextSize(1, 14.0f);
        int M = ol.M(8.0f);
        int i10 = xtb.d6;
        int w05 = xtb.w0(null, i10, false);
        int w06 = xtb.w0(null, i5, false);
        eg0 i0 = xtb.i0(M, M, M, M, w05, w06, w06);
        rub M2 = vub.M(i10);
        rub M3 = vub.M(i5);
        xbVar2.setBackground(i0);
        vub.j(xbVar2, i0, M2, M3, null);
        hiVar.addView(xbVar2, tye.t(-1, 48, 83, 16, 0, 16, 16));
        xbVar2.setOnClickListener(new c0(zArr, ojVar, sfdVar, (byte) 3));
        e5f.b(xbVar2, 0.02f, 1.2f);
        ky0 ky0Var = (ky0) sfdVar.a;
        ky0Var.N = hiVar;
        ky0Var.show();
        ky0Var.setOnDismissListener(new h5(zArr));
        ky0Var.o0(i4);
        ky0Var.H(i4);
        return sfdVar;
    }

    public static pd R(e eVar, stb stbVar) {
        URLSpan[] uRLSpanArr;
        if (eVar == null || eVar.getParentActivity() == null) {
            return null;
        }
        na6 na6Var = new na6(eVar.getParentActivity(), eVar.getResourceProvider());
        SpannableString spannableString = new SpannableString(Html.fromHtml(pf6.M0(2131753970, null).replace("\n", "<br>")));
        for (URLSpan uRLSpan : (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class)) {
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            spannableString.setSpan(new cj(uRLSpan.getURL(), eVar), spanStart, spanEnd, 0);
        }
        na6Var.setText(spannableString);
        na6Var.setTextSize(1, 16.0f);
        vub.G(na6Var, xtb.k5, stbVar);
        vub.C(na6Var, xtb.l5, stbVar);
        na6Var.setPadding(ol.M(23.0f), 0, ol.M(23.0f), 0);
        na6Var.setMovementMethod(new kl((byte) 0));
        vub.X(na6Var, xtb.j5, stbVar);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, eVar.getParentActivity());
        alertDialog$Builder.n(na6Var);
        String M0 = pf6.M0(2131753971, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        alertDialog$Builder.j(pf6.M0(2131753969, null), new h6(eVar, (byte) 3));
        alertDialog$Builder.g(pf6.M0(2131752562, null), null);
        return pdVar;
    }

    public static AlertDialog$Builder S(Context context, TLRPC.EncryptedChat encryptedChat, stb stbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
        alertDialog$Builder.a.S = pf6.M0(2131748330, null);
        fv7 fv7Var = new fv7(context, null);
        fv7Var.setMinValue(0);
        fv7Var.setMaxValue(20);
        int i = encryptedChat.ttl;
        if (i > 0 && i < 16) {
            fv7Var.setValue(i);
        } else if (i == 30) {
            fv7Var.setValue(16);
        } else if (i == 60) {
            fv7Var.setValue(17);
        } else if (i == 3600) {
            fv7Var.setValue(18);
        } else if (i == 86400) {
            fv7Var.setValue(19);
        } else if (i == 604800) {
            fv7Var.setValue(20);
        } else if (i == 0) {
            fv7Var.setValue(0);
        }
        fv7Var.setFormatter(new ig((byte) 8));
        alertDialog$Builder.n(fv7Var);
        alertDialog$Builder.g(pf6.M0(2131751311, null), new o(encryptedChat, fv7Var, (byte) 9));
        return alertDialog$Builder;
    }

    public static void T(e eVar, int i, wtb wtbVar, vtb vtbVar) {
        vtb vtbVar2;
        int i2;
        String str;
        if (eVar.getParentActivity() == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        ?? editTextBoldCursor = new EditTextBoldCursor(parentActivity);
        String str2 = null;
        editTextBoldCursor.setBackground(null);
        vub.F(editTextBoldCursor, xtb.u5, xtb.v5, xtb.q7, null);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
        alertDialog$Builder.a.S = pf6.M0(2131748001, null);
        alertDialog$Builder.g(pf6.M0(2131752562, null), null);
        alertDialog$Builder.j(pf6.M0(2131751710, null), new dx9((byte) 26));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(parentActivity);
        if (i != 0) {
            textView.setText(ol.T2(pf6.M0(2131751071, null)));
        } else {
            textView.setText(pf6.M0(2131751072, null));
        }
        textView.setTextSize(1, 16.0f);
        textView.setPadding(ol.M(23.0f), ol.M(12.0f), ol.M(23.0f), ol.M(6.0f));
        int i3 = xtb.j5;
        vub.X(textView, i3, null);
        linearLayout.addView(textView, tye.o(-1, -2));
        editTextBoldCursor.setTextSize(1, 16.0f);
        vub.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.B(xtb.G6, null);
        editTextBoldCursor.setCursorSize(ol.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, ol.M(4.0f), 0, 0);
        linearLayout.addView((View) editTextBoldCursor, tye.t(-1, 36, 51, 24, 6, 24, 0));
        editTextBoldCursor.setOnEditorActionListener(new th((byte) 0));
        List asList = Arrays.asList("Ancient", "Antique", "Autumn", "Baby", "Barely", "Baroque", "Blazing", "Blushing", "Bohemian", "Bubbly", "Burning", "Buttered", "Classic", "Clear", "Cool", "Cosmic", "Cotton", "Cozy", "Crystal", "Dark", "Daring", "Darling", "Dawn", "Dazzling", "Deep", "Deepest", "Delicate", "Delightful", "Divine", "Double", "Downtown", "Dreamy", "Dusky", "Dusty", "Electric", "Enchanted", "Endless", "Evening", "Fantastic", "Flirty", "Forever", "Frigid", "Frosty", "Frozen", "Gentle", "Heavenly", "Hyper", "Icy", "Infinite", "Innocent", "Instant", "Luscious", "Lunar", "Lustrous", "Magic", "Majestic", "Mambo", "Midnight", "Millenium", "Morning", "Mystic", "Natural", "Neon", "Night", "Opaque", "Paradise", "Perfect", "Perky", "Polished", "Powerful", "Rich", "Royal", "Sheer", "Simply", "Sizzling", "Solar", "Sparkling", "Splendid", "Spicy", "Spring", "Stellar", "Sugared", "Summer", "Sunny", "Super", "Sweet", "Tender", "Tenacious", "Tidal", "Toasted", "Totally", "Tranquil", "Tropical", "True", "Twilight", "Twinkling", "Ultimate", "Ultra", "Velvety", "Vibrant", "Vintage", "Virtual", "Warm", "Warmest", "Whipped", "Wild", "Winsome");
        List asList2 = Arrays.asList("Ambrosia", "Attack", "Avalanche", "Blast", "Bliss", "Blossom", "Blush", "Burst", "Butter", "Candy", "Carnival", "Charm", "Chiffon", "Cloud", "Comet", "Delight", "Dream", "Dust", "Fantasy", "Flame", "Flash", "Fire", "Freeze", "Frost", "Glade", "Glaze", "Gleam", "Glimmer", "Glitter", "Glow", "Grande", "Haze", "Highlight", "Ice", "Illusion", "Intrigue", "Jewel", "Jubilee", "Kiss", "Lights", "Lollypop", "Love", "Luster", "Madness", "Matte", "Mirage", "Mist", "Moon", "Muse", "Myth", "Nectar", "Nova", "Parfait", "Passion", "Pop", "Rain", "Reflection", "Rhapsody", "Romance", "Satin", "Sensation", "Silk", "Shine", "Shadow", "Shimmer", "Sky", "Spice", "Star", "Sugar", "Sunrise", "Sunset", "Sun", "Twist", "Unbound", "Velvet", "Vibrant", "Waters", "Wine", "Wink", "Wonder", "Zone");
        HashMap hashMap = new HashMap();
        z00.r(9306112, hashMap, "Berry", 14598550, "Brandy");
        z00.r(8391495, hashMap, "Cherry", 16744272, "Coral");
        z00.r(14372985, hashMap, "Cranberry", 14423100, "Crimson");
        z00.r(14725375, hashMap, "Mauve", 16761035, "Pink");
        z00.r(16711680, hashMap, "Red", 16711807, "Rose");
        z00.r(8406555, hashMap, "Russet", 16720896, "Scarlet");
        z00.r(15856113, hashMap, "Seashell", 16724889, "Strawberry");
        z00.r(16760576, hashMap, "Amber", 15438707, "Apricot");
        z00.r(16508850, hashMap, "Banana", 10601738, "Citrus");
        z00.r(11560192, hashMap, "Ginger", 16766720, "Gold");
        z00.r(16640272, hashMap, "Lemon", 16753920, "Orange");
        z00.r(16770484, hashMap, "Peach", 16739155, "Persimmon");
        z00.r(14996514, hashMap, "Sunflower", 15893760, "Tangerine");
        z00.r(16763004, hashMap, "Topaz", 16776960, "Yellow");
        z00.r(3688720, hashMap, "Clover", 8628829, "Cucumber");
        z00.r(5294200, hashMap, "Emerald", 11907932, "Olive");
        z00.r(65280, hashMap, "Green", 43115, "Jade");
        z00.r(2730887, hashMap, "Jungle", 12582656, "Lime");
        z00.r(776785, hashMap, "Malachite", 10026904, "Mint");
        z00.r(11394989, hashMap, "Moss", 3234721, "Azure");
        z00.r(255, hashMap, "Blue", 18347, "Cobalt");
        z00.r(5204422, hashMap, "Indigo", 96647, "Lagoon");
        z00.r(7461346, hashMap, "Aquamarine", 1182351, "Ultramarine");
        z00.r(128, hashMap, "Navy", 3101086, "Sapphire");
        z00.r(7788522, hashMap, "Sky", 32896, "Teal");
        z00.r(4251856, hashMap, "Turquoise", 10053324, "Amethyst");
        z00.r(5046581, hashMap, "Blackberry", 6373457, "Eggplant");
        z00.r(13148872, hashMap, "Lilac", 11894492, "Lavender");
        z00.r(13421823, hashMap, "Periwinkle", 8663417, "Plum");
        z00.r(6684825, hashMap, "Purple", 14204888, "Thistle");
        z00.r(14315734, hashMap, "Orchid", 2361920, "Violet");
        z00.r(4137225, hashMap, "Bronze", 3604994, "Chocolate");
        z00.r(8077056, hashMap, "Cinnamon", 3153694, "Cocoa");
        z00.r(7365973, hashMap, "Coffee", 7956873, "Rum");
        z00.r(5113350, hashMap, "Mahogany", 7875865, "Mocha");
        z00.r(12759680, hashMap, "Sand", 8924439, "Sienna");
        z00.r(7864585, hashMap, "Maple", 15787660, "Khaki");
        z00.r(12088115, hashMap, "Copper", 12144200, "Chestnut");
        z00.r(15653316, hashMap, "Almond", 16776656, "Cream");
        z00.r(12186367, hashMap, "Diamond", 11109127, "Honey");
        z00.r(16777200, hashMap, "Ivory", 15392968, "Pearl");
        z00.r(15725299, hashMap, "Porcelain", 13745832, "Vanilla");
        z00.r(16777215, hashMap, "White", 8421504, "Gray");
        z00.r(0, hashMap, "Black", 15266260, "Chrome");
        z00.r(3556687, hashMap, "Charcoal", 789277, "Ebony");
        z00.r(12632256, hashMap, "Silver", 16119285, "Smoke");
        z00.r(2499381, hashMap, "Steel", 5220413, "Apple");
        z00.r(8434628, hashMap, "Glacier", 16693933, "Melon");
        z00.r(12929932, hashMap, "Mulberry", 11126466, "Opal");
        hashMap.put(5547512, "Blue");
        if (vtbVar == null) {
            vtbVar2 = xtb.B0().i(false);
        } else {
            vtbVar2 = vtbVar;
        }
        if (vtbVar2 == null || (i2 = vtbVar2.c) == 0) {
            i2 = ol.q(xtb.r0())[0];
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
            str = ny6.o((String) asList.get(secureRandom.nextInt(asList.size())), " ", str2, new StringBuilder());
        } else {
            str = str2 + " " + ((String) asList2.get(secureRandom.nextInt(asList2.size())));
        }
        editTextBoldCursor.setText(str);
        editTextBoldCursor.setSelection(editTextBoldCursor.length());
        lf lfVar = new lf(editTextBoldCursor, (byte) 2);
        pd pdVar = alertDialog$Builder.a;
        pdVar.setOnShowListener(lfVar);
        eVar.showDialog(pdVar);
        editTextBoldCursor.requestFocus();
        pdVar.c(-1).setOnClickListener(new uh(eVar, editTextBoldCursor, vtbVar, wtbVar, pdVar, (byte) 0));
    }

    public static void U(Activity activity, String str, int i, int i2, int i3, qic qicVar) {
        if (activity == null) {
            return;
        }
        int w0 = xtb.w0(null, xtb.j5, false);
        int w02 = xtb.w0(null, xtb.h5, false);
        xtb.w0(null, xtb.Aj, false);
        xtb.w0(null, xtb.Ej, false);
        xtb.w0(null, xtb.E8, false);
        xtb.w0(null, xtb.G8, false);
        xtb.w0(null, xtb.i6, false);
        xtb.w0(null, xtb.Ji, false);
        xtb.w0(null, xtb.Fi, false);
        xtb.w0(null, xtb.Hi, false);
        ky0 i4 = op8.i(activity, false, 1, null);
        i4.u0 = false;
        ?? fv7Var = new fv7(activity, null);
        hi hiVar = new hi(activity, fv7Var);
        hiVar.setOrientation(0);
        hiVar.setWeightSum(1.0f);
        fv7Var.setAllItemsCount(24);
        fv7Var.setItemCount(5);
        fv7Var.setTextColor(w0);
        fv7Var.setGravity(5);
        fv7Var.setTextOffset(-ol.M(12.0f));
        ?? fv7Var2 = new fv7(activity, null);
        fv7Var2.setWrapSelectorWheel(true);
        fv7Var2.setAllItemsCount(60);
        fv7Var2.setItemCount(5);
        fv7Var2.setTextColor(w0);
        fv7Var2.setGravity(3);
        fv7Var2.setTextOffset(ol.M(12.0f));
        final qg qgVar = new qg(i2, i3, (gi) fv7Var, (ii) fv7Var2, i, hiVar);
        hiVar.addView((View) fv7Var, tye.l(0.5f, 0, 270));
        fv7Var.setFormatter(new ig((byte) 9));
        fv7Var.setOnValueChangedListener(new dv7() {
            @Override
            public final void e(fv7 fv7Var3, int i5) {
                byte b = r2;
                qg qgVar2 = qgVar;
                switch (b) {
                    case 0:
                        qgVar2.a(Boolean.TRUE);
                        return;
                    default:
                        qgVar2.a(Boolean.TRUE);
                        return;
                }
            }
        });
        hiVar.addView((View) fv7Var2, tye.l(0.5f, 0, 270));
        fv7Var2.setFormatter(new ig((byte) 10));
        fv7Var2.setOnValueChangedListener(new dv7() {
            @Override
            public final void e(fv7 fv7Var3, int i5) {
                byte b = r2;
                qg qgVar2 = qgVar;
                switch (b) {
                    case 0:
                        qgVar2.a(Boolean.TRUE);
                        return;
                    default:
                        qgVar2.a(Boolean.TRUE);
                        return;
                }
            }
        });
        qgVar.a(Boolean.FALSE);
        ji jiVar = new ji(activity, fv7Var, fv7Var2);
        jiVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextColor(w0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ol.o());
        frameLayout.addView(textView, tye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 8));
        jiVar.addView(frameLayout, tye.t(-1, -2, 51, 22, 0, 0, 4));
        jiVar.addView(hiVar, tye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        a61 a61Var = new a61(null, activity, true);
        a61Var.setRoundRadius(24);
        a61Var.i(pf6.M0(2131745387, null), false, true);
        a61Var.setOnClickListener(new g5(r1, (byte) 1));
        jiVar.addView(a61Var, tye.t(-1, 48, 0, 16, 12, 16, 12));
        i4.N = jiVar;
        i4.show();
        i4.setOnDismissListener(new kf(qicVar, fv7Var, fv7Var2, (byte) 1));
        i4.o0(w02);
        i4.H(w02);
        ky0[] ky0VarArr = {i4};
    }

    public static pd V(Activity activity, final long j, final long j2, String str, final Runnable runnable, stb stbVar) {
        String[] strArr;
        boolean z;
        final String str2 = str;
        SharedPreferences sharedPreferences = zg7.s1(ygc.t0).X3;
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
            strArr = new String[]{pf6.M0(2131743254, null), pf6.M0(2131745081, null), pf6.M0(2131748466, null), pf6.M0(2131743253, null)};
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
            strArr = new String[]{pf6.M0(2131743253, null), pf6.M0(2131743254, null), pf6.M0(2131745081, null), pf6.M0(2131748466, null), pf6.M0(2131747535, null)};
        }
        String[] strArr2 = strArr;
        LinearLayout m = wt2.m(activity, 1);
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, activity);
        int i3 = 0;
        while (i3 < strArr2.length) {
            t79 t79Var = new t79(activity, stbVar);
            t79Var.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
            t79Var.setTag(Integer.valueOf(i3));
            a(t79Var, xtb.g7, xtb.E5, stbVar);
            String str3 = strArr2[i3];
            if (iArr[0] == i3) {
                z = z2;
            } else {
                z = false;
            }
            t79Var.b(str3, z);
            m.addView(t79Var);
            t79Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = zg7.s1(ygc.t0).X3.edit();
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
                        fu7.n(ygc.t0).f(j3, j2);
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
                            fu7.n(ygc.t0).g(2);
                        } else if (str4.equals("vibrate_group")) {
                            fu7.n(ygc.t0).g(0);
                        } else {
                            boolean equals = str4.equals("vibrate_react");
                            int i7 = ygc.t0;
                            if (equals) {
                                fu7.n(i7).g(4);
                            } else {
                                fu7.n(i7).g(1);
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
        String M0 = pf6.M0(2131743255, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(pf6.M0(2131752562, null), null);
        return pdVar;
    }

    public static pd W(Context context, stb stbVar, String[] strArr, int i, String str, String str2, lv2 lv2Var) {
        stb stbVar2;
        boolean z;
        int i2;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            for (String str3 : strArr) {
                if (activity.checkSelfPermission(str3) != 0 && activity.shouldShowRequestPermissionRationale(str3)) {
                    stbVar2 = stbVar;
                    z = true;
                    break;
                }
            }
        }
        stbVar2 = stbVar;
        z = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar2, context);
        int i3 = xtb.L5;
        alertDialog$Builder.l(i, 72, xtb.w0(null, i3, false), null);
        alertDialog$Builder.m(i3, null);
        if (z) {
            str = str2;
        }
        SpannableStringBuilder T2 = ol.T2(str);
        pd pdVar = alertDialog$Builder.a;
        pdVar.U = T2;
        if (z) {
            i2 = 2131747014;
        } else {
            i2 = 2131752882;
        }
        alertDialog$Builder.j(pf6.M0(i2, null), new hg(z, context, atomicBoolean, lv2Var, (byte) 0));
        alertDialog$Builder.g(pf6.M0(2131752877, null), new o(atomicBoolean, lv2Var, (byte) 6));
        pdVar.setOnDismissListener(new of(atomicBoolean, lv2Var, (byte) 1));
        return pdVar;
    }

    public static void X(int i, long j, int i2, qic qicVar) {
        Y(i, j, i2, qicVar, 0L);
    }

    public static boolean Y(final int r24, final long r25, int r27, defpackage.qic r28, long r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qj.Y(int, long, int, qic, long):boolean");
    }

    public static boolean Z(int i, ArrayList arrayList, int i2, qic qicVar) {
        stb w73Var;
        stb stbVar;
        if (arrayList.isEmpty()) {
            qicVar.a(new HashMap());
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
            long M1 = zg7.s1(i).M1(longValue);
            if (M1 <= j && longValue > j) {
                M1 = uh3.j(zg7.s1(i).O2(longValue));
            }
            hashMap.put(l, Long.valueOf(M1));
            j2 += M1;
            long j3 = j;
            c3b.v(i, false).P.put(l, Integer.valueOf(i2));
            int i6 = (M1 > j3 ? 1 : (M1 == j3 ? 0 : -1));
            if (i6 > 0) {
                i5++;
            }
            if (i6 > 0 && z && zg7.s1(i).Y3.getLong(op8.n(longValue, "ask_paid_message_", "_price"), j3) < M1) {
                z = false;
            }
            i3 = i5;
            j = 0;
        }
        int i7 = i3;
        long max = j2 * Math.max(1, i2);
        if (!z && max > 0) {
            Activity v0 = ol.v0();
            e S = LaunchActivity.S();
            if (!PhotoViewer.r0().V0()) {
                if (S != null) {
                    if (!S.hasShownSheet()) {
                        w73Var = S.getResourceProvider();
                        stbVar = w73Var;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) ol.T2(pf6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
                        spannableStringBuilder.append((CharSequence) " ");
                        spannableStringBuilder.append((CharSequence) ol.T2(pf6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', pf6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
                        f0(v0, pf6.M0(2131748297, null), spannableStringBuilder, pf6.M0(2131748310, null), pf6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new se(i, max, stbVar, qicVar, v0, arrayList, hashMap), stbVar, true);
                        return true;
                    }
                } else {
                    stbVar = null;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    spannableStringBuilder2.append((CharSequence) ol.T2(pf6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
                    spannableStringBuilder2.append((CharSequence) " ");
                    spannableStringBuilder2.append((CharSequence) ol.T2(pf6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', pf6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
                    f0(v0, pf6.M0(2131748297, null), spannableStringBuilder2, pf6.M0(2131748310, null), pf6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new se(i, max, stbVar, qicVar, v0, arrayList, hashMap), stbVar, true);
                    return true;
                }
            }
            w73Var = new w73();
            stbVar = w73Var;
            SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
            spannableStringBuilder22.append((CharSequence) ol.T2(pf6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
            spannableStringBuilder22.append((CharSequence) " ");
            spannableStringBuilder22.append((CharSequence) ol.T2(pf6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', pf6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
            f0(v0, pf6.M0(2131748297, null), spannableStringBuilder22, pf6.M0(2131748310, null), pf6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new se(i, max, stbVar, qicVar, v0, arrayList, hashMap), stbVar, true);
            return true;
        }
        qicVar.a(hashMap);
        return false;
    }

    public static void a(t79 t79Var, int i, int i2, stb stbVar) {
        for (int i3 = 0; i3 < t79Var.getChildCount(); i3++) {
            View childAt = t79Var.getChildAt(i3);
            if (childAt instanceof RadioButton) {
                vub.O((RadioButton) childAt, i, i2, stbVar);
                return;
            }
        }
        t79Var.a(xtb.v0(i, stbVar), xtb.v0(i2, stbVar));
    }

    public static boolean a0(int i, long j) {
        long M1 = zg7.s1(i).M1(j);
        if (M1 <= 0 && j > 0) {
            M1 = uh3.j(zg7.s1(i).O2(j));
        }
        if (M1 > 0 && M1 > zg7.s1(i).Y3.getLong(op8.n(j, "ask_paid_message_", "_price"), 0L)) {
            return true;
        }
        return false;
    }

    public static void b(fv7 fv7Var, fv7 fv7Var2, fv7 fv7Var3) {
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
        fv7Var3.setMaxValue(i7);
        fv7Var3.setMinValue(i4);
        int value = fv7Var3.getValue();
        if (value == i7) {
            i = i8;
        } else {
            i = 11;
        }
        fv7Var2.setMaxValue(i);
        if (value == i4) {
            i2 = i5;
        } else {
            i2 = 0;
        }
        fv7Var2.setMinValue(i2);
        int value2 = fv7Var2.getValue();
        calendar.set(1, value);
        calendar.set(2, value2);
        int actualMaximum = calendar.getActualMaximum(5);
        if (value == i7 && value2 == i8) {
            actualMaximum = Math.min(i9, actualMaximum);
        }
        fv7Var.setMaxValue(actualMaximum);
        if (value == i4 && value2 == i5) {
            i3 = i6;
        }
        fv7Var.setMinValue(i3);
    }

    public static void b0(pj pjVar, pd pdVar, e eVar) {
        if (eVar.getParentActivity() != null) {
            ol.u1(pjVar);
            String obj = pjVar.getText().toString();
            int i = xtb.a;
            wtb wtbVar = new wtb();
            File h = a.h();
            wtbVar.b = new File(h, "theme" + Utilities.b.nextLong() + ".attheme").getAbsolutePath();
            wtbVar.a = obj;
            xtb.g0 = xtb.Z0(xtb.I.j0);
            wtbVar.F = ygc.t0;
            xtb.v1(wtbVar, true, true, false);
            es7.e().k(es7.r4, new Object[0]);
            new ThemeEditorView().d(eVar.getParentActivity(), wtbVar);
            pdVar.dismiss();
            SharedPreferences e1 = zg7.e1();
            if (e1.getBoolean("themehint", false)) {
                return;
            }
            e1.edit().putBoolean("themehint", true).commit();
            try {
                Toast.makeText(eVar.getParentActivity(), pf6.M0(2131751667, null), 1).show();
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    public static long c(a61 a61Var, fv7 fv7Var, fv7 fv7Var2, fv7 fv7Var3, fv7 fv7Var4) {
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i = 1;
        int i2 = calendar.get(1);
        int value = ((fv7Var2.getValue() - 120) / 12) + i2;
        calendar.clear();
        calendar.set(1, value);
        calendar.set(2, (fv7Var2.getValue() - 120) % 12);
        fv7Var.setMinValue(1);
        fv7Var.setMaxValue(calendar.getActualMaximum(5));
        int value2 = fv7Var.getValue();
        int value3 = fv7Var3.getValue();
        int value4 = fv7Var4.getValue();
        calendar.set(5, value2);
        calendar.set(11, value3);
        calendar.set(12, value4);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.setTimeInMillis(timeInMillis);
        if (a61Var != null) {
            if (value2 == 0) {
                i = 0;
            } else if (i2 != value) {
                i = 2;
            }
            a61Var.setText(pf6.D0().w0(i + 9).format(timeInMillis));
        }
        return timeInMillis;
    }

    public static defpackage.pd c0(final int r23, org.telegram.tgnet.TLRPC.TL_error r24, org.telegram.ui.ActionBar.e r25, org.telegram.tgnet.TLObject r26, java.lang.Object... r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qj.c0(int, org.telegram.tgnet.TLRPC$TL_error, org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLObject, java.lang.Object[]):pd");
    }

    public static void d(fv7 fv7Var, fv7 fv7Var2, fv7 fv7Var3) {
        int i;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i2 = 1;
        int i3 = calendar.get(1);
        int i4 = calendar.get(2);
        int i5 = calendar.get(5);
        fv7Var3.setMinValue(i3);
        int value = fv7Var3.getValue();
        if (value == i3) {
            i = i4;
        } else {
            i = 0;
        }
        fv7Var2.setMinValue(i);
        int value2 = fv7Var2.getValue();
        if (value == i3 && value2 == i4) {
            i2 = i5;
        }
        fv7Var.setMinValue(i2);
    }

    public static void d0(Context context, stb stbVar, String str, TLRPC.WebPage webPage, final qic qicVar, s72 s72Var) {
        final View view;
        Activity X = ol.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        final pd[] pdVarArr = new pd[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
        String M0 = pf6.M0(2131746867, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = pf6.M0(2131746868, null);
        final ?? editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = xtb.j5;
        vub.X(editTextBoldCursor, i, stbVar);
        vub.D(editTextBoldCursor, xtb.Oi, stbVar);
        editTextBoldCursor.setHint(pf6.M0(2131746866, null));
        editTextBoldCursor.setInputType(17);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setMaxLines(10);
        editTextBoldCursor.setSingleLine(false);
        editTextBoldCursor.setPadding(ol.M(16.0f), ol.M(13.0f), ol.M(16.0f), ol.M(13.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.B(xtb.q6, stbVar);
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
                ui uiVar = ui.this;
                String trim = uiVar.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    matches = false;
                } else {
                    matches = qj.a.matcher(trim.trim()).matches();
                }
                if (!matches) {
                    ol.A3(uiVar);
                    return true;
                }
                qicVar.a(trim);
                pd pdVar2 = pdVarArr[0];
                if (pdVar2 != null) {
                    pdVar2.dismiss();
                }
                View view2 = view;
                if (view2 != null) {
                    view2.requestFocus();
                }
                return true;
            }
        });
        ShapeDrawable b0 = xtb.b0(ol.M(22.0f), xtb.p1(0.06f, xtb.v0(i, stbVar)));
        rub K = vub.K(0.06f, i);
        editTextBoldCursor.setBackground(b0);
        vub.j(editTextBoldCursor, b0, K, null, stbVar);
        LinearLayout j = dn9.j(context, 1);
        j.addView((View) editTextBoldCursor, tye.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
        int i2 = q4d.f;
        if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
            q4d q4dVar = new q4d(context, stbVar);
            q4dVar.setWebPage(webPage);
            j.addView(q4dVar, tye.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
        }
        alertDialog$Builder.b();
        alertDialog$Builder.n(j);
        pdVar.a = Math.min(ol.M(320.0f), (ol.q.x * 85) / 100);
        alertDialog$Builder.j(pf6.M0(2131751311, null), new o(editTextBoldCursor, qicVar, (byte) 8));
        alertDialog$Builder.g(pf6.M0(2131752562, null), new ig((byte) 7));
        if (s72Var != null) {
            alertDialog$Builder.h(pf6.M0(2131751555, null), new m0(s72Var, (byte) 14));
        }
        pdVarArr[0] = pdVar;
        pdVar.k0 = false;
        pdVar.setOnDismissListener(new o1(editTextBoldCursor, (byte) 2));
        pdVarArr[0].setOnShowListener(new pg(editTextBoldCursor, (byte) 0));
        pdVarArr[0].show();
        TextView textView = (TextView) pdVarArr[0].c(-3);
        if (textView != null) {
            vub.X(textView, xtb.q7, null);
        }
    }

    public static void e(TextView textView, fv7 fv7Var, si siVar, ti tiVar) {
        String str;
        String str2;
        int value = fv7Var.getValue();
        int value2 = siVar.getValue();
        int value3 = tiVar.getValue();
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
            str = pf6.G(i, "Days", new Object[0]);
        }
        if (i2 <= 0) {
            str2 = "";
        } else {
            str2 = pf6.G(i2, "Hours", new Object[0]);
        }
        if (i3 > 0) {
            str3 = pf6.G(i3, "Minutes", new Object[0]);
        }
        textView.setText(pf6.a0(null, null, 2131746888, pf6.a0(null, null, 2131746887, str, str2, str3).trim()));
    }

    public static void e0(TLRPC.TL_error tL_error, e eVar, boolean z, boolean z2, TLObject tLObject) {
        if (tL_error != null && tL_error.code != 406 && tL_error.text != null && eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
            String M0 = pf6.M0(2131689472, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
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
                    pdVar.U = pf6.M0(2131748501, null);
                    break;
                case 1:
                    pdVar.U = pf6.M0(2131746306, null);
                    break;
                case 2:
                    pdVar.U = pf6.M0(2131751705, null);
                    break;
                case 3:
                case '\b':
                case '\r':
                    if (z) {
                        pdVar.U = pf6.M0(2131752228, null);
                        break;
                    } else {
                        pdVar.U = pf6.M0(2131749135, null);
                        break;
                    }
                case 4:
                    pdVar.U = pf6.M0(2131743369, null);
                    break;
                case 5:
                    pdVar.U = pf6.M0(2131747844, null);
                    alertDialog$Builder.g(pf6.M0(2131748074, null), new h6(eVar, (byte) 2));
                    break;
                case 6:
                    if (z) {
                        pdVar.U = pf6.M0(2131752226, null);
                        break;
                    } else {
                        pdVar.U = pf6.M0(2131749133, null);
                        break;
                    }
                case 7:
                case 11:
                    if (tLObject instanceof TLRPC.TL_channels_inviteToChannel) {
                        pdVar.U = pf6.M0(2131754357, null);
                        break;
                    } else {
                        pdVar.U = pf6.M0(2131754470, null);
                        break;
                    }
                case '\t':
                    pdVar.U = pf6.M0(2131742386, null);
                    break;
                case '\n':
                    pdVar.U = pf6.M0(2131754458, null);
                    break;
                case '\f':
                    if (z) {
                        pdVar.U = pf6.M0(2131752229, null);
                        break;
                    } else {
                        pdVar.U = pf6.M0(2131749136, null);
                        break;
                    }
                case 14:
                    if (z) {
                        pdVar.U = pf6.M0(2131752227, null);
                        break;
                    } else {
                        pdVar.U = pf6.M0(2131749134, null);
                        break;
                    }
                case 15:
                    pdVar.S = pf6.M0(2131752240, null);
                    if (tLObject instanceof TLRPC.TL_channels_createChannel) {
                        pdVar.U = pf6.M0(2131752242, null);
                        break;
                    } else {
                        pdVar.U = pf6.M0(2131752241, null);
                        break;
                    }
                case 16:
                    pdVar.S = pf6.M0(2131752240, null);
                    pdVar.U = pf6.M0(2131743398, null);
                    break;
                case 17:
                    if (z) {
                        pdVar.U = pf6.M0(2131752225, null);
                        break;
                    } else {
                        pdVar.U = pf6.M0(2131749132, null);
                        break;
                    }
                case 18:
                    pdVar.U = pf6.M0(2131754469, null);
                    break;
                case 19:
                    if (z2) {
                        pdVar.U = pf6.M0(2131748857, null);
                        break;
                    } else if (z) {
                        pdVar.U = pf6.M0(2131748858, null);
                        break;
                    } else {
                        pdVar.U = pf6.M0(2131748855, null);
                        break;
                    }
                case 20:
                    pdVar.S = pf6.M0(2131742944, null);
                    pdVar.U = pf6.M0(2131743014, null);
                    break;
                default:
                    pdVar.U = pf6.M0(2131751062, null) + "\n" + tL_error.text;
                    break;
            }
            z00.u(null, 2131747545, alertDialog$Builder, null);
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
                    user = zg7.s1(i).X1(Long.valueOf(tL_missingInvitee2.user_id));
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
                ol.e3(new ob7(i, chat, arrayList, arrayList2, arrayList3, (byte) 1), 200L);
            }
        }
    }

    public static pd f0(Activity activity, String str, CharSequence charSequence, CharSequence charSequence2, String str2, qic qicVar, stb stbVar, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int M;
        if (activity == null) {
            qicVar.a(Boolean.FALSE);
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, activity);
        ii2[] ii2VarArr = new ii2[1];
        boolean[] zArr = {false};
        xb xbVar = new xb(activity, (byte) 10);
        es7.i(xbVar);
        vub.X(xbVar, xtb.j5, stbVar);
        xbVar.setTextSize(1, 16.0f);
        if (pf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        xbVar.setGravity(i | 48);
        xbVar.setText(charSequence);
        zh zhVar = new zh(activity, ii2VarArr, (byte) 1);
        pd pdVar = alertDialog$Builder.a;
        pdVar.H = (byte) 6;
        alertDialog$Builder.n(zhVar);
        TextView textView = new TextView(activity);
        jg4.w(textView, xtb.E8, stbVar, 1, 20.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        if (pf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(str);
        if (pf6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        zhVar.addView(textView, tye.d(-1, -2.0f, i3 | 48, 24.0f, 8.0f, 24.0f, 0.0f));
        if (pf6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        zhVar.addView(xbVar, tye.d(-2, -2.0f, i4 | 48, 24.0f, 48.0f, 24.0f, 6.0f));
        if (!TextUtils.isEmpty(charSequence2)) {
            ii2 ii2Var = new ii2(1, stbVar, activity);
            ii2VarArr[0] = ii2Var;
            int i7 = xtb.i6;
            eg0 f0 = xtb.f0(xtb.v0(i7, stbVar), 7, ol.M(12.0f));
            rub M2 = vub.M(i7);
            ii2Var.setBackground(f0);
            vub.j(ii2Var, f0, null, M2, stbVar);
            ii2VarArr[0].setMultiline(true);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ii2VarArr[0].getCheckBoxView().getLayoutParams();
            layoutParams.topMargin = 0;
            if (pf6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            layoutParams.gravity = i5 | 16;
            ii2VarArr[0].getCheckBoxView().setLayoutParams(layoutParams);
            ii2VarArr[0].e(charSequence2, "", false, false, false);
            ii2 ii2Var2 = ii2VarArr[0];
            if (pf6.a0) {
                i6 = ol.M(4.0f);
            } else {
                i6 = 0;
            }
            int M3 = ol.M(12.0f);
            if (pf6.a0) {
                M = 0;
            } else {
                M = ol.M(4.0f);
            }
            ii2Var2.setPadding(i6, M3, M, ol.M(12.0f));
            zhVar.addView(ii2VarArr[0], tye.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 0.0f));
            ii2VarArr[0].setOnClickListener(new ke(zArr, (byte) 0));
        }
        alertDialog$Builder.j(str2, new le((byte) 0, qicVar, zArr));
        alertDialog$Builder.g(pf6.M0(2131752562, null), null);
        if (z) {
            pdVar.Y0 = true;
        }
        pdVar.show();
        return pdVar;
    }

    public static boolean g(TextView textView, TextView textView2, long j, long j2, int i, fv7 fv7Var, fv7 fv7Var2, fv7 fv7Var3) {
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
        int value = fv7Var.getValue();
        int value2 = fv7Var2.getValue();
        int value3 = fv7Var3.getValue();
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
        fv7Var.setMinValue(0);
        int i15 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
        if (i15 > 0) {
            fv7Var.setMaxValue(i3);
        }
        int value4 = fv7Var.getValue();
        if (value4 == 0) {
            i6 = i13;
        } else {
            i6 = 0;
        }
        fv7Var2.setMinValue(i6);
        if (i15 > 0) {
            if (value4 == i3) {
                i10 = i4;
            } else {
                i10 = 23;
            }
            fv7Var2.setMaxValue(i10);
        }
        int value5 = fv7Var2.getValue();
        if (value4 == 0 && value5 == i13) {
            i7 = i14;
        } else {
            i7 = 0;
        }
        fv7Var3.setMinValue(i7);
        if (i15 > 0) {
            if (value4 == i3 && value5 == i4) {
                i9 = i12;
            } else {
                i9 = 59;
            }
            fv7Var3.setMaxValue(i9);
        }
        int value6 = fv7Var3.getValue();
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
            textView.setText(pf6.D0().w0((i * 3) + i8).format(timeInMillis2));
        }
        if (textView2 != null) {
            int i17 = (int) ((timeInMillis2 - j3) / 1000);
            if (i17 > 86400) {
                z2 = false;
                G = pf6.G(Math.round(i17 / 86400.0f), "DaysSchedule", new Object[0]);
            } else {
                z2 = false;
                z2 = false;
                z2 = false;
                if (i17 >= 3600) {
                    G = pf6.G(Math.round(i17 / 3600.0f), "HoursSchedule", new Object[0]);
                } else if (i17 >= 60) {
                    G = pf6.G(Math.round(i17 / 60.0f), "MinutesSchedule", new Object[0]);
                } else {
                    G = pf6.G(i17, "SecondsSchedule", new Object[0]);
                }
            }
            if (textView2.getTag() != null) {
                z = true;
                Object[] objArr = new Object[1];
                objArr[z2 ? 1 : 0] = G;
                textView2.setText(pf6.a0("VoipChannelScheduleInfo", null, 2131743101, objArr));
            } else {
                z = true;
                Object[] objArr2 = new Object[1];
                objArr2[z2 ? 1 : 0] = G;
                textView2.setText(pf6.a0("VoipGroupScheduleInfo", null, 2131742980, objArr2));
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

    public static void g0(org.telegram.ui.ActionBar.e r29, long r30, final org.telegram.tgnet.TLRPC.User r32, final org.telegram.tgnet.TLRPC.Chat r33, final org.telegram.tgnet.TLRPC.EncryptedChat r34, final boolean r35, org.telegram.tgnet.TLRPC.ChatFull r36, final defpackage.ij7 r37, defpackage.stb r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qj.g0(org.telegram.ui.ActionBar.e, long, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$EncryptedChat, boolean, org.telegram.tgnet.TLRPC$ChatFull, ij7, stb):void");
    }

    public static boolean h(Context context, int i, long j, boolean z) {
        TLRPC.Chat M0;
        if (uh3.y(j) && (M0 = zg7.s1(i).M0(Long.valueOf(-j))) != null && M0.slowmode_enabled && !ne2.N(M0)) {
            if (!z) {
                TLRPC.ChatFull N0 = zg7.s1(i).N0(M0.id);
                if (N0 == null) {
                    N0 = pj7.a0(i).F0(M0.id, ne2.T(M0), new CountDownLatch(1), false, false, 0);
                }
                if (N0 != null && N0.slowmode_next_send_date >= ConnectionsManager.getInstance(i).getCurrentTime()) {
                    z = true;
                }
            }
            if (z) {
                K(context, M0.title, pf6.M0(2131745017, null)).o();
                return true;
            }
            return false;
        }
        return false;
    }

    public static void h0(bw1 bw1Var, t87 t87Var, long j, stb stbVar, in1 in1Var) {
        TLRPC.User user;
        TLRPC.Chat chat;
        int M;
        int M2;
        if (bw1Var.getParentActivity() != null && t87Var != null) {
            k5 accountInstance = bw1Var.getAccountInstance();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i > 0) {
                user = zg7.s1(accountInstance.a).X1(Long.valueOf(j));
            } else {
                user = null;
            }
            if (i < 0) {
                chat = zg7.s1(accountInstance.a).M0(Long.valueOf(-j));
            } else {
                chat = null;
            }
            if (user != null || chat != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, bw1Var.getParentActivity());
                pd pdVar = alertDialog$Builder.a;
                pdVar.Q0 = false;
                pdVar.O = new o1(in1Var, (byte) 3);
                pdVar.S = pf6.M0(2131753677, null);
                if (user != null) {
                    pdVar.U = ol.T2(pf6.a0("BlockUserReplyAlert", null, 2131753671, mhc.k(user, true)));
                } else {
                    pdVar.U = ol.T2(pf6.a0("BlockUserReplyAlert", null, 2131753671, chat.title));
                }
                LinearLayout linearLayout = new LinearLayout(bw1Var.getParentActivity());
                linearLayout.setOrientation(1);
                ii2[] ii2VarArr = {new ii2(1, stbVar, bw1Var.getParentActivity())};
                ii2VarArr[0].setBackgroundDrawable(xtb.L0(false));
                ii2VarArr[0].setTag(0);
                ii2VarArr[0].e(pf6.M0(2131751459, null), "", true, false, false);
                ii2 ii2Var = ii2VarArr[0];
                if (pf6.a0) {
                    M = ol.M(16.0f);
                } else {
                    M = ol.M(8.0f);
                }
                if (pf6.a0) {
                    M2 = ol.M(8.0f);
                } else {
                    M2 = ol.M(16.0f);
                }
                ii2Var.setPadding(M, 0, M2, 0);
                linearLayout.addView(ii2VarArr[0], tye.o(-1, -2));
                ii2VarArr[0].setOnClickListener(new qe(ii2VarArr, (byte) 1));
                alertDialog$Builder.n(linearLayout);
                alertDialog$Builder.j(pf6.M0(2131753680, null), new rh(user, accountInstance, bw1Var, chat, t87Var, ii2VarArr, stbVar));
                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                bw1Var.showDialog(pdVar);
                TextView textView = (TextView) pdVar.c(-1);
                if (textView != null) {
                    vub.X(textView, xtb.q7, null);
                }
            }
        }
    }

    public static pd i(Activity activity, mj mjVar) {
        if (ygc.c() < 2) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        pd pdVar = alertDialog$Builder.a;
        bd bdVar = pdVar.M0;
        pd[] pdVarArr = new pd[1];
        LinearLayout m = wt2.m(activity, 1);
        for (int i = 0; i < 4; i++) {
            if (ygc.h(i).f() != null) {
                l5 l5Var = new l5(activity, false);
                l5Var.f = i;
                TLRPC.User f = ygc.h(i).f();
                oc0 oc0Var = l5Var.e;
                oc0Var.q(f);
                l5Var.a.l(ix2.m(0, f.first_name, f.last_name), false);
                af0 af0Var = l5Var.c;
                af0Var.getImageReceiver().d = i;
                af0Var.g(f, oc0Var);
                l5Var.d.setVisibility(4);
                l5Var.setPadding(ol.M(14.0f), 0, ol.M(14.0f), 0);
                l5Var.setBackgroundDrawable(xtb.L0(false));
                m.addView(l5Var, tye.o(-1, 50));
                l5Var.setOnClickListener(new c0(pdVarArr, bdVar, mjVar, (byte) 4));
            }
        }
        pdVar.S = pf6.M0(2131745386, null);
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(pf6.M0(2131752562, null), null);
        pdVarArr[0] = pdVar;
        return pdVar;
    }

    public static void i0(Context context, int i, long j) {
        ky0 h = dn9.h(1, null, context, false);
        LinearLayout j2 = dn9.j(context, 1);
        j2.setPadding(ol.M(16.0f), 0, ol.M(16.0f), ol.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j2.addView(frameLayout, tye.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232793);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, tye.e(-1, -1, 17));
        int M = ol.M(80.0f);
        int i2 = xtb.Fi;
        ShapeDrawable K = xtb.K(M, xtb.w0(null, i2, false));
        rub M2 = vub.M(i2);
        frameLayout2.setBackground(K);
        vub.j(frameLayout2, K, M2, null, null);
        frameLayout.addView(frameLayout2, tye.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        int i3 = xtb.G6;
        jg4.w(textView, i3, null, 1, 20.0f);
        textView.setText(pf6.M0(2131752597, null));
        textView.setGravity(17);
        TextView m = op8.m(j2, textView, tye.k(32.0f, 16.0f, 32.0f, 8.0f, -1, -2), context);
        vub.X(m, i3, null);
        m.setTextSize(1, 14.0f);
        dn9.r(null, null, 2131752598, new Object[]{uh3.k(i, j)}, m);
        m.setGravity(17);
        j2.addView(m, tye.k(32.0f, 0.0f, 32.0f, 18.0f, -1, -2));
        a61 a61Var = new a61(null, context, true);
        a61Var.i(pf6.M0(2131752599, null), false, true);
        j2.addView(a61Var, tye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
        h.N = j2;
        a61Var.setOnClickListener(new qh(i, a61Var, h, j));
        h.F();
        h.show();
    }

    public static pd j(Context context, stb stbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
        String M0 = pf6.M0(2131754228, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.U = M0;
        int i = xtb.L5;
        alertDialog$Builder.l(2131624118, 72, xtb.w0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(pf6.M0(2131747014, null), new xg(context, (byte) 0));
        alertDialog$Builder.g(pf6.M0(2131751729, null), null);
        return pdVar;
    }

    public static void j0(String str, e eVar) {
        String G;
        if (str != null && str.startsWith("FLOOD_WAIT") && eVar != null && eVar.getParentActivity() != null) {
            int intValue = Utilities.z(str).intValue();
            if (intValue < 60) {
                G = pf6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = pf6.G(intValue / 60, "Minutes", new Object[0]);
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
            String M0 = pf6.M0(2131689472, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = pf6.a0("FloodWaitTime", null, 2131750638, G);
            alertDialog$Builder.j(pf6.M0(2131747545, null), null);
            eVar.showDialog(pdVar, true, null);
        }
    }

    public static void k(Context context, stb stbVar, oj ojVar) {
        int w0;
        int w02;
        int w03;
        int w04;
        int w05;
        if (context == null) {
            return;
        }
        int i = xtb.j5;
        if (stbVar != null) {
            w0 = stbVar.g(i);
            w02 = stbVar.g(xtb.h5);
            stbVar.g(xtb.Aj);
            stbVar.g(xtb.Ej);
            stbVar.g(xtb.E8);
            stbVar.g(xtb.G8);
            stbVar.g(xtb.i6);
            w03 = stbVar.g(xtb.Ji);
            w04 = stbVar.g(xtb.Fi);
            w05 = stbVar.g(xtb.Hi);
        } else {
            w0 = xtb.w0(null, i, false);
            w02 = xtb.w0(null, xtb.h5, false);
            xtb.w0(null, xtb.Aj, false);
            xtb.w0(null, xtb.Ej, false);
            xtb.w0(null, xtb.E8, false);
            xtb.w0(null, xtb.G8, false);
            xtb.w0(null, xtb.i6, false);
            w03 = xtb.w0(null, xtb.Ji, false);
            w04 = xtb.w0(null, xtb.Fi, false);
            w05 = xtb.w0(null, xtb.Hi, false);
        }
        int i2 = w04;
        int i3 = w05;
        int i4 = w02;
        int i5 = w03;
        sfd sfdVar = new sfd(context, stbVar);
        ((ky0) sfdVar.a).u0 = false;
        int[] iArr = {0, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        xi xiVar = new xi(context, stbVar, iArr);
        xiVar.setMinValue(0);
        xiVar.setMaxValue(16);
        xiVar.setTextColor(w0);
        xiVar.setValue(0);
        xiVar.setFormatter(new wg(iArr, (byte) 0));
        yi yiVar = new yi(context, xiVar, (byte) 0);
        yiVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        yiVar.addView(frameLayout, tye.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(pf6.M0(2131753862, null));
        textView.setTextColor(w0);
        wt2.t(textView, 1, 20.0f);
        frameLayout.addView(textView, tye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 9));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        yiVar.addView(linearLayout, tye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        zi ziVar = new zi(context, true, true, false, (byte) 0);
        linearLayout.addView(xiVar, tye.l(1.0f, 0, 270));
        ziVar.setPadding(0, 0, 0, 0);
        ziVar.setGravity(17);
        ziVar.setTextColor(i5);
        ziVar.setTextSize(ol.M(14.0f));
        ziVar.setTypeface(ol.o());
        int M = ol.M(8.0f);
        ziVar.setBackgroundDrawable(xtb.i0(M, M, M, M, i2, i3, i3));
        yiVar.addView(ziVar, tye.t(-1, 48, 83, 16, 15, 16, 16));
        ziVar.setText(pf6.M0(2131751391, null));
        xiVar.setOnValueChangedListener(new m0(ziVar, (byte) 15));
        ziVar.setOnClickListener(new jg(iArr, xiVar, ojVar, sfdVar, (byte) 1));
        ky0 ky0Var = (ky0) sfdVar.a;
        ky0Var.N = yiVar;
        ky0Var.show();
        ky0Var.o0(i4);
        ky0Var.H(i4);
    }

    public static void k0(Context context, stb stbVar, int i, TL_stars.StarGift starGift, long j, Runnable runnable) {
        TLObject b2 = zg7.s1(i).b2(j);
        LinearLayout j2 = dn9.j(context, 1);
        j2.addView(new qza(context, starGift, b2), tye.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(context);
        vub.X(textView, xtb.j5, stbVar);
        textView.setTextSize(1, 16.0f);
        dn9.r(null, null, 2131749357, new Object[]{uh3.G(null, null, b2)}, textView);
        j2.addView(textView, tye.t(-1, -2, 48, 24, 0, 24, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
        alertDialog$Builder.n(j2);
        alertDialog$Builder.j(pf6.M0(2131749358, null), new ae(runnable, (byte) 1));
        alertDialog$Builder.g(pf6.M0(2131752562, null), null);
        alertDialog$Builder.o();
    }

    public static sfd l(Context context, String str, String str2, TL_account.TL_birthday tL_birthday, qic qicVar, Runnable runnable, boolean z, boolean z2, stb stbVar) {
        int i;
        int i2;
        if (context == null) {
            return null;
        }
        sfd sfdVar = new sfd(context, stbVar);
        ((ky0) sfdVar.a).u0 = false;
        fv7 fv7Var = new fv7(context, stbVar);
        fv7Var.setTextOffset(ol.M(10.0f));
        fv7Var.setItemCount(5);
        fv7 fv7Var2 = new fv7(context, stbVar);
        fv7Var2.setItemCount(5);
        fv7Var2.setTextOffset(-ol.M(10.0f));
        fv7 fv7Var3 = new fv7(context, stbVar);
        fv7Var3.setItemCount(5);
        fv7Var3.setTextOffset(-ol.M(24.0f));
        pi piVar = new pi(context, fv7Var, fv7Var2, fv7Var3);
        piVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        piVar.addView(frameLayout, tye.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(str);
        jg4.w(textView, xtb.j5, stbVar, 1, 20.0f);
        frameLayout.addView(textView, tye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        piVar.addView(linearLayout, tye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar = Calendar.getInstance();
        int i3 = calendar.get(1) - 149;
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i4 = calendar.get(5);
        int i5 = calendar.get(2);
        int i6 = calendar.get(1);
        int i7 = i6 + 1;
        ee eeVar = new ee(fv7Var3, i7, fv7Var, fv7Var2, i6, i5, i4);
        System.currentTimeMillis();
        TextView textView2 = new TextView(context);
        linearLayout.addView(fv7Var, tye.l(0.25f, 0, 270));
        fv7Var.setMinValue(1);
        fv7Var.setMaxValue(31);
        fv7Var.setWrapSelectorWheel(false);
        fv7Var.setFormatter(new e((byte) 16));
        m0 m0Var = new m0(eeVar, (byte) 9);
        fv7Var.setOnScrollListener(m0Var);
        fv7Var2.setMinValue(0);
        fv7Var2.setMaxValue(11);
        fv7Var2.setWrapSelectorWheel(false);
        linearLayout.addView(fv7Var2, tye.l(0.5f, 0, 270));
        fv7Var2.setFormatter(new e((byte) 17));
        fv7Var2.setOnScrollListener(m0Var);
        fv7Var3.setMinValue(i3);
        fv7Var3.setMaxValue(i7);
        fv7Var3.setWrapSelectorWheel(false);
        fv7Var3.setFormatter(new fe(i7, (byte) 0));
        linearLayout.addView(fv7Var3, tye.l(0.25f, 0, 270));
        fv7Var3.setOnScrollListener(m0Var);
        if (tL_birthday != null) {
            fv7Var.setValue(tL_birthday.day);
            fv7Var2.setValue(tL_birthday.month - 1);
            if ((tL_birthday.flags & 1) != 0) {
                fv7Var3.setValue(tL_birthday.year);
            } else {
                fv7Var3.setValue(i7);
            }
        } else {
            fv7Var.setValue(calendar.get(5));
            fv7Var2.setValue(calendar.get(2));
            fv7Var3.setValue(i7);
        }
        eeVar.run();
        if (runnable != null) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            na6 na6Var = new na6(context, null);
            na6Var.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
            na6Var.setTextSize(1, 13.0f);
            vub.X(na6Var, xtb.q5, stbVar);
            vub.G(na6Var, xtb.Xc, stbVar);
            na6Var.setGravity(17);
            frameLayout2.addView(na6Var, tye.e(-2, -2, 17));
            piVar.addView(frameLayout2, tye.o(-1, -2));
            int i8 = ygc.t0;
            ge geVar = new ge(i8, na6Var, (byte) 0);
            geVar.run();
            es7.f(i8).h(frameLayout2, es7.k0, new jg2(geVar, (byte) 3));
            ix2.r(i8).D(false);
        }
        if (z) {
            a61 a61Var = new a61(stbVar, context, false);
            a61Var.i(pf6.M0(2131751627, null), false, true);
            a61Var.setOnClickListener(new he(fv7Var3, i7, eeVar, (byte) 0));
            piVar.addView(a61Var, tye.t(-1, 48, 83, 16, 15, 16, 4));
        }
        textView2.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
        textView2.setGravity(17);
        vub.X(textView2, xtb.Ji, stbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(ol.o());
        textView2.setText(str2);
        int M = ol.M(24.0f);
        int i9 = xtb.Fi;
        int v0 = xtb.v0(i9, stbVar);
        int i10 = xtb.Hi;
        int v02 = xtb.v0(i10, stbVar);
        eg0 i0 = xtb.i0(M, M, M, M, v0, v02, v02);
        rub M2 = vub.M(i9);
        rub M3 = vub.M(i10);
        textView2.setBackground(i0);
        vub.j(textView2, i0, M2, M3, stbVar);
        e5f.b(textView2, 0.02f, 1.2f);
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
        piVar.addView(textView2, tye.t(-1, 48, 83, 16, i, 16, i2));
        textView2.setOnClickListener(new ie(fv7Var, fv7Var2, fv7Var3, i7, sfdVar, qicVar));
        if (z2) {
            a61 a61Var2 = new a61(stbVar, context, false);
            a61Var2.i(pf6.M0(2131753700, null), false, true);
            a61Var2.f();
            a61Var2.setOnClickListener(new t(sfdVar, qicVar, (byte) 12));
            piVar.addView(a61Var2, tye.t(-1, 48, 83, 16, 4, 16, 16));
        }
        ((ky0) sfdVar.a).N = piVar;
        return sfdVar;
    }

    public static void l0(Context context, stb stbVar, String str, boolean z, final jic jicVar) {
        int i;
        if (!ol.D1(context)) {
            return;
        }
        final pd[] pdVarArr = new pd[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
        String M0 = pf6.M0(2131747493, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextSize(1, 14.0f);
        int i2 = xtb.j5;
        vub.X(textView, i2, stbVar);
        textView.setGravity(17);
        textView.setMaxLines(5);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(ol.M(14.0f), ol.M(12.0f), ol.M(14.0f), ol.M(12.0f));
        ShapeDrawable b0 = xtb.b0(ol.M(22.0f), xtb.p1(0.06f, xtb.v0(i2, stbVar)));
        rub K = vub.K(0.06f, i2);
        textView.setBackground(b0);
        vub.j(textView, b0, K, null, stbVar);
        final ii2 ii2Var = new ii2(1, stbVar, context);
        ii2Var.setMultiline(true);
        ii2Var.getTextView().getLayoutParams().width = -1;
        ii2Var.getTextView().setSingleLine(false);
        ii2Var.getTextView().setMaxLines(3);
        ii2Var.getTextView().setTextSize(1, 16.0f);
        if (z) {
            i = 2131752850;
        } else {
            i = 2131752849;
        }
        ii2Var.e(pf6.M0(i, null), "", false, false, false);
        ii2Var.setOnClickListener(new xd(ii2Var, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(textView, tye.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
        linearLayout.addView(ii2Var, tye.t(-1, -2, 3, 8, 6, 8, 4));
        alertDialog$Builder.n(linearLayout);
        pdVar.a = Math.min(ol.M(320.0f), (ol.q.x * 85) / 100);
        alertDialog$Builder.j(pf6.M0(2131747531, null), new md() {
            @Override
            public final void n(pd pdVar2, int i3) {
                byte b = r4;
                pd[] pdVarArr2 = pdVarArr;
                ii2 ii2Var2 = ii2Var;
                jic jicVar2 = jicVar;
                switch (b) {
                    case 0:
                        jicVar2.a(Boolean.TRUE, Boolean.valueOf(ii2Var2.b()));
                        pd pdVar3 = pdVarArr2[0];
                        if (pdVar3 != null) {
                            pdVar3.dismiss();
                            return;
                        }
                        return;
                    default:
                        jicVar2.a(Boolean.FALSE, Boolean.valueOf(ii2Var2.b()));
                        pd pdVar4 = pdVarArr2[0];
                        if (pdVar4 != null) {
                            pdVar4.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        alertDialog$Builder.g(pf6.M0(2131752562, null), new md() {
            @Override
            public final void n(pd pdVar2, int i3) {
                byte b = r4;
                pd[] pdVarArr2 = pdVarArr;
                ii2 ii2Var2 = ii2Var;
                jic jicVar2 = jicVar;
                switch (b) {
                    case 0:
                        jicVar2.a(Boolean.TRUE, Boolean.valueOf(ii2Var2.b()));
                        pd pdVar3 = pdVarArr2[0];
                        if (pdVar3 != null) {
                            pdVar3.dismiss();
                            return;
                        }
                        return;
                    default:
                        jicVar2.a(Boolean.FALSE, Boolean.valueOf(ii2Var2.b()));
                        pd pdVar4 = pdVarArr2[0];
                        if (pdVar4 != null) {
                            pdVar4.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        pdVarArr[0] = alertDialog$Builder.o();
    }

    public static void m(org.telegram.ui.ActionBar.e r30, java.util.concurrent.atomic.AtomicBoolean r31, org.telegram.tgnet.TLRPC.User r32, java.lang.Runnable r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qj.m(org.telegram.ui.ActionBar.e, java.util.concurrent.atomic.AtomicBoolean, org.telegram.tgnet.TLRPC$User, java.lang.Runnable):void");
    }

    public static void m0(Context context, String str, boolean z, boolean z2, boolean z3, boolean z4, long j, j11 j11Var, TLRPC.WebPage webPage, stb stbVar) {
        String scheme;
        boolean z5;
        boolean z6;
        if (!ol.D1(context)) {
            return;
        }
        if (str == null) {
            scheme = null;
        } else {
            scheme = Uri.parse(str).getScheme();
        }
        if (!k11.h(str) && z3 && !"mailto".equalsIgnoreCase(scheme)) {
            String d = k11.d(str, z);
            hg2 hg2Var = new hg2(context, str, j, z2, j11Var);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
            String M0 = pf6.M0(2131747493, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            TextView textView = new TextView(context);
            textView.setText(d);
            textView.setTextSize(1, 14.0f);
            int i = xtb.j5;
            vub.X(textView, i, stbVar);
            textView.setGravity(17);
            textView.setMaxLines(5);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(ol.M(14.0f), ol.M(12.0f), ol.M(14.0f), ol.M(12.0f));
            ShapeDrawable b0 = xtb.b0(ol.M(22.0f), xtb.p1(0.06f, xtb.v0(i, stbVar)));
            rub K = vub.K(0.06f, i);
            textView.setBackground(b0);
            vub.j(textView, b0, K, null, stbVar);
            LinearLayout j2 = dn9.j(context, 1);
            j2.addView(textView, tye.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
            int i2 = q4d.f;
            if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
                q4d q4dVar = new q4d(context, stbVar);
                q4dVar.setWebPage(webPage);
                j2.addView(q4dVar, tye.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
            }
            alertDialog$Builder.n(j2);
            pdVar.a = Math.min(ol.M(320.0f), (ol.q.x * 85) / 100);
            alertDialog$Builder.j(pf6.M0(2131747531, null), new m0(hg2Var, (byte) 16));
            alertDialog$Builder.g(pf6.M0(2131752562, null), null);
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
        k11.t(context, parse, z5, z2, z6, j11Var, null, false, true, false, false);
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
        na6 na6Var = new na6(context, null);
        es7.i(na6Var);
        vub.X(na6Var, xtb.j5, null);
        vub.G(na6Var, xtb.Xc, null);
        na6Var.setTextSize(1, 16.0f);
        if (pf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        na6Var.setGravity(i | 48);
        FrameLayout frameLayout = new FrameLayout(context);
        pd pdVar = alertDialog$Builder.a;
        pdVar.H = (byte) 6;
        alertDialog$Builder.n(frameLayout);
        oc0 oc0Var = new oc0((stb) null);
        oc0Var.s(ol.M(18.0f));
        af0 af0Var = new af0(context);
        af0Var.setRoundRadius(ol.M(20.0f));
        if (pf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(af0Var, tye.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        ura uraVar = new ura(context);
        vub.W(uraVar, xtb.E8, null);
        uraVar.setTextSize(20);
        uraVar.setTypeface(ol.o());
        if (pf6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        uraVar.setGravity(i3 | 16);
        uraVar.setEllipsizeByGradient(true);
        uraVar.l(user.first_name, false);
        if (user.scam) {
            uraVar.i(xtb.f1);
        } else if (user.fake) {
            uraVar.i(xtb.g1);
        } else if (user.verified) {
            Drawable e = z00.e(context, 2131232819);
            int i11 = xtb.z9;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            vub.x(uraVar, e, i11, null, mode);
            Drawable e2 = z00.e(context, 2131232820);
            vub.x(uraVar, e2, xtb.A9, null, mode);
            uraVar.i(new po2(e, e2));
        }
        TextView textView = new TextView(context);
        vub.X(textView, xtb.m5, null);
        op8.w(textView, 1, 14.0f, 1, 1);
        textView.setSingleLine(true);
        if (pf6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        textView.setGravity(i4 | 16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new zd(user, eVar, alertDialog$Builder, (byte) 0));
        SpannableString valueOf = SpannableString.valueOf(pf6.M0(2131748078, null).concat("  "));
        mo2 mo2Var = new mo2(2131230878, 0);
        mo2Var.n = 1;
        mo2Var.c(ol.M(10.0f));
        valueOf.setSpan(mo2Var, valueOf.length() - 1, valueOf.length(), 33);
        textView.setText(valueOf);
        boolean z = pf6.a0;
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
        frameLayout.addView(uraVar, tye.d(-1, -2.0f, i12, f, 0.0f, i7, 0.0f));
        boolean z2 = pf6.a0;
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
        frameLayout.addView(textView, tye.d(-1, -2.0f, i14, f2, 24.0f, i13, 0.0f));
        if (pf6.a0) {
            i10 = 5;
        } else {
            i10 = 3;
        }
        frameLayout.addView(na6Var, tye.d(-2, -2.0f, i10 | 48, 24.0f, 57.0f, 24.0f, 1.0f));
        if (mhc.B(user)) {
            oc0Var.p = 0.8f;
            oc0Var.f(12);
            r5 = 0;
            af0Var.n(null, null, oc0Var, user);
        } else {
            r5 = 0;
            oc0Var.p = 1.0f;
            eVar.getCurrentAccount();
            oc0Var.q(user);
            af0Var.g(user, oc0Var);
        }
        alertDialog$Builder.j(pf6.M0(2131744558, r5), new ae(runnable, (byte) 0));
        alertDialog$Builder.g(pf6.M0(2131752562, r5), r5);
        eVar.showDialog(pdVar, false, new be(runnable2, (byte) 0));
        na6Var.setText(ol.O2(pf6.M0(2131752869, r5), -1, 0, new ce(pdVar, context, (byte) 0), r5));
    }

    public static void n0(e eVar, String str, boolean z, boolean z2) {
        o0(eVar, str, z, true, z2, false, null, null, null);
    }

    public static sfd o(Activity activity, ij7 ij7Var, stb stbVar) {
        if (activity == null) {
            return null;
        }
        sfd sfdVar = new sfd(activity, stbVar);
        ((ky0) sfdVar.a).u0 = false;
        fv7 fv7Var = new fv7(activity, stbVar);
        fv7Var.setTextOffset(ol.M(10.0f));
        fv7Var.setItemCount(5);
        fv7 fv7Var2 = new fv7(activity, stbVar);
        fv7Var2.setItemCount(5);
        fv7Var2.setTextOffset(-ol.M(10.0f));
        fv7 fv7Var3 = new fv7(activity, stbVar);
        fv7Var3.setItemCount(5);
        fv7Var3.setTextOffset(-ol.M(24.0f));
        hi hiVar = new hi(activity, fv7Var, fv7Var2, fv7Var3, (byte) 6);
        hiVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        hiVar.addView(frameLayout, tye.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(activity);
        textView.setText(pf6.M0(2131752089, null));
        jg4.w(textView, xtb.j5, stbVar, 1, 20.0f);
        frameLayout.addView(textView, tye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 10));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        hiVar.addView(linearLayout, tye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        System.currentTimeMillis();
        xb xbVar = new xb(activity, (byte) 7);
        linearLayout.addView(fv7Var, tye.l(0.25f, 0, 270));
        fv7Var.setMinValue(1);
        fv7Var.setMaxValue(31);
        fv7Var.setWrapSelectorWheel(false);
        fv7Var.setFormatter(new ig((byte) 11));
        yf yfVar = new yf(fv7Var, fv7Var2, fv7Var3, (byte) 2);
        fv7Var.setOnValueChangedListener(yfVar);
        fv7Var2.setMinValue(0);
        fv7Var2.setMaxValue(11);
        fv7Var2.setWrapSelectorWheel(false);
        linearLayout.addView(fv7Var2, tye.l(0.5f, 0, 270));
        fv7Var2.setFormatter(new ig((byte) 12));
        fv7Var2.setOnValueChangedListener(yfVar);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(1375315200000L);
        int i = calendar.get(1);
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i2 = calendar.get(1);
        fv7Var3.setMinValue(i);
        fv7Var3.setMaxValue(i2);
        fv7Var3.setWrapSelectorWheel(false);
        fv7Var3.setFormatter(new ig((byte) 13));
        linearLayout.addView(fv7Var3, tye.l(0.25f, 0, 270));
        fv7Var3.setOnValueChangedListener(yfVar);
        fv7Var.setValue(31);
        fv7Var2.setValue(12);
        fv7Var3.setValue(i2);
        b(fv7Var, fv7Var2, fv7Var3);
        xbVar.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
        xbVar.setGravity(17);
        vub.X(xbVar, xtb.Ji, stbVar);
        xbVar.setTextSize(1, 14.0f);
        xbVar.setTypeface(ol.o());
        xbVar.setText(pf6.M0(2131748811, null));
        int M = ol.M(8.0f);
        int i3 = xtb.Fi;
        int v0 = xtb.v0(i3, stbVar);
        int i4 = xtb.Hi;
        int v02 = xtb.v0(i4, stbVar);
        eg0 i0 = xtb.i0(M, M, M, M, v0, v02, v02);
        rub M2 = vub.M(i3);
        rub M3 = vub.M(i4);
        xbVar.setBackground(i0);
        vub.j(xbVar, i0, M2, M3, stbVar);
        hiVar.addView(xbVar, tye.t(-1, 48, 83, 16, 15, 16, 16));
        xbVar.setOnClickListener(new eg(fv7Var, fv7Var2, fv7Var3, calendar, ij7Var, sfdVar, (byte) 2));
        ((ky0) sfdVar.a).N = hiVar;
        return sfdVar;
    }

    public static void o0(e eVar, String str, boolean z, boolean z2, boolean z3, boolean z4, j11 j11Var, TLRPC.WebPage webPage, stb stbVar) {
        long j;
        if (eVar != null && eVar.getParentActivity() != null) {
            if (eVar instanceof bw1) {
                j = ((bw1) eVar).y8;
            } else {
                j = 0;
            }
            m0(eVar.getParentActivity(), str, z, z2, z3, z4, j, j11Var, webPage, stbVar);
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
        if (eVar.getParentActivity() != null && user != null && !mhc.z(user) && ygc.h(eVar.getCurrentAccount()).e() != user.id) {
            eVar.getCurrentAccount();
            Activity parentActivity = eVar.getParentActivity();
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            if (z) {
                M0 = pf6.M0(2131743250, null);
                a0 = pf6.a0("VideoCallAlert", null, 2131743251, mhc.r(user));
            } else {
                M0 = pf6.M0(2131752604, null);
                a0 = pf6.a0("CallAlert", null, 2131752605, mhc.r(user));
            }
            TextView textView = new TextView(parentActivity);
            es7.i(textView);
            vub.X(textView, xtb.j5, null);
            textView.setTextSize(1, 16.0f);
            int i6 = 3;
            if (pf6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(ol.T2(a0));
            oc0 oc0Var = new oc0((stb) null);
            oc0Var.s(ol.M(12.0f));
            oc0Var.p = 1.0f;
            eVar.getCurrentAccount();
            oc0Var.q(user);
            af0 af0Var = new af0(parentActivity);
            af0Var.setRoundRadius(ol.M(20.0f));
            af0Var.g(user, oc0Var);
            if (pf6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            frameLayout.addView(af0Var, tye.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
            TextView textView2 = new TextView(parentActivity);
            jg4.w(textView2, xtb.E8, null, 1, 20.0f);
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            if (pf6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 16);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(M0);
            boolean z2 = pf6.a0;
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
            frameLayout.addView(textView2, tye.d(-1, -2.0f, i7, f, 11.0f, i8, 0.0f));
            if (pf6.a0) {
                i6 = 5;
            }
            frameLayout.addView(textView, tye.d(-2, -2.0f, i6 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
            alertDialog$Builder.n(frameLayout);
            alertDialog$Builder.j(pf6.M0(2131752607, null), new ih(eVar, user, z, (byte) 0));
            alertDialog$Builder.g(pf6.M0(2131752562, null), null);
            eVar.showDialog(alertDialog$Builder.a);
        }
    }

    public static void p0(Activity activity, int i, Runnable runnable, boolean z, stb stbVar) {
        boolean z2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i2 = zg7.s1(i).g3;
        if ((i2 & 1) != 0) {
            z00.s(null, 2131748429, arrayList, 0, arrayList2);
        }
        if ((i2 & 2) != 0) {
            z00.s(null, 2131748431, arrayList, 1, arrayList2);
        }
        if ((i2 & 4) != 0) {
            z00.s(null, 2131748427, arrayList, 3, arrayList2);
        }
        arrayList.add(pf6.M0(2131748430, null));
        arrayList2.add(2);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, activity);
        alertDialog$Builder.a.S = pf6.M0(2131748428, null);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            t79 t79Var = new t79(activity, stbVar);
            t79Var.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
            t79Var.setTag(Integer.valueOf(i3));
            a(t79Var, xtb.g7, xtb.E5, null);
            CharSequence charSequence = (CharSequence) arrayList.get(i3);
            if (mka.k0 == ((Integer) arrayList2.get(i3)).intValue()) {
                z2 = true;
            } else {
                z2 = false;
            }
            t79Var.b(charSequence, z2);
            int i4 = xtb.i6;
            eg0 f0 = xtb.f0(xtb.w0(null, i4, false), 2, -1);
            rub M = vub.M(i4);
            t79Var.setBackground(f0);
            vub.j(t79Var, f0, null, M, null);
            linearLayout.addView(t79Var);
            t79Var.setOnClickListener(new c0(arrayList2, runnable, alertDialog$Builder, (byte) 2));
        }
        if (!z) {
            alertDialog$Builder.g(pf6.M0(2131752562, null), null);
        }
        pd o = alertDialog$Builder.o();
        if (z) {
            o.setCanceledOnTouchOutside(false);
        }
    }

    public static void q(org.telegram.ui.ActionBar.e r32, int r33, org.telegram.tgnet.TLRPC.User r34, org.telegram.tgnet.TLRPC.Chat r35, boolean r36, defpackage.gj7 r37, defpackage.stb r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qj.q(org.telegram.ui.ActionBar.e, int, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, boolean, gj7, stb):void");
    }

    public static void q0(int i, stb stbVar, e eVar) {
        if (i != 0 && eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, eVar.getParentActivity());
            String M0 = pf6.M0(2131743557, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            if (i == 1) {
                pdVar.U = pf6.M0(2131751044, null);
            } else if (i == 2) {
                pdVar.U = pf6.M0(2131751056, null);
            } else if (i == 3) {
                pdVar.U = pf6.M0(2131751050, null);
            } else if (i == 4) {
                pdVar.U = pf6.M0(2131751043, null);
            } else if (i == 5) {
                pdVar.U = pf6.M0(2131751055, null);
            } else if (i == 6) {
                pdVar.U = pf6.M0(2131751049, null);
            } else if (i == 7) {
                pdVar.U = pf6.M0(2131751047, null);
            } else if (i == 8) {
                pdVar.U = pf6.M0(2131751048, null);
            } else if (i == 9) {
                pdVar.U = pf6.M0(2131751039, null);
            } else if (i == 10) {
                pdVar.U = pf6.M0(2131751051, null);
            } else if (i == 11) {
                pdVar.U = pf6.M0(2131751040, null);
            } else if (i == 12) {
                pdVar.U = pf6.M0(2131751052, null);
            } else if (i == 13) {
                pdVar.U = pf6.M0(2131751037, null);
            } else if (i == 14) {
                pdVar.U = pf6.M0(2131751038, null);
            } else if (i == 15) {
                pdVar.U = pf6.M0(2131751045, null);
            } else if (i == 16) {
                pdVar.U = pf6.M0(2131751046, null);
            } else if (i == 17) {
                pdVar.U = pf6.M0(2131751057, null);
            } else if (i == 18) {
                pdVar.U = pf6.M0(2131751058, null);
            } else if (i == 19) {
                pdVar.U = pf6.M0(2131751053, null);
            } else if (i == 20) {
                pdVar.U = pf6.M0(2131751054, null);
            } else if (i == 21) {
                pdVar.U = pf6.M0(2131751041, null);
            } else if (i == 22) {
                pdVar.U = pf6.M0(2131751042, null);
            }
            alertDialog$Builder.j(pf6.M0(2131747545, null), null);
            eVar.showDialog(pdVar, true, null);
        }
    }

    public static void r(e eVar, boolean z, TLRPC.Chat chat, TLRPC.User user, boolean z2, boolean z3, boolean z4, boolean z5, gj7 gj7Var) {
        stb stbVar;
        if (eVar != null) {
            stbVar = eVar.getResourceProvider();
        } else {
            stbVar = null;
        }
        s(eVar, z, false, chat, user, z2, z3, z4, z5, gj7Var, stbVar);
    }

    public static pd r0(e eVar, String str, String str2, stb stbVar) {
        if (eVar == null) {
            eVar = LaunchActivity.S();
        }
        if (str2 != null && eVar != null && eVar.getParentActivity() != null) {
            pd pdVar = L(eVar.getParentActivity(), str, str2, null, null, stbVar).a;
            eVar.showDialog(pdVar);
            return pdVar;
        }
        return null;
    }

    public static void s(final org.telegram.ui.ActionBar.e r44, final boolean r45, final boolean r46, final org.telegram.tgnet.TLRPC.Chat r47, final org.telegram.tgnet.TLRPC.User r48, final boolean r49, final boolean r50, boolean r51, final boolean r52, final defpackage.gj7 r53, final defpackage.stb r54) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qj.s(org.telegram.ui.ActionBar.e, boolean, boolean, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$User, boolean, boolean, boolean, boolean, gj7, stb):void");
    }

    public static pd s0(e eVar, String str, CharSequence charSequence, String str2, boolean z, Runnable runnable) {
        TextView textView;
        pd M = M(eVar.getContext(), eVar.getResourceProvider(), str, charSequence, str2, runnable);
        eVar.showDialog(M);
        if (z && (textView = (TextView) M.c(-1)) != null) {
            vub.X(textView, xtb.q7, null);
        }
        return M;
    }

    public static pd t(Activity activity, final long j, final long j2, final int i, final Runnable runnable, stb stbVar) {
        int i2;
        boolean z;
        SharedPreferences sharedPreferences = zg7.s1(ygc.t0).X3;
        final String p = fu7.p(j, j2, false);
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i3 != 0) {
            if (sharedPreferences.contains("color_" + p)) {
                i2 = ny6.g("color_", p, sharedPreferences, -16776961);
            } else if (uh3.y(j)) {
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
        LinearLayout m = wt2.m(activity, 1);
        String[] strArr = {pf6.M0(2131751969, null), pf6.M0(2131751974, null), pf6.M0(2131751963, null), pf6.M0(2131751975, null), pf6.M0(2131751976, null), pf6.M0(2131751977, null), pf6.M0(2131751965, null), pf6.M0(2131751970, null), pf6.M0(2131751964, null)};
        final int[] iArr = {i2};
        for (int i4 = 0; i4 < 9; i4++) {
            t79 t79Var = new t79(activity, stbVar);
            t79Var.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
            t79Var.setTag(Integer.valueOf(i4));
            int i5 = wqb.e[i4];
            t79Var.a(i5, i5);
            String str = strArr[i4];
            if (i2 == wqb.f[i4]) {
                z = true;
            } else {
                z = false;
            }
            t79Var.b(str, z);
            m.addView(t79Var);
            t79Var.setOnClickListener(new uf(m, iArr));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, activity);
        String M0 = pf6.M0(2131748732, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(pf6.M0(2131745265, null), new md() {
            @Override
            public final void n(pd pdVar2, int i6) {
                SharedPreferences.Editor edit = zg7.s1(ygc.t0).X3.edit();
                long j3 = j;
                int i7 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                int[] iArr2 = iArr;
                if (i7 != 0) {
                    edit.putInt(z00.i("color_", p), iArr2[0]);
                    fu7.n(ygc.t0).f(j3, j2);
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
                    fu7.n(ygc.t0).g(i8);
                }
                edit.commit();
                runnable.run();
            }
        });
        alertDialog$Builder.h(pf6.M0(2131748731, null), new sf(j, i, runnable, (byte) 1));
        if (i3 != 0) {
            alertDialog$Builder.g(pf6.M0(2131751557, null), new o(p, runnable, (byte) 5));
        }
        return pdVar;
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
        String M0 = pf6.M0(2131751745, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = pf6.a0("ContactNotRegistered", null, 2131751746, ix2.m(0, str, str2));
        alertDialog$Builder.g(pf6.M0(2131752562, null), null);
        alertDialog$Builder.j(pf6.M0(2131748920, null), new gf((byte) 0, str3, eVar));
        eVar.showDialog(pdVar);
    }

    public static pd u0(Context context, String str, boolean z) {
        if (context == null || str == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = pf6.M0(2131689472, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = str;
        alertDialog$Builder.j(pf6.M0(2131747545, null), null);
        if (z) {
            alertDialog$Builder.g(pf6.M0(2131743462, null), new xg(context, (byte) 1));
        }
        return alertDialog$Builder.o();
    }

    public static AlertDialog$Builder v(Activity activity, final ij7 ij7Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        int i = xtb.L5;
        alertDialog$Builder.l(2131624120, 72, xtb.w0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.a.U = ol.T2(pf6.M0(2131751731, null));
        alertDialog$Builder.j(pf6.M0(2131751730, null), new md() {
            @Override
            public final void n(pd pdVar, int i2) {
                byte b = r2;
                ij7 ij7Var2 = ij7Var;
                switch (b) {
                    case 0:
                        ij7Var2.a(1);
                        return;
                    default:
                        ij7Var2.a(0);
                        return;
                }
            }
        });
        alertDialog$Builder.g(pf6.M0(2131751729, null), new md() {
            @Override
            public final void n(pd pdVar, int i2) {
                byte b = r2;
                ij7 ij7Var2 = ij7Var;
                switch (b) {
                    case 0:
                        ij7Var2.a(1);
                        return;
                    default:
                        ij7Var2.a(0);
                        return;
                }
            }
        });
        return alertDialog$Builder;
    }

    public static void v0(fv7 fv7Var, fv7 fv7Var2, fv7 fv7Var3) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(2, fv7Var2.getValue());
        calendar.set(1, fv7Var3.getValue());
        fv7Var.setMinValue(1);
        fv7Var.setMaxValue(calendar.getActualMaximum(5));
    }

    public static AlertDialog$Builder w(Context context, int i, int i2, int i3, int i4, int i5, int i6, String str, final boolean z, jf jfVar) {
        if (context == null) {
            return null;
        }
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        final fv7 fv7Var = new fv7(context, null);
        final fv7 fv7Var2 = new fv7(context, null);
        final fv7 fv7Var3 = new fv7(context, null);
        linearLayout.addView(fv7Var2, tye.l(0.3f, 0, -2));
        fv7Var2.setOnScrollListener(new cv7() {
            @Override
            public final void b(int i7) {
                byte b = r5;
                fv7 fv7Var4 = fv7Var3;
                fv7 fv7Var5 = fv7Var;
                fv7 fv7Var6 = fv7Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i7 == 0) {
                            qj.d(fv7Var6, fv7Var5, fv7Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i7 == 0) {
                            qj.d(fv7Var6, fv7Var5, fv7Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i7 == 0) {
                            qj.d(fv7Var6, fv7Var5, fv7Var4);
                            return;
                        }
                        return;
                }
            }
        });
        fv7Var.setMinValue(0);
        fv7Var.setMaxValue(11);
        linearLayout.addView(fv7Var, tye.l(0.3f, 0, -2));
        fv7Var.setFormatter(new e((byte) 22));
        fv7Var.setOnValueChangedListener(new yf(fv7Var2, fv7Var, fv7Var3, (byte) 0));
        fv7Var.setOnScrollListener(new cv7() {
            @Override
            public final void b(int i7) {
                byte b = r5;
                fv7 fv7Var4 = fv7Var3;
                fv7 fv7Var5 = fv7Var;
                fv7 fv7Var6 = fv7Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i7 == 0) {
                            qj.d(fv7Var6, fv7Var5, fv7Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i7 == 0) {
                            qj.d(fv7Var6, fv7Var5, fv7Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i7 == 0) {
                            qj.d(fv7Var6, fv7Var5, fv7Var4);
                            return;
                        }
                        return;
                }
            }
        });
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i7 = calendar.get(1);
        fv7Var3.setMinValue(i + i7);
        fv7Var3.setMaxValue(i2 + i7);
        fv7Var3.setValue(i7 + i3);
        linearLayout.addView(fv7Var3, tye.l(0.4f, 0, -2));
        fv7Var3.setOnValueChangedListener(new yf(fv7Var2, fv7Var, fv7Var3, (byte) 1));
        fv7Var3.setOnScrollListener(new cv7() {
            @Override
            public final void b(int i72) {
                byte b = r5;
                fv7 fv7Var4 = fv7Var3;
                fv7 fv7Var5 = fv7Var;
                fv7 fv7Var6 = fv7Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i72 == 0) {
                            qj.d(fv7Var6, fv7Var5, fv7Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i72 == 0) {
                            qj.d(fv7Var6, fv7Var5, fv7Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i72 == 0) {
                            qj.d(fv7Var6, fv7Var5, fv7Var4);
                            return;
                        }
                        return;
                }
            }
        });
        v0(fv7Var2, fv7Var, fv7Var3);
        if (z) {
            d(fv7Var2, fv7Var, fv7Var3);
        }
        if (i4 != -1) {
            fv7Var2.setValue(i4);
            fv7Var.setValue(i5);
            fv7Var3.setValue(i6);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(linearLayout);
        alertDialog$Builder.j(pf6.M0(2131745265, null), new zf(z, fv7Var2, fv7Var, fv7Var3, jfVar));
        alertDialog$Builder.g(pf6.M0(2131752562, null), null);
        return alertDialog$Builder;
    }

    public static void x(Context context, String str, String str2, long j, oj ojVar) {
        if (context == null) {
            return;
        }
        int w0 = xtb.w0(null, xtb.j5, false);
        int w02 = xtb.w0(null, xtb.h5, false);
        xtb.w0(null, xtb.Aj, false);
        xtb.w0(null, xtb.Ej, false);
        xtb.w0(null, xtb.E8, false);
        xtb.w0(null, xtb.G8, false);
        xtb.w0(null, xtb.i6, false);
        int w03 = xtb.w0(null, xtb.Ji, false);
        int w04 = xtb.w0(null, xtb.Fi, false);
        int w05 = xtb.w0(null, xtb.Hi, false);
        sfd sfdVar = new sfd(context, null);
        ((ky0) sfdVar.a).u0 = false;
        fv7 fv7Var = new fv7(context, null);
        fv7Var.setTextColor(w0);
        fv7Var.setTextOffset(ol.M(10.0f));
        fv7Var.setItemCount(5);
        fv7 fv7Var2 = new fv7(context, null);
        fv7Var2.setItemCount(5);
        fv7Var2.setTextColor(w0);
        fv7Var2.setTextOffset(-ol.M(10.0f));
        fv7 fv7Var3 = new fv7(context, null);
        fv7Var3.setItemCount(5);
        fv7Var3.setTextColor(w0);
        fv7Var3.setTextOffset(-ol.M(34.0f));
        fv7 fv7Var4 = fv7Var;
        hi hiVar = new hi(context, fv7Var4, fv7Var2, fv7Var3, (byte) 2);
        hiVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        hiVar.addView(frameLayout, tye.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextColor(w0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ol.o());
        frameLayout.addView(textView, tye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 4));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        hiVar.addView(linearLayout, tye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar = Calendar.getInstance();
        xb xbVar = new xb(context, (byte) 2);
        linearLayout.addView(fv7Var4, tye.l(0.5f, 0, 270));
        fv7Var4.setMinValue(0);
        fv7Var4.setMaxValue(365);
        fv7Var4.setWrapSelectorWheel(false);
        fv7Var4.setFormatter(new e((byte) 25));
        pe peVar = new pe(fv7Var4, fv7Var2, fv7Var3, (byte) 1);
        fv7Var4.setOnValueChangedListener(peVar);
        fv7Var2.setMinValue(0);
        fv7Var2.setMaxValue(23);
        linearLayout.addView(fv7Var2, tye.l(0.2f, 0, 270));
        fv7Var2.setFormatter(new e((byte) 26));
        fv7Var2.setOnValueChangedListener(peVar);
        fv7Var3.setMinValue(0);
        fv7Var3.setMaxValue(59);
        fv7Var3.setValue(0);
        fv7Var3.setFormatter(new e((byte) 27));
        linearLayout.addView(fv7Var3, tye.l(0.3f, 0, 270));
        fv7Var3.setOnValueChangedListener(peVar);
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
                fv7Var3.setValue(calendar.get(12));
                fv7Var2.setValue(calendar.get(11));
                fv7Var4 = fv7Var4;
                fv7Var4.setValue(timeInMillis);
            } else {
                fv7Var4 = fv7Var4;
            }
        }
        g(null, null, 0L, 0L, 0, fv7Var4, fv7Var2, fv7Var3);
        xbVar.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
        xbVar.setGravity(17);
        xbVar.setTextColor(w03);
        xbVar.setTextSize(1, 14.0f);
        xbVar.setTypeface(ol.o());
        int M = ol.M(8.0f);
        xbVar.setBackgroundDrawable(xtb.i0(M, M, M, M, w04, w05, w05));
        xbVar.setText(str2);
        hiVar.addView(xbVar, tye.t(-1, 48, 83, 16, 15, 16, 16));
        xbVar.setOnClickListener(new eg(fv7Var4, fv7Var2, fv7Var3, calendar, ojVar, sfdVar, (byte) 0));
        ky0 ky0Var = (ky0) sfdVar.a;
        ky0Var.N = hiVar;
        ky0Var.show();
        ky0Var.o0(w02);
        ky0Var.H(w02);
    }

    public static void y(final org.telegram.ui.ActionBar.e r44, final org.telegram.tgnet.TLRPC.User r45, final org.telegram.tgnet.TLRPC.Chat r46, final org.telegram.tgnet.TLRPC.EncryptedChat r47, final org.telegram.tgnet.TLRPC.ChatFull r48, final long r49, final defpackage.t87 r51, final android.util.SparseArray[] r52, final defpackage.o87 r53, final int r54, final int r55, org.telegram.tgnet.TLRPC.ChannelParticipant[] r56, final java.lang.Runnable r57, final defpackage.in1 r58, final defpackage.stb r59) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qj.y(org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$EncryptedChat, org.telegram.tgnet.TLRPC$ChatFull, long, t87, android.util.SparseArray[], o87, int, int, org.telegram.tgnet.TLRPC$ChannelParticipant[], java.lang.Runnable, in1, stb):void");
    }

    public static pd z(LaunchActivity launchActivity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
        String M0 = pf6.M0(2131748460, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = pf6.M0(2131748461, null);
        alertDialog$Builder.g(pf6.M0(2131752562, null), null);
        alertDialog$Builder.j(pf6.M0(2131748463, null), new wd(launchActivity, (byte) 2));
        return pdVar;
    }
}
