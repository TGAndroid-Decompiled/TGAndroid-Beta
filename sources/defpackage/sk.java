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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public abstract class sk {
    public static final Pattern a = Pattern.compile("^([a-zA-Z][a-zA-Z0-9+\\-.]*://)?([a-zA-Z0-9\\-]+\\.)+[a-zA-Z]{2,}(:\\d+)?(/[^\\s]*)?$");

    public static bf A(Activity activity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        SpannableStringBuilder X2 = pm.X2(rf6.M0(2131746836, null));
        bf bfVar = alertDialog$Builder.a;
        bfVar.X = X2;
        int i = ave.F5;
        alertDialog$Builder.l(2131624140, 72, ave.v0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(rf6.M0(2131746832, null), new ig(activity, (byte) 0));
        alertDialog$Builder.g(rf6.M0(2131751695, null), null);
        return bfVar;
    }

    public static bf B(Activity activity, boolean z, s8d s8dVar, pi7 pi7Var, wue wueVar) {
        int i;
        int i2;
        int v0;
        boolean z2;
        int[] iArr = new int[1];
        String[] strArr = {rf6.M0(2131745140, null), rf6.M0(2131745139, null), rf6.M0(2131745138, null), rf6.M0(2131745137, null)};
        LinearLayout n = of4.n(activity, 1);
        n.setPadding(0, 0, 0, pm.M(4.0f));
        TextView textView = new TextView(activity);
        if (z) {
            textView.setText(rf6.M0(2131748480, null));
        } else if (s8dVar != null) {
            textView.setText(rf6.a0(null, null, 2131748477, iif.k(s8dVar, true)));
        } else {
            textView.setText(rf6.M0(2131748478, null));
        }
        bwe.X(textView, ave.d5, wueVar);
        textView.setTextSize(1, 16.0f);
        int i3 = 3;
        if (rf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        if (rf6.a0) {
            i3 = 5;
        }
        int i4 = i3 | 48;
        if (z) {
            i2 = 4;
        } else {
            i2 = 0;
        }
        n.addView(textView, g2i.t(-2, -2, i4, 24, i2, 24, 8));
        for (int i5 = 0; i5 < 4; i5++) {
            i79 i79Var = new i79(activity, wueVar);
            i79Var.d = (byte) 42;
            i79Var.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
            i79Var.setTag(Integer.valueOf(i5));
            a(i79Var, ave.a7, ave.y5, wueVar);
            String str = strArr[i5];
            if (iArr[0] == i5) {
                z2 = true;
            } else {
                z2 = false;
            }
            i79Var.b(str, z2);
            n.addView(i79Var);
            i79Var.setOnClickListener(new gh(iArr, n));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, activity);
        bf bfVar = alertDialog$Builder.a;
        if (z) {
            bfVar.V = rf6.M0(2131748479, null);
        } else {
            int i6 = ave.F5;
            if (wueVar != null) {
                v0 = wueVar.f(i6);
            } else {
                v0 = ave.v0(null, i6, false);
            }
            bfVar.f0 = new fia(activity, 0);
            bfVar.g0 = v0;
            bfVar.h0 = -1;
            if (wueVar == null) {
                alertDialog$Builder.m(i6, null);
            }
        }
        alertDialog$Builder.n(n);
        alertDialog$Builder.j(rf6.M0(2131744982, null), new n(iArr, pi7Var, (byte) 4));
        alertDialog$Builder.h(rf6.M0(2131752532, null), null);
        return bfVar;
    }

    public static sy0 C(final long j, final long j2, final wue wueVar, final e eVar) {
        if (eVar.getParentActivity() == null) {
            return null;
        }
        sy0 j3 = qp8.j(eVar.getParentActivity(), false, 1, wueVar);
        j3.R = rf6.M0(2131747456, null);
        j3.S = true;
        CharSequence[] charSequenceArr = {rf6.a0("MuteFor", null, 2131747913, rf6.G(1, "Hours", new Object[0])), rf6.a0("MuteFor", null, 2131747913, rf6.G(8, "Hours", new Object[0])), rf6.a0("MuteFor", null, 2131747913, rf6.G(2, "Days", new Object[0])), rf6.M0(2131747914, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
            @Override
            public final void onClick(DialogInterface dialogInterface, int i) {
                int i2;
                if (i == 0) {
                    i2 = 0;
                } else {
                    int i3 = 1;
                    if (i != 1) {
                        i3 = 2;
                        if (i != 2) {
                            i3 = 3;
                        }
                    }
                    i2 = i3;
                }
                vu7.o(zhf.w0).W(j, i2, j2);
                e eVar2 = eVar;
                if (j41.a(eVar2)) {
                    j41.z(eVar2, i2, 0, wueVar).j();
                }
            }
        };
        j3.O = charSequenceArr;
        j3.N = onClickListener;
        return j3;
    }

    public static void D(Context context, wue wueVar, qk qkVar) {
        int v0;
        int v02;
        int v03;
        int v04;
        int v05;
        if (context == null) {
            return;
        }
        int i = ave.d5;
        if (wueVar != null) {
            v0 = wueVar.f(i);
            v02 = wueVar.f(ave.b5);
            wueVar.f(ave.sj);
            wueVar.f(ave.wj);
            wueVar.f(ave.y8);
            wueVar.f(ave.A8);
            wueVar.f(ave.c6);
            v03 = wueVar.f(ave.Bi);
            v04 = wueVar.f(ave.xi);
            v05 = wueVar.f(ave.zi);
        } else {
            v0 = ave.v0(null, i, false);
            v02 = ave.v0(null, ave.b5, false);
            ave.v0(null, ave.sj, false);
            ave.v0(null, ave.wj, false);
            ave.v0(null, ave.y8, false);
            ave.v0(null, ave.A8, false);
            ave.v0(null, ave.c6, false);
            v03 = ave.v0(null, ave.Bi, false);
            v04 = ave.v0(null, ave.xi, false);
            v05 = ave.v0(null, ave.zi, false);
        }
        int i2 = v04;
        int i3 = v05;
        jt2 jt2Var = new jt2(context, wueVar);
        Object obj = jt2Var.b;
        ((sy0) obj).x0 = false;
        int[] iArr = {30, 60, 120, 180, 480, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        hk hkVar = new hk(context, wueVar, iArr);
        hkVar.setMinValue(0);
        hkVar.setMaxValue(20);
        hkVar.setTextColor(v0);
        hkVar.setValue(0);
        hkVar.setFormatter(new ki(iArr, (byte) 1));
        dk dkVar = new dk(context, hkVar, (byte) 1);
        dkVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        dkVar.addView(frameLayout, g2i.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(rf6.M0(2131747911, null));
        textView.setTextColor(v0);
        os2.t(textView, 1, 20.0f);
        frameLayout.addView(textView, g2i.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 12));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        dkVar.addView(linearLayout, g2i.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        ac acVar = new ac(context, (byte) 10);
        linearLayout.addView(hkVar, g2i.l(1.0f, 0, 270));
        hkVar.setOnValueChangedListener(new uh((byte) 19));
        acVar.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
        acVar.setGravity(17);
        acVar.setTextColor(v03);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(pm.o());
        int M = pm.M(8.0f);
        acVar.setBackgroundDrawable(ave.h0(M, M, M, M, i2, i3, i3));
        acVar.setText(rf6.M0(2131753820, null));
        dkVar.addView(acVar, g2i.t(-1, 48, 83, 16, 15, 16, 16));
        acVar.setOnClickListener(new vh(iArr, hkVar, qkVar, jt2Var, (byte) 2));
        sy0 sy0Var = (sy0) obj;
        sy0Var.Q = dkVar;
        sy0Var.show();
        sy0Var.o0(v02);
        sy0Var.E(v02);
    }

    public static AlertDialog$Builder E(Context context, String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = str;
        HashMap hashMap = new HashMap();
        int i = ave.F5;
        hashMap.put("info1", Integer.valueOf(ave.v0(null, i, false)));
        hashMap.put("info2", Integer.valueOf(ave.v0(null, i, false)));
        alertDialog$Builder.l(2131624128, 52, ave.v0(null, i, false), hashMap);
        alertDialog$Builder.m(i, null);
        bfVar.a0 = true;
        alertDialog$Builder.j(rf6.M0(2131751964, null), null);
        bfVar.X = str2;
        return alertDialog$Builder;
    }

    public static bf F(Activity activity, long j, final long j2, int i, final Runnable runnable, wue wueVar) {
        int i2;
        int i3;
        char c;
        CharSequence[] charSequenceArr;
        boolean z;
        final long j3 = j;
        final int i4 = i;
        final SharedPreferences sharedPreferences = gg7.w1(zhf.w0).c4;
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
            charSequenceArr = new String[]{rf6.M0(2131747412, null), rf6.M0(2131747414, null), rf6.M0(2131747413, null), rf6.M0(2131747415, null), rf6.M0(2131747411, null)};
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
                charSequenceArr2[0] = rf6.M0(2131747414, null);
                charSequenceArr2[1] = rf6.M0(2131747413, null);
                charSequenceArr2[c] = rf6.M0(2131747415, null);
                charSequenceArr2[3] = rf6.M0(2131747411, null);
                charSequenceArr = charSequenceArr2;
            }
            c = 2;
            CharSequence[] charSequenceArr22 = new String[4];
            charSequenceArr22[0] = rf6.M0(2131747414, null);
            charSequenceArr22[1] = rf6.M0(2131747413, null);
            charSequenceArr22[c] = rf6.M0(2131747415, null);
            charSequenceArr22[3] = rf6.M0(2131747411, null);
            charSequenceArr = charSequenceArr22;
        }
        LinearLayout n = of4.n(activity, i2);
        int i7 = i3;
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, wueVar, activity);
        int i8 = i7;
        while (i8 < charSequenceArr.length) {
            i79 i79Var = new i79(activity, wueVar);
            i79Var.setPadding(pm.M(4.0f), i7, pm.M(4.0f), i7);
            i79Var.setTag(Integer.valueOf(i8));
            a(i79Var, ave.a7, ave.y5, wueVar);
            CharSequence charSequence = charSequenceArr[i8];
            if (iArr[i7] == i8) {
                z = 1;
            } else {
                z = i7;
            }
            i79Var.b(charSequence, z);
            n.addView(i79Var);
            i79Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    int i9;
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    int i10 = 0;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = gg7.w1(zhf.w0).c4.edit();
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
                        vu7.o(zhf.w0).f(j4, j2);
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
                        vu7.o(zhf.w0).g(i13);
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
        String M0 = rf6.M0(2131747438, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        alertDialog$Builder.n(n);
        alertDialog$Builder.j(rf6.M0(2131752532, null), null);
        return bfVar;
    }

    public static void G(int i, long j, j63 j63Var, Context context, TLRPC.Photo photo) {
        if (context != null) {
            ii iiVar = new ii(i, j, j63Var, context, photo);
            sy0 sy0Var = new sy0(1, (wue) j63Var, context, true);
            sy0Var.D();
            sy0Var.R = rf6.M0(2131745741, null);
            sy0Var.S = true;
            ji jiVar = new ji(new int[]{0, 6, 1, 2, 3, 4, 5, 100}, context, j63Var, iiVar, (byte) 0);
            sy0Var.O = new CharSequence[]{rf6.M0(2131745750, null), rf6.M0(2131745756, null), rf6.M0(2131745749, null), rf6.M0(2131745758, null), rf6.M0(2131745755, null), rf6.M0(2131745753, null), rf6.M0(2131745752, null), rf6.M0(2131745754, null)};
            sy0Var.P = new int[]{2131232110, 2131232350, 2131232353, 2131232083, 2131232349, 2131232352, 2131232354, 2131232351};
            sy0Var.N = jiVar;
            sy0Var.show();
        }
    }

    public static jt2 H(final Context context, final long j, long j2, int i, boolean z, final qk qkVar, Runnable runnable, pk pkVar, wue wueVar) {
        ?? r22;
        Context context2;
        ViewGroup viewGroup;
        Object obj;
        long j3;
        FrameLayout frameLayout;
        char c;
        nj njVar;
        ViewGroup viewGroup2;
        boolean[] zArr;
        t7 t7Var;
        Calendar calendar;
        int[] iArr;
        String[] strArr;
        ic7 ic7Var;
        int[] iArr2;
        a79 a79Var;
        final qj qjVar;
        t7 t7Var2;
        int i2;
        View view;
        int i3;
        String[] strArr2;
        ic7 ic7Var2;
        ?? r4;
        int i4;
        final sy0 sy0Var;
        s8d b2;
        t9d t9dVar;
        boolean z2;
        if (context == null) {
            return null;
        }
        final int[] iArr3 = {i};
        long e = zhf.h(zhf.w0).e();
        final jt2 jt2Var = new jt2(context, wueVar);
        Object obj2 = jt2Var.b;
        ((sy0) obj2).x0 = false;
        final vv7 vv7Var = new vv7(context, wueVar);
        int i5 = pkVar.a;
        int i6 = pkVar.c;
        int i7 = pkVar.b;
        vv7Var.setTextColor(i5);
        vv7Var.setTextOffset(pm.M(10.0f));
        vv7Var.setItemCount(5);
        final ?? vv7Var2 = new vv7(context, wueVar);
        vv7Var2.setWrapSelectorWheel(true);
        vv7Var2.setAllItemsCount(24);
        vv7Var2.setItemCount(5);
        vv7Var2.setTextColor(i5);
        vv7Var2.setTextOffset(-pm.M(10.0f));
        final ?? vv7Var3 = new vv7(context, wueVar);
        vv7Var3.setWrapSelectorWheel(true);
        vv7Var3.setAllItemsCount(60);
        vv7Var3.setItemCount(5);
        vv7Var3.setTextColor(i5);
        vv7Var3.setTextOffset(-pm.M(34.0f));
        ViewGroup frameLayout2 = new FrameLayout(context);
        nj njVar2 = new nj(context, vv7Var, vv7Var2, vv7Var3, (byte) 1);
        njVar2.setClipToPadding(false);
        njVar2.setClipChildren(false);
        njVar2.setOrientation(1);
        frameLayout2.addView(njVar2, g2i.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout2.addView(frameLayout3, g2i.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
        ViewGroup frameLayout4 = new FrameLayout(context);
        njVar2.addView(frameLayout4, g2i.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        if (j == e) {
            r22 = 0;
            textView.setText(rf6.M0(2131745037, null));
        } else {
            r22 = 0;
            textView.setText(rf6.M0(2131745388, null));
        }
        textView.setTextColor(i5);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        frameLayout4.addView(textView, g2i.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 13));
        boolean[] zArr2 = new boolean[1];
        zArr2[r22] = true;
        if (!nth.D(j) || j == e || (b2 = gg7.w1(zhf.w0).b2(Long.valueOf(j))) == null || b2.bot || (t9dVar = b2.status) == null || t9dVar.expires <= 0) {
            context2 = context;
            viewGroup = frameLayout2;
            obj = obj2;
            j3 = e;
            frameLayout = frameLayout3;
            c = 2;
            njVar = njVar2;
            viewGroup2 = frameLayout4;
            zArr = zArr2;
            t7Var = null;
        } else {
            String k = iif.k(b2, true);
            if (k.length() > 10) {
                z2 = r22;
                k = k.substring(z2 ? 1 : 0, 10).concat("…");
            } else {
                z2 = r22;
            }
            String str = k;
            viewGroup = frameLayout2;
            obj = obj2;
            frameLayout = frameLayout3;
            njVar = njVar2;
            c = 2;
            zArr = zArr2;
            j3 = e;
            ViewGroup viewGroup3 = frameLayout4;
            t7Var = new t7(context, null, 0, pkVar.a, false, wueVar);
            context2 = context;
            t7Var.setLongClickEnabled(z2);
            t7Var.setSubMenuOpenSide(2);
            t7Var.setIcon(2131231253);
            t7Var.setBackground(ave.d0(i6, 1, -1));
            viewGroup3.addView(t7Var, g2i.d(40, 40.0f, 53, 0.0f, 8.0f, 5.0f, 0.0f));
            t7Var.g(1, rf6.a0(null, null, 2131745379, str));
            t7Var.setContentDescription(rf6.M0(2131754834, null));
            viewGroup2 = viewGroup3;
        }
        if (t7Var != null) {
            t7Var.setOnClickListener(new s(t7Var, pkVar, (byte) 12));
            t7Var.setDelegate(new cg(qkVar, zArr, jt2Var, (byte) 0));
        }
        ?? imageView = new ImageView(context2);
        a79 a79Var2 = new a79(2131624129, pm.M(24.0f), pm.M(24.0f), true, null);
        a79Var2.F(true);
        a79Var2.h = true;
        a79Var2.start();
        a79Var2.I(40);
        a79Var2.L(40);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAnimation(a79Var2);
        imageView.setColorFilter(new PorterDuffColorFilter(i5, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(ave.d0(i6, 1, -1));
        viewGroup2.addView(imageView, g2i.d(40, 40.0f, 53, 0.0f, 8.0f, (t7Var != null ? 42 : 0) + 8, 0.0f));
        ?? linearLayout = new LinearLayout(context2);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        njVar.addView(linearLayout, g2i.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar2 = Calendar.getInstance();
        char c2 = c;
        final ac acVar = new ac(context2, (byte) 4);
        linearLayout.addView(vv7Var, g2i.l(0.5f, 0, 270));
        vv7Var.setMinValue(0);
        vv7Var.setMaxValue(365);
        vv7Var.setWrapSelectorWheel(false);
        vv7Var.setFormatter(new aa3((byte) 19));
        Object obj3 = obj;
        final boolean[] zArr3 = zArr;
        final long j4 = j3;
        tv7 tv7Var = new tv7() {
            @Override
            public final void f(vv7 vv7Var4, int i8) {
                int i9;
                if (j4 == j) {
                    i9 = 1;
                } else {
                    i9 = 0;
                }
                sk.g(ac.this, null, 0L, 0L, i9, vv7Var, vv7Var2, vv7Var3);
            }
        };
        vv7Var.setOnValueChangedListener(tv7Var);
        vv7Var2.setMinValue(0);
        vv7Var2.setMaxValue(23);
        t7 t7Var3 = t7Var;
        linearLayout.addView(vv7Var2, g2i.l(0.2f, 0, 270));
        vv7Var2.setFormatter(new aa3((byte) 21));
        vv7Var2.setOnValueChangedListener(tv7Var);
        vv7Var3.setMinValue(0);
        vv7Var3.setMaxValue(59);
        vv7Var3.setValue(0);
        vv7Var3.setFormatter(new aa3((byte) 22));
        linearLayout.addView(vv7Var3, g2i.l(0.3f, 0, 270));
        vv7Var3.setOnValueChangedListener(tv7Var);
        if (j2 <= 0 || j2 == 2147483646) {
            calendar = calendar2;
        } else {
            long j5 = 1000 * j2;
            calendar = calendar2;
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(11, 0);
            int timeInMillis = (int) ((j5 - calendar.getTimeInMillis()) / 86400000);
            calendar.setTimeInMillis(j5);
            if (timeInMillis >= 0) {
                vv7Var3.setValue(calendar.get(12));
                vv7Var2.setValue(calendar.get(11));
                vv7Var.setValue(timeInMillis);
            }
        }
        final boolean[] zArr4 = {true};
        g(acVar, null, 0L, 0L, j4 == j ? 1 : 0, vv7Var, vv7Var2, vv7Var3);
        if (ConnectionsManager.getInstance(zhf.w0).isTestBackend()) {
            iArr = new int[10];
            iArr[0] = 0;
            iArr[1] = 60;
            iArr[c2] = 300;
            iArr[3] = 86400;
            iArr[4] = 604800;
            iArr[5] = 1209600;
            iArr[6] = 2592000;
            iArr[7] = 7862400;
            iArr[8] = 15724800;
            iArr[9] = 31536000;
            strArr = new String[10];
            strArr[0] = rf6.M0(2131748106, null);
            strArr[1] = "Every minute";
            strArr[c2] = "Every 5 minutes";
            strArr[3] = rf6.M0(2131748108, null);
            strArr[4] = rf6.M0(2131748105, null);
            strArr[5] = rf6.M0(2131748109, null);
            strArr[6] = rf6.M0(2131748107, null);
            strArr[7] = rf6.M0(2131748111, null);
            strArr[8] = rf6.M0(2131748110, null);
            strArr[9] = rf6.M0(2131748104, null);
            ic7Var = null;
        } else {
            iArr = new int[8];
            iArr[0] = 0;
            iArr[1] = 86400;
            iArr[c2] = 604800;
            iArr[3] = 1209600;
            iArr[4] = 2592000;
            iArr[5] = 7862400;
            iArr[6] = 15724800;
            iArr[7] = 31536000;
            strArr = new String[8];
            ic7Var = null;
            strArr[0] = rf6.M0(2131748106, null);
            strArr[1] = rf6.M0(2131748108, null);
            strArr[c2] = rf6.M0(2131748105, null);
            strArr[3] = rf6.M0(2131748109, null);
            strArr[4] = rf6.M0(2131748107, null);
            strArr[5] = rf6.M0(2131748111, null);
            strArr[6] = rf6.M0(2131748110, null);
            strArr[7] = rf6.M0(2131748104, null);
        }
        String[] strArr3 = strArr;
        if (z) {
            iArr2 = iArr;
            a79Var = a79Var2;
            qjVar = vv7Var2;
            t7Var2 = t7Var3;
            i2 = i7;
            view = imageView;
            i3 = 0;
            strArr2 = strArr3;
            ic7Var2 = ic7Var;
            r4 = ic7Var2;
        } else {
            ?? frameLayout5 = new FrameLayout(context2);
            i2 = i7;
            int s = ave.s(i2, ave.q1(0.075f, i5));
            int[] iArr4 = iArr;
            int q1 = ave.q1(0.1f, i5);
            a79Var = a79Var2;
            ?? textView2 = new TextView(context2);
            strArr2 = strArr3;
            textView2.setTextSize(1, 13.0f);
            textView2.setTextColor(i5);
            textView2.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
            int M = pm.M(14.0f);
            int s2 = ave.s(s, q1);
            textView2.setBackground(ave.h0(M, M, M, M, s, s2, s2));
            textView2.setGravity(17);
            qjVar = vv7Var2;
            i3 = 0;
            t7Var2 = t7Var3;
            view = imageView;
            ic7Var2 = new ic7(iArr4, iArr3, strArr2, textView2, (byte) 6);
            iArr2 = iArr4;
            ic7Var2.run();
            frameLayout5.addView(textView2, g2i.d(-2, 28.0f, 1, 32.0f, 4.0f, 32.0f, 5.0f));
            njVar.addView(frameLayout5, g2i.o(-1, -2));
            ic7Var = textView2;
            r4 = frameLayout5;
        }
        acVar.setPadding(pm.M(34.0f), i3, pm.M(34.0f), i3);
        acVar.setGravity(17);
        acVar.setTextColor(pkVar.g);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(pm.o());
        int i8 = pkVar.h;
        float[] fArr = new float[1];
        fArr[i3] = 24.0f;
        acVar.setBackground(sue.e(i8, fArr));
        njVar.addView(acVar, g2i.t(-1, 48, 83, 16, 15, 16, 16));
        final Calendar calendar3 = calendar;
        int i9 = i2;
        acVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                int i10;
                zArr4[0] = false;
                if (j4 == j) {
                    i10 = 1;
                } else {
                    i10 = 0;
                }
                vv7 vv7Var4 = vv7Var;
                qj qjVar2 = qjVar;
                rj rjVar = vv7Var3;
                boolean g = sk.g(null, null, 0L, 0L, i10, vv7Var4, qjVar2, rjVar);
                long currentTimeMillis = System.currentTimeMillis();
                Calendar calendar4 = calendar3;
                calendar4.setTimeInMillis(currentTimeMillis);
                calendar4.add(6, vv7Var4.getValue());
                calendar4.set(11, qjVar2.getValue());
                calendar4.set(12, rjVar.getValue());
                if (g) {
                    calendar4.set(13, 0);
                    calendar4.set(14, 0);
                }
                boolean z3 = zArr3[0];
                qkVar.B((int) (calendar4.getTimeInMillis() / 1000), iArr3[0], z3);
                ((sy0) jt2Var.b).z0.run();
            }
        });
        sy0 sy0Var2 = (sy0) obj3;
        sy0Var2.Q = viewGroup;
        sy0Var2.show();
        sy0Var2.setOnDismissListener(new ph(runnable, zArr4));
        sy0Var2.o0(i9);
        sy0Var2.E(i9);
        if (ic7Var != null) {
            i4 = 1;
            sy0Var = sy0Var2;
            ic7Var.setOnClickListener(new ti(frameLayout, wueVar, sy0Var2, (FrameLayout) r4, iArr2, strArr2, iArr3, ic7Var2));
        } else {
            i4 = 1;
            sy0Var = sy0Var2;
        }
        final wj5[] wj5VarArr = new wj5[i4];
        final t7 t7Var4 = t7Var2;
        final a79 a79Var3 = a79Var;
        view.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                int i10;
                String M0;
                int i11;
                int i12;
                int i13;
                int i14;
                boolean[] zArr5 = zArr3;
                boolean z3 = zArr5[0];
                zArr5[0] = !z3;
                a79 a79Var4 = a79Var3;
                int i15 = a79Var4.e0;
                if (!z3) {
                    if (i15 >= 40) {
                        a79Var4.I(0);
                    }
                    a79Var4.L(40);
                    a79Var4.start();
                } else {
                    if (i15 < 40) {
                        a79Var4.I(40);
                    }
                    a79Var4.L(80);
                    a79Var4.start();
                }
                wj5[] wj5VarArr2 = wj5VarArr;
                wj5 wj5Var = wj5VarArr2[0];
                if (wj5Var != null) {
                    wj5Var.f(true);
                    wj5VarArr2[0] = null;
                }
                gg7 w1 = gg7.w1(zhf.w0);
                long j6 = j;
                s8d b22 = w1.b2(Long.valueOf(j6));
                iqb O0 = gg7.w1(zhf.w0).O0(Long.valueOf(-j6));
                wj5 wj5Var2 = new wj5(context, 3);
                wj5VarArr2[0] = wj5Var2;
                wj5Var2.t();
                wj5Var2.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
                wj5Var2.s(20.0f);
                wj5Var2.u(pm.M(12.0f), pm.M(4.0f), ave.q1(0.25f, -16777216));
                if (gd2.V(O0)) {
                    if (zArr5[0]) {
                        i14 = 2131745383;
                    } else {
                        i14 = 2131745387;
                    }
                    M0 = rf6.M0(i14, null);
                } else if (O0 == null && b22 != null) {
                    if (j6 == j4) {
                        if (zArr5[0]) {
                            i12 = 2131745380;
                        } else {
                            i12 = 2131745384;
                        }
                        M0 = rf6.M0(i12, null);
                    } else {
                        if (zArr5[0]) {
                            i11 = 2131745382;
                        } else {
                            i11 = 2131745386;
                        }
                        M0 = rf6.a0(null, null, i11, iif.l(b22));
                    }
                } else {
                    if (zArr5[0]) {
                        i10 = 2131745381;
                    } else {
                        i10 = 2131745385;
                    }
                    M0 = rf6.M0(i10, null);
                }
                wj5Var2.v(M0);
                wj5Var2.d = 5000L;
                if (t7Var4 != null) {
                    i13 = 42;
                } else {
                    i13 = -8;
                }
                wj5Var2.p(1.0f, -(i13 + 20));
                wj5Var2.u0 = new pi(wj5Var2, (byte) 0);
                sy0 sy0Var3 = sy0Var;
                sy0Var3.b.setClipToPadding(false);
                sy0Var3.b.setClipChildren(false);
                sy0Var3.b.addView(wj5Var2, g2i.d(-1, 200.0f, 48, 0.0f, -194.0f, 0.0f, 0.0f));
                wj5Var2.y();
            }
        });
        return jt2Var;
    }

    public static jt2 I(Context context, long j, qk qkVar, wue wueVar) {
        return H(context, j, -1L, 0, false, qkVar, null, new pk(wueVar), wueVar);
    }

    public static void J(Context context, long j, qk qkVar) {
        H(context, j, -1L, 0, false, qkVar, null, new pk(null), null);
    }

    public static AlertDialog$Builder K(Context context, String str, String str2) {
        return L(context, str, str2, null, null, null);
    }

    public static AlertDialog$Builder L(Context context, String str, String str2, String str3, Runnable runnable, wue wueVar) {
        if (context == null || str2 == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
        if (str == null) {
            str = rf6.M0(2131689472, null);
        }
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = str;
        bfVar.X = str2;
        if (str3 == null) {
            alertDialog$Builder.j(rf6.M0(2131747363, null), null);
            return alertDialog$Builder;
        }
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        alertDialog$Builder.j(str3, new eg(runnable, (byte) 3));
        return alertDialog$Builder;
    }

    public static bf M(Context context, wue wueVar, String str, CharSequence charSequence, String str2, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = str;
        bfVar.X = charSequence;
        alertDialog$Builder.j(str2, new eg(runnable, (byte) 4));
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        return bfVar;
    }

    public static o8 N(e eVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, View view, float f, float f2) {
        if (view != null) {
            o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
            o8Var.e = true;
            o8Var.c = (short) 220;
            o8Var.setOutsideTouchable(true);
            o8Var.setClippingEnabled(true);
            o8Var.setAnimationStyle(2131755192);
            o8Var.setFocusable(true);
            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), Integer.MIN_VALUE));
            o8Var.setInputMethodMode(2);
            o8Var.getContentView().setFocusableInTouchMode(true);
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
            o8Var.showAtLocation(view.getRootView(), 0, (int) ((f3 + f) - (actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth() / 2.0f)), (int) ((f4 + f2) - (actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight() / 2.0f)));
            o8Var.b();
            return o8Var;
        }
        return null;
    }

    public static void O(Context context, e eVar, String str, String str2, String str3, String str4, int i, String str5, wue wueVar, ui7 ui7Var) {
        View view;
        Activity X = pm.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        bf[] bfVarArr = new bf[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = str;
        bfVar.X = str2;
        ?? editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i2 = ave.d5;
        bwe.X(editTextBoldCursor, i2, wueVar);
        bwe.D(editTextBoldCursor, ave.Gi, wueVar);
        editTextBoldCursor.setHint(str3);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setInputType(147457);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setMaxLines(10);
        editTextBoldCursor.setPadding(pm.M(16.0f), pm.M(11.0f), pm.M(16.0f), pm.M(11.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.B(ave.k6, wueVar);
        if (str4 != null) {
            editTextBoldCursor.setText(str4);
        }
        editTextBoldCursor.setOnEditorActionListener(new tg(editTextBoldCursor, i, ui7Var, bfVarArr, view, (byte) 0));
        editTextBoldCursor.addTextChangedListener(new tj(i, (rk) editTextBoldCursor));
        ShapeDrawable Z = ave.Z(pm.M(22.0f), ave.q1(0.06f, ave.u0(i2, wueVar)));
        xve K = bwe.K(0.06f, i2);
        editTextBoldCursor.setBackground(Z);
        bwe.j(editTextBoldCursor, Z, K, null, wueVar);
        LinearLayout j = dd8.j(context, 1);
        j.addView((View) editTextBoldCursor, g2i.k(20.0f, 9.0f, 20.0f, 9.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(j);
        bfVar.a = Math.min(pm.M(320.0f), (pm.q.x * 85) / 100);
        alertDialog$Builder.j(str5, new ug((Object) editTextBoldCursor, i, ui7Var, (byte) 0));
        alertDialog$Builder.g(rf6.M0(2131752532, null), new aa3((byte) 20));
        bfVarArr[0] = bfVar;
        if (eVar != null) {
            pm.Z2(X, eVar.getClassGuid());
        }
        bf bfVar2 = bfVarArr[0];
        bfVar2.n0 = false;
        bfVar2.setOnDismissListener(new vg(editTextBoldCursor, eVar, X, (byte) 0));
        bfVarArr[0].setOnShowListener(new wg(editTextBoldCursor, (byte) 0));
        bfVarArr[0].show();
        editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
    }

    public static void P(Context context, e eVar, wue wueVar, ui7 ui7Var) {
        O(context, eVar, rf6.M0(2131744217, null), rf6.M0(2131744224, null), rf6.M0(2131744198, null), null, 12, rf6.M0(2131751676, null), wueVar, ui7Var);
    }

    public static jt2 Q(Context context, long j, final qk qkVar, wue wueVar, int i) {
        int i2;
        final int i3;
        mk mkVar;
        int i4;
        int v0 = ave.v0(null, ave.d5, false);
        int v02 = ave.v0(null, ave.b5, false);
        ave.v0(null, ave.sj, false);
        ave.v0(null, ave.wj, false);
        ave.v0(null, ave.y8, false);
        ave.v0(null, ave.A8, false);
        int i5 = ave.c6;
        ave.v0(null, i5, false);
        int v03 = ave.v0(null, ave.Bi, false);
        int v04 = ave.v0(null, ave.xi, false);
        ave.v0(null, ave.zi, false);
        if (context == null) {
            return null;
        }
        final jt2 jt2Var = new jt2(context, wueVar);
        Object obj = jt2Var.b;
        ((sy0) obj).x0 = false;
        final vv7 vv7Var = new vv7(context, wueVar);
        vv7Var.setTextColor(v0);
        vv7Var.setTextOffset(pm.M(10.0f));
        vv7Var.setItemCount(5);
        final ?? vv7Var2 = new vv7(context, wueVar);
        vv7Var2.setWrapSelectorWheel(true);
        vv7Var2.setAllItemsCount(24);
        vv7Var2.setItemCount(5);
        vv7Var2.setTextColor(v0);
        vv7Var2.setTextOffset(-pm.M(10.0f));
        final ?? vv7Var3 = new vv7(context, wueVar);
        vv7Var3.setWrapSelectorWheel(true);
        vv7Var3.setAllItemsCount(60);
        vv7Var3.setItemCount(5);
        vv7Var3.setTextColor(v0);
        vv7Var3.setTextOffset(-pm.M(34.0f));
        nj njVar = new nj(context, vv7Var, vv7Var2, vv7Var3, (byte) 6);
        njVar.setOrientation(1);
        LinearLayout j2 = dd8.j(context, 1);
        njVar.addView(j2, g2i.t(-1, -2, 51, 22, 0, 22, 4));
        TextView textView = new TextView(context);
        if (i == 1) {
            i2 = 2131743787;
        } else {
            i2 = 2131746626;
        }
        textView.setText(rf6.M0(i2, null));
        textView.setTextColor(v0);
        os2.t(textView, 1, 20.0f);
        j2.addView(textView, g2i.t(-2, -2, 51, 0, 12, 0, 0));
        textView.setOnTouchListener(new s8((byte) 2));
        TextView textView2 = new TextView(context);
        bwe.X(textView2, ave.t6, wueVar);
        os2.q(14.0f, 1, 2131746625, textView2, null);
        j2.addView(textView2, g2i.t(-2, -2, 51, 0, 2, 0, 0));
        textView2.setOnTouchListener(new s8((byte) 3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        njVar.addView(linearLayout, g2i.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        long currentTimeMillis = System.currentTimeMillis();
        final Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i6 = calendar.get(1);
        ys2 ys2Var = gg7.w1(zhf.w0).r4.i;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        final long g = ys2Var.g(timeUnit) << 1;
        final long g2 = gg7.w1(zhf.w0).r4.j.g(timeUnit) - 86400;
        final ac acVar = new ac(context, (byte) 12);
        linearLayout.addView(vv7Var, g2i.l(0.5f, 0, 270));
        vv7Var.setMinValue(0);
        vv7Var.setMaxValue(365);
        vv7Var.setWrapSelectorWheel(false);
        vv7Var.setFormatter(new zf(i6, (byte) 1));
        if (i == 1) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        tv7 tv7Var = new tv7() {
            @Override
            public final void f(vv7 vv7Var4, int i7) {
                sk.g(ac.this, null, g, g2, i3, vv7Var, vv7Var2, vv7Var3);
            }
        };
        vv7Var.setOnValueChangedListener(tv7Var);
        vv7Var2.setMinValue(0);
        vv7Var2.setMaxValue(23);
        linearLayout.addView((View) vv7Var2, g2i.l(0.2f, 0, 270));
        vv7Var2.setFormatter(new aa3((byte) 24));
        vv7Var2.setOnValueChangedListener(tv7Var);
        vv7Var3.setMinValue(0);
        vv7Var3.setMaxValue(59);
        vv7Var3.setValue(0);
        vv7Var3.setFormatter(new aa3((byte) 25));
        linearLayout.addView((View) vv7Var3, g2i.l(0.3f, 0, 270));
        vv7Var3.setOnValueChangedListener(tv7Var);
        if (j > 0 && j != 2147483646) {
            long j3 = 1000 * j;
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(11, 0);
            mkVar = vv7Var2;
            int timeInMillis = (int) ((j3 - calendar.getTimeInMillis()) / 86400000);
            calendar.setTimeInMillis(j3);
            if (timeInMillis >= 0) {
                vv7Var3.setValue(calendar.get(12));
                mkVar.setValue(calendar.get(11));
                vv7Var.setValue(timeInMillis);
            }
        } else {
            mkVar = vv7Var2;
        }
        final boolean[] zArr = {true};
        final mk mkVar2 = mkVar;
        g(acVar, null, g, g2, i3, vv7Var, mkVar2, vv7Var3);
        acVar.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
        acVar.setGravity(17);
        acVar.setTextColor(v03);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(pm.o());
        acVar.setBackground(sue.e(v04, 8.0f));
        njVar.addView(acVar, g2i.t(-1, 48, 83, 16, 15, 16, 4));
        final int i7 = i3;
        acVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                zArr[0] = false;
                long j4 = g;
                long j5 = g2;
                byte b = i7;
                vv7 vv7Var4 = vv7Var;
                mk mkVar3 = mkVar2;
                nk nkVar = vv7Var3;
                boolean g3 = sk.g(null, null, j4, j5, b, vv7Var4, mkVar3, nkVar);
                long epochMilli = LocalDate.now().plusDays(vv7Var4.getValue()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
                Calendar calendar2 = calendar;
                calendar2.setTimeInMillis(epochMilli);
                calendar2.set(11, mkVar3.getValue());
                calendar2.set(12, nkVar.getValue());
                if (g3) {
                    calendar2.set(13, 0);
                }
                qkVar.B((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                ((sy0) jt2Var.b).z0.run();
            }
        });
        u8i.b(acVar, 0.02f, 1.2f);
        ac acVar2 = new ac(context, (byte) 13);
        acVar2.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
        acVar2.setGravity(17);
        if (i == 1) {
            i4 = 2131748072;
        } else {
            i4 = 2131746623;
        }
        acVar2.setText(rf6.M0(i4, null));
        acVar2.setTextColor(v04);
        acVar2.setTextSize(1, 14.0f);
        int M = pm.M(8.0f);
        int i8 = ave.X5;
        int v05 = ave.v0(null, i8, false);
        int v06 = ave.v0(null, i5, false);
        rq9 h0 = ave.h0(M, M, M, M, v05, v06, v06);
        xve M2 = bwe.M(i8);
        xve M3 = bwe.M(i5);
        acVar2.setBackground(h0);
        bwe.j(acVar2, h0, M2, M3, null);
        njVar.addView(acVar2, g2i.t(-1, 48, 83, 16, 0, 16, 16));
        acVar2.setOnClickListener(new b0(zArr, qkVar, jt2Var, (byte) 3));
        u8i.b(acVar2, 0.02f, 1.2f);
        sy0 sy0Var = (sy0) obj;
        sy0Var.Q = njVar;
        sy0Var.show();
        sy0Var.setOnDismissListener(new j5(zArr));
        sy0Var.o0(v02);
        sy0Var.E(v02);
        return jt2Var;
    }

    public static bf R(e eVar, wue wueVar) {
        URLSpan[] uRLSpanArr;
        if (eVar == null || eVar.getParentActivity() == null) {
            return null;
        }
        aa6 aa6Var = new aa6(eVar.getParentActivity(), eVar.getResourceProvider());
        SpannableString spannableString = new SpannableString(Html.fromHtml(rf6.M0(2131753938, null).replace("\n", "<br>")));
        for (URLSpan uRLSpan : (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class)) {
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            spannableString.setSpan(new lj(uRLSpan.getURL(), eVar, (byte) 1), spanStart, spanEnd, 0);
        }
        aa6Var.setText(spannableString);
        aa6Var.setTextSize(1, 16.0f);
        bwe.G(aa6Var, ave.e5, wueVar);
        bwe.C(aa6Var, ave.f5, wueVar);
        aa6Var.setPadding(pm.M(23.0f), 0, pm.M(23.0f), 0);
        aa6Var.setMovementMethod(new lm((byte) 0));
        bwe.X(aa6Var, ave.d5, wueVar);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, eVar.getParentActivity());
        alertDialog$Builder.n(aa6Var);
        String M0 = rf6.M0(2131753939, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        alertDialog$Builder.j(rf6.M0(2131753937, null), new j6(eVar, (byte) 2));
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        return bfVar;
    }

    public static AlertDialog$Builder S(Context context, TLRPC.EncryptedChat encryptedChat, wue wueVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
        alertDialog$Builder.a.V = rf6.M0(2131748193, null);
        vv7 vv7Var = new vv7(context, null);
        vv7Var.setMinValue(0);
        vv7Var.setMaxValue(20);
        int i = encryptedChat.ttl;
        if (i > 0 && i < 16) {
            vv7Var.setValue(i);
        } else if (i == 30) {
            vv7Var.setValue(16);
        } else if (i == 60) {
            vv7Var.setValue(17);
        } else if (i == 3600) {
            vv7Var.setValue(18);
        } else if (i == 86400) {
            vv7Var.setValue(19);
        } else if (i == 604800) {
            vv7Var.setValue(20);
        } else if (i == 0) {
            vv7Var.setValue(0);
        }
        vv7Var.setFormatter(new uh((byte) 11));
        alertDialog$Builder.n(vv7Var);
        alertDialog$Builder.g(rf6.M0(2131751277, null), new n(encryptedChat, vv7Var, (byte) 6));
        return alertDialog$Builder;
    }

    public static void T(e eVar, int i, zue zueVar, yue yueVar) {
        yue yueVar2;
        int i2;
        String str;
        if (eVar.getParentActivity() == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        ?? editTextBoldCursor = new EditTextBoldCursor(parentActivity);
        String str2 = null;
        editTextBoldCursor.setBackground(null);
        bwe.F(editTextBoldCursor, ave.o5, ave.p5, ave.k7, null);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
        alertDialog$Builder.a.V = rf6.M0(2131747859, null);
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        alertDialog$Builder.j(rf6.M0(2131751676, null), new qba((byte) 7));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(parentActivity);
        if (i != 0) {
            textView.setText(pm.X2(rf6.M0(2131751037, null)));
        } else {
            textView.setText(rf6.M0(2131751038, null));
        }
        textView.setTextSize(1, 16.0f);
        textView.setPadding(pm.M(23.0f), pm.M(12.0f), pm.M(23.0f), pm.M(6.0f));
        int i3 = ave.d5;
        bwe.X(textView, i3, null);
        linearLayout.addView(textView, g2i.o(-1, -2));
        editTextBoldCursor.setTextSize(1, 16.0f);
        bwe.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.B(ave.A6, null);
        editTextBoldCursor.setCursorSize(pm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, pm.M(4.0f), 0, 0);
        linearLayout.addView((View) editTextBoldCursor, g2i.t(-1, 36, 51, 24, 6, 24, 0));
        editTextBoldCursor.setOnEditorActionListener(new aj((byte) 0));
        List asList = Arrays.asList("Ancient", "Antique", "Autumn", "Baby", "Barely", "Baroque", "Blazing", "Blushing", "Bohemian", "Bubbly", "Burning", "Buttered", "Classic", "Clear", "Cool", "Cosmic", "Cotton", "Cozy", "Crystal", "Dark", "Daring", "Darling", "Dawn", "Dazzling", "Deep", "Deepest", "Delicate", "Delightful", "Divine", "Double", "Downtown", "Dreamy", "Dusky", "Dusty", "Electric", "Enchanted", "Endless", "Evening", "Fantastic", "Flirty", "Forever", "Frigid", "Frosty", "Frozen", "Gentle", "Heavenly", "Hyper", "Icy", "Infinite", "Innocent", "Instant", "Luscious", "Lunar", "Lustrous", "Magic", "Majestic", "Mambo", "Midnight", "Millenium", "Morning", "Mystic", "Natural", "Neon", "Night", "Opaque", "Paradise", "Perfect", "Perky", "Polished", "Powerful", "Rich", "Royal", "Sheer", "Simply", "Sizzling", "Solar", "Sparkling", "Splendid", "Spicy", "Spring", "Stellar", "Sugared", "Summer", "Sunny", "Super", "Sweet", "Tender", "Tenacious", "Tidal", "Toasted", "Totally", "Tranquil", "Tropical", "True", "Twilight", "Twinkling", "Ultimate", "Ultra", "Velvety", "Vibrant", "Vintage", "Virtual", "Warm", "Warmest", "Whipped", "Wild", "Winsome");
        List asList2 = Arrays.asList("Ambrosia", "Attack", "Avalanche", "Blast", "Bliss", "Blossom", "Blush", "Burst", "Butter", "Candy", "Carnival", "Charm", "Chiffon", "Cloud", "Comet", "Delight", "Dream", "Dust", "Fantasy", "Flame", "Flash", "Fire", "Freeze", "Frost", "Glade", "Glaze", "Gleam", "Glimmer", "Glitter", "Glow", "Grande", "Haze", "Highlight", "Ice", "Illusion", "Intrigue", "Jewel", "Jubilee", "Kiss", "Lights", "Lollypop", "Love", "Luster", "Madness", "Matte", "Mirage", "Mist", "Moon", "Muse", "Myth", "Nectar", "Nova", "Parfait", "Passion", "Pop", "Rain", "Reflection", "Rhapsody", "Romance", "Satin", "Sensation", "Silk", "Shine", "Shadow", "Shimmer", "Sky", "Spice", "Star", "Sugar", "Sunrise", "Sunset", "Sun", "Twist", "Unbound", "Velvet", "Vibrant", "Waters", "Wine", "Wink", "Wonder", "Zone");
        HashMap hashMap = new HashMap();
        c50.s(9306112, hashMap, "Berry", 14598550, "Brandy");
        c50.s(8391495, hashMap, "Cherry", 16744272, "Coral");
        c50.s(14372985, hashMap, "Cranberry", 14423100, "Crimson");
        c50.s(14725375, hashMap, "Mauve", 16761035, "Pink");
        c50.s(16711680, hashMap, "Red", 16711807, "Rose");
        c50.s(8406555, hashMap, "Russet", 16720896, "Scarlet");
        c50.s(15856113, hashMap, "Seashell", 16724889, "Strawberry");
        c50.s(16760576, hashMap, "Amber", 15438707, "Apricot");
        c50.s(16508850, hashMap, "Banana", 10601738, "Citrus");
        c50.s(11560192, hashMap, "Ginger", 16766720, "Gold");
        c50.s(16640272, hashMap, "Lemon", 16753920, "Orange");
        c50.s(16770484, hashMap, "Peach", 16739155, "Persimmon");
        c50.s(14996514, hashMap, "Sunflower", 15893760, "Tangerine");
        c50.s(16763004, hashMap, "Topaz", 16776960, "Yellow");
        c50.s(3688720, hashMap, "Clover", 8628829, "Cucumber");
        c50.s(5294200, hashMap, "Emerald", 11907932, "Olive");
        c50.s(65280, hashMap, "Green", 43115, "Jade");
        c50.s(2730887, hashMap, "Jungle", 12582656, "Lime");
        c50.s(776785, hashMap, "Malachite", 10026904, "Mint");
        c50.s(11394989, hashMap, "Moss", 3234721, "Azure");
        c50.s(255, hashMap, "Blue", 18347, "Cobalt");
        c50.s(5204422, hashMap, "Indigo", 96647, "Lagoon");
        c50.s(7461346, hashMap, "Aquamarine", 1182351, "Ultramarine");
        c50.s(128, hashMap, "Navy", 3101086, "Sapphire");
        c50.s(7788522, hashMap, "Sky", 32896, "Teal");
        c50.s(4251856, hashMap, "Turquoise", 10053324, "Amethyst");
        c50.s(5046581, hashMap, "Blackberry", 6373457, "Eggplant");
        c50.s(13148872, hashMap, "Lilac", 11894492, "Lavender");
        c50.s(13421823, hashMap, "Periwinkle", 8663417, "Plum");
        c50.s(6684825, hashMap, "Purple", 14204888, "Thistle");
        c50.s(14315734, hashMap, "Orchid", 2361920, "Violet");
        c50.s(4137225, hashMap, "Bronze", 3604994, "Chocolate");
        c50.s(8077056, hashMap, "Cinnamon", 3153694, "Cocoa");
        c50.s(7365973, hashMap, "Coffee", 7956873, "Rum");
        c50.s(5113350, hashMap, "Mahogany", 7875865, "Mocha");
        c50.s(12759680, hashMap, "Sand", 8924439, "Sienna");
        c50.s(7864585, hashMap, "Maple", 15787660, "Khaki");
        c50.s(12088115, hashMap, "Copper", 12144200, "Chestnut");
        c50.s(15653316, hashMap, "Almond", 16776656, "Cream");
        c50.s(12186367, hashMap, "Diamond", 11109127, "Honey");
        c50.s(16777200, hashMap, "Ivory", 15392968, "Pearl");
        c50.s(15725299, hashMap, "Porcelain", 13745832, "Vanilla");
        c50.s(16777215, hashMap, "White", 8421504, "Gray");
        c50.s(0, hashMap, "Black", 15266260, "Chrome");
        c50.s(3556687, hashMap, "Charcoal", 789277, "Ebony");
        c50.s(12632256, hashMap, "Silver", 16119285, "Smoke");
        c50.s(2499381, hashMap, "Steel", 5220413, "Apple");
        c50.s(8434628, hashMap, "Glacier", 16693933, "Melon");
        c50.s(12929932, hashMap, "Mulberry", 11126466, "Opal");
        hashMap.put(5547512, "Blue");
        if (yueVar == null) {
            yueVar2 = ave.B0().i(false);
        } else {
            yueVar2 = yueVar;
        }
        if (yueVar2 == null || (i2 = yueVar2.c) == 0) {
            i2 = pm.q(ave.q0())[0];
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
            str = zo6.q((String) asList.get(secureRandom.nextInt(asList.size())), " ", str2, new StringBuilder());
        } else {
            str = str2 + " " + ((String) asList2.get(secureRandom.nextInt(asList2.size())));
        }
        editTextBoldCursor.setText(str);
        editTextBoldCursor.setSelection(editTextBoldCursor.length());
        wg wgVar = new wg(editTextBoldCursor, (byte) 2);
        bf bfVar = alertDialog$Builder.a;
        bfVar.setOnShowListener(wgVar);
        eVar.showDialog(bfVar);
        editTextBoldCursor.requestFocus();
        bfVar.d(-1).setOnClickListener(new bj(eVar, editTextBoldCursor, yueVar, zueVar, bfVar, (byte) 0));
    }

    public static void U(Activity activity, String str, int i, int i2, int i3, yjf yjfVar) {
        if (activity == null) {
            return;
        }
        int v0 = ave.v0(null, ave.d5, false);
        int v02 = ave.v0(null, ave.b5, false);
        ave.v0(null, ave.sj, false);
        ave.v0(null, ave.wj, false);
        ave.v0(null, ave.y8, false);
        ave.v0(null, ave.A8, false);
        ave.v0(null, ave.c6, false);
        ave.v0(null, ave.Bi, false);
        ave.v0(null, ave.xi, false);
        ave.v0(null, ave.zi, false);
        sy0 j = qp8.j(activity, false, 1, null);
        j.x0 = false;
        ?? vv7Var = new vv7(activity, null);
        nj njVar = new nj(activity, vv7Var);
        njVar.setOrientation(0);
        njVar.setWeightSum(1.0f);
        vv7Var.setAllItemsCount(24);
        vv7Var.setItemCount(5);
        vv7Var.setTextColor(v0);
        vv7Var.setGravity(5);
        vv7Var.setTextOffset(-pm.M(12.0f));
        ?? vv7Var2 = new vv7(activity, null);
        vv7Var2.setWrapSelectorWheel(true);
        vv7Var2.setAllItemsCount(60);
        vv7Var2.setItemCount(5);
        vv7Var2.setTextColor(v0);
        vv7Var2.setGravity(3);
        vv7Var2.setTextOffset(pm.M(12.0f));
        final bi biVar = new bi(i2, i3, (mj) vv7Var, (oj) vv7Var2, i, njVar);
        njVar.addView((View) vv7Var, g2i.l(0.5f, 0, 270));
        vv7Var.setFormatter(new uh((byte) 8));
        vv7Var.setOnValueChangedListener(new tv7() {
            @Override
            public final void f(vv7 vv7Var3, int i4) {
                byte b = r2;
                bi biVar2 = biVar;
                switch (b) {
                    case 0:
                        biVar2.a(Boolean.TRUE);
                        return;
                    default:
                        biVar2.a(Boolean.TRUE);
                        return;
                }
            }
        });
        njVar.addView((View) vv7Var2, g2i.l(0.5f, 0, 270));
        vv7Var2.setFormatter(new uh((byte) 9));
        vv7Var2.setOnValueChangedListener(new tv7() {
            @Override
            public final void f(vv7 vv7Var3, int i4) {
                byte b = r2;
                bi biVar2 = biVar;
                switch (b) {
                    case 0:
                        biVar2.a(Boolean.TRUE);
                        return;
                    default:
                        biVar2.a(Boolean.TRUE);
                        return;
                }
            }
        });
        biVar.a(Boolean.FALSE);
        pj pjVar = new pj(activity, vv7Var, vv7Var2);
        pjVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextColor(v0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        frameLayout.addView(textView, g2i.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 8));
        pjVar.addView(frameLayout, g2i.t(-1, -2, 51, 22, 0, 0, 4));
        pjVar.addView(njVar, g2i.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        k61 k61Var = new k61(null, activity, true);
        k61Var.setRoundRadius(24);
        k61Var.i(rf6.M0(2131745195, null), false, true);
        k61Var.setOnClickListener(new i5(r1, (byte) 1));
        pjVar.addView(k61Var, g2i.t(-1, 48, 0, 16, 12, 16, 12));
        j.Q = pjVar;
        j.show();
        j.setOnDismissListener(new vg(yjfVar, vv7Var, vv7Var2, (byte) 1));
        j.o0(v02);
        j.E(v02);
        sy0[] sy0VarArr = {j};
    }

    public static bf V(Activity activity, final long j, final long j2, String str, final Runnable runnable, wue wueVar) {
        String[] strArr;
        boolean z;
        final String str2 = str;
        SharedPreferences sharedPreferences = gg7.w1(zhf.w0).c4;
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
            strArr = new String[]{rf6.M0(2131743026, null), rf6.M0(2131744889, null), rf6.M0(2131748329, null), rf6.M0(2131743025, null)};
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
            strArr = new String[]{rf6.M0(2131743025, null), rf6.M0(2131743026, null), rf6.M0(2131744889, null), rf6.M0(2131748329, null), rf6.M0(2131747353, null)};
        }
        String[] strArr2 = strArr;
        LinearLayout n = of4.n(activity, 1);
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, activity);
        int i3 = 0;
        while (i3 < strArr2.length) {
            i79 i79Var = new i79(activity, wueVar);
            i79Var.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
            i79Var.setTag(Integer.valueOf(i3));
            a(i79Var, ave.a7, ave.y5, wueVar);
            String str3 = strArr2[i3];
            if (iArr[0] == i3) {
                z = z2;
            } else {
                z = false;
            }
            i79Var.b(str3, z);
            n.addView(i79Var);
            i79Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = gg7.w1(zhf.w0).c4.edit();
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
                        vu7.o(zhf.w0).f(j3, j2);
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
                            vu7.o(zhf.w0).g(2);
                        } else if (str4.equals("vibrate_group")) {
                            vu7.o(zhf.w0).g(0);
                        } else {
                            boolean equals = str4.equals("vibrate_react");
                            int i7 = zhf.w0;
                            if (equals) {
                                vu7.o(i7).g(4);
                            } else {
                                vu7.o(i7).g(1);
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
        String M0 = rf6.M0(2131743027, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        alertDialog$Builder.n(n);
        alertDialog$Builder.j(rf6.M0(2131752532, null), null);
        return bfVar;
    }

    public static bf W(Context context, wue wueVar, String[] strArr, int i, String str, String str2, au2 au2Var) {
        wue wueVar2;
        boolean z;
        int i2;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            for (String str3 : strArr) {
                if (activity.checkSelfPermission(str3) != 0 && activity.shouldShowRequestPermissionRationale(str3)) {
                    wueVar2 = wueVar;
                    z = true;
                    break;
                }
            }
        }
        wueVar2 = wueVar;
        z = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar2, context);
        int i3 = ave.F5;
        alertDialog$Builder.l(i, 72, ave.v0(null, i3, false), null);
        alertDialog$Builder.m(i3, null);
        if (z) {
            str = str2;
        }
        SpannableStringBuilder X2 = pm.X2(str);
        bf bfVar = alertDialog$Builder.a;
        bfVar.X = X2;
        if (z) {
            i2 = 2131746832;
        } else {
            i2 = 2131752852;
        }
        alertDialog$Builder.j(rf6.M0(i2, null), new th(z, context, atomicBoolean, au2Var, (byte) 0));
        alertDialog$Builder.g(rf6.M0(2131752847, null), new n(atomicBoolean, au2Var, (byte) 3));
        bfVar.setOnDismissListener(new ah(atomicBoolean, au2Var, (byte) 1));
        return bfVar;
    }

    public static void X(int i, long j, int i2, yjf yjfVar) {
        Y(i, j, i2, yjfVar, 0L);
    }

    public static boolean Y(final int r24, final long r25, int r27, defpackage.yjf r28, long r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sk.Y(int, long, int, yjf, long):boolean");
    }

    public static boolean Z(int i, ArrayList arrayList, int i2, yjf yjfVar) {
        wue j63Var;
        wue wueVar;
        if (arrayList.isEmpty()) {
            yjfVar.a(new HashMap());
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
            long Q1 = gg7.w1(i).Q1(longValue);
            if (Q1 <= j && longValue > j) {
                Q1 = nth.j(gg7.w1(i).R2(longValue));
            }
            hashMap.put(l, Long.valueOf(Q1));
            j2 += Q1;
            long j3 = j;
            l0b.v(i, false).P.put(l, Integer.valueOf(i2));
            int i6 = (Q1 > j3 ? 1 : (Q1 == j3 ? 0 : -1));
            if (i6 > 0) {
                i5++;
            }
            if (i6 > 0 && z && gg7.w1(i).d4.getLong(qp8.n(longValue, "ask_paid_message_", "_price"), j3) < Q1) {
                z = false;
            }
            i3 = i5;
            j = 0;
        }
        int i7 = i3;
        long max = j2 * Math.max(1, i2);
        if (!z && max > 0) {
            Activity v0 = pm.v0();
            e T = LaunchActivity.T();
            if (!PhotoViewer.q0().W0()) {
                if (T != null) {
                    if (!T.hasShownSheet()) {
                        j63Var = T.getResourceProvider();
                        wueVar = j63Var;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) pm.X2(rf6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
                        spannableStringBuilder.append((CharSequence) " ");
                        spannableStringBuilder.append((CharSequence) pm.X2(rf6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', rf6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
                        f0(v0, rf6.M0(2131748160, null), spannableStringBuilder, rf6.M0(2131748173, null), rf6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new wf(i, max, wueVar, yjfVar, v0, arrayList, hashMap), wueVar, true);
                        return true;
                    }
                } else {
                    wueVar = null;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    spannableStringBuilder2.append((CharSequence) pm.X2(rf6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
                    spannableStringBuilder2.append((CharSequence) " ");
                    spannableStringBuilder2.append((CharSequence) pm.X2(rf6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', rf6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
                    f0(v0, rf6.M0(2131748160, null), spannableStringBuilder2, rf6.M0(2131748173, null), rf6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new wf(i, max, wueVar, yjfVar, v0, arrayList, hashMap), wueVar, true);
                    return true;
                }
            }
            j63Var = new j63();
            wueVar = j63Var;
            SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
            spannableStringBuilder22.append((CharSequence) pm.X2(rf6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
            spannableStringBuilder22.append((CharSequence) " ");
            spannableStringBuilder22.append((CharSequence) pm.X2(rf6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', rf6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
            f0(v0, rf6.M0(2131748160, null), spannableStringBuilder22, rf6.M0(2131748173, null), rf6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new wf(i, max, wueVar, yjfVar, v0, arrayList, hashMap), wueVar, true);
            return true;
        }
        yjfVar.a(hashMap);
        return false;
    }

    public static void a(i79 i79Var, int i, int i2, wue wueVar) {
        for (int i3 = 0; i3 < i79Var.getChildCount(); i3++) {
            View childAt = i79Var.getChildAt(i3);
            if (childAt instanceof RadioButton) {
                bwe.O((RadioButton) childAt, i, i2, wueVar);
                return;
            }
        }
        i79Var.a(ave.u0(i, wueVar), ave.u0(i2, wueVar));
    }

    public static boolean a0(int i, long j) {
        long Q1 = gg7.w1(i).Q1(j);
        if (Q1 <= 0 && j > 0) {
            Q1 = nth.j(gg7.w1(i).R2(j));
        }
        if (Q1 > 0 && Q1 > gg7.w1(i).d4.getLong(qp8.n(j, "ask_paid_message_", "_price"), 0L)) {
            return true;
        }
        return false;
    }

    public static void b(vv7 vv7Var, vv7 vv7Var2, vv7 vv7Var3) {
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
        vv7Var3.setMaxValue(i7);
        vv7Var3.setMinValue(i4);
        int value = vv7Var3.getValue();
        if (value == i7) {
            i = i8;
        } else {
            i = 11;
        }
        vv7Var2.setMaxValue(i);
        if (value == i4) {
            i2 = i5;
        } else {
            i2 = 0;
        }
        vv7Var2.setMinValue(i2);
        int value2 = vv7Var2.getValue();
        calendar.set(1, value);
        calendar.set(2, value2);
        int actualMaximum = calendar.getActualMaximum(5);
        if (value == i7 && value2 == i8) {
            actualMaximum = Math.min(i9, actualMaximum);
        }
        vv7Var.setMaxValue(actualMaximum);
        if (value == i4 && value2 == i5) {
            i3 = i6;
        }
        vv7Var.setMinValue(i3);
    }

    public static void b0(rk rkVar, bf bfVar, e eVar) {
        if (eVar.getParentActivity() != null) {
            pm.x1(rkVar);
            String obj = rkVar.getText().toString();
            int i = ave.a;
            zue zueVar = new zue();
            File h = a.h();
            zueVar.b = new File(h, "theme" + Utilities.b.nextLong() + ".attheme").getAbsolutePath();
            zueVar.a = obj;
            ave.e0 = ave.b1(ave.I.m0);
            zueVar.I = zhf.w0;
            ave.w1(zueVar, true, true, false);
            ws7.e().k(ws7.x4, new Object[0]);
            new ThemeEditorView().d(eVar.getParentActivity(), zueVar);
            bfVar.dismiss();
            SharedPreferences g1 = gg7.g1();
            if (g1.getBoolean("themehint", false)) {
                return;
            }
            g1.edit().putBoolean("themehint", true).commit();
            try {
                Toast.makeText(eVar.getParentActivity(), rf6.M0(2131751633, null), 1).show();
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }

    public static long c(k61 k61Var, vv7 vv7Var, vv7 vv7Var2, vv7 vv7Var3, vv7 vv7Var4) {
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i = 1;
        int i2 = calendar.get(1);
        int value = ((vv7Var2.getValue() - 120) / 12) + i2;
        calendar.clear();
        calendar.set(1, value);
        calendar.set(2, (vv7Var2.getValue() - 120) % 12);
        vv7Var.setMinValue(1);
        vv7Var.setMaxValue(calendar.getActualMaximum(5));
        int value2 = vv7Var.getValue();
        int value3 = vv7Var3.getValue();
        int value4 = vv7Var4.getValue();
        calendar.set(5, value2);
        calendar.set(11, value3);
        calendar.set(12, value4);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.setTimeInMillis(timeInMillis);
        if (k61Var != null) {
            if (value2 == 0) {
                i = 0;
            } else if (i2 != value) {
                i = 2;
            }
            k61Var.setText(rf6.D0().w0(i + 9).format(timeInMillis));
        }
        return timeInMillis;
    }

    public static android.app.Dialog c0(final int r23, defpackage.jxb r24, org.telegram.ui.ActionBar.e r25, org.telegram.tgnet.TLObject r26, java.lang.Object... r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sk.c0(int, jxb, org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLObject, java.lang.Object[]):android.app.Dialog");
    }

    public static void d(vv7 vv7Var, vv7 vv7Var2, vv7 vv7Var3) {
        int i;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i2 = 1;
        int i3 = calendar.get(1);
        int i4 = calendar.get(2);
        int i5 = calendar.get(5);
        vv7Var3.setMinValue(i3);
        int value = vv7Var3.getValue();
        if (value == i3) {
            i = i4;
        } else {
            i = 0;
        }
        vv7Var2.setMinValue(i);
        int value2 = vv7Var2.getValue();
        if (value == i3 && value2 == i4) {
            i2 = i5;
        }
        vv7Var.setMinValue(i2);
    }

    public static void d0(Context context, wue wueVar, String str, tcd tcdVar, final yjf yjfVar, n62 n62Var) {
        final View view;
        Activity X = pm.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        final bf[] bfVarArr = new bf[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
        String M0 = rf6.M0(2131746684, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.M0(2131746685, null);
        final ?? editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = ave.d5;
        bwe.X(editTextBoldCursor, i, wueVar);
        bwe.D(editTextBoldCursor, ave.Gi, wueVar);
        editTextBoldCursor.setHint(rf6.M0(2131746683, null));
        editTextBoldCursor.setInputType(17);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setMaxLines(10);
        editTextBoldCursor.setSingleLine(false);
        editTextBoldCursor.setPadding(pm.M(16.0f), pm.M(13.0f), pm.M(16.0f), pm.M(13.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.B(ave.k6, wueVar);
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
                zj zjVar = zj.this;
                String trim = zjVar.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    matches = false;
                } else {
                    matches = sk.a.matcher(trim.trim()).matches();
                }
                if (!matches) {
                    pm.E3(zjVar);
                    return true;
                }
                yjfVar.a(trim);
                bf bfVar2 = bfVarArr[0];
                if (bfVar2 != null) {
                    bfVar2.dismiss();
                }
                View view2 = view;
                if (view2 != null) {
                    view2.requestFocus();
                }
                return true;
            }
        });
        ShapeDrawable Z = ave.Z(pm.M(22.0f), ave.q1(0.06f, ave.u0(i, wueVar)));
        xve K = bwe.K(0.06f, i);
        editTextBoldCursor.setBackground(Z);
        bwe.j(editTextBoldCursor, Z, K, null, wueVar);
        LinearLayout j = dd8.j(context, 1);
        j.addView((View) editTextBoldCursor, g2i.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
        int i2 = e7g.f;
        if (tcdVar != null && (tcdVar.site_name != null || tcdVar.title != null || tcdVar.description != null || tcdVar.photo != null || tcdVar.document != null)) {
            e7g e7gVar = new e7g(context, wueVar);
            e7gVar.setWebPage(tcdVar);
            j.addView(e7gVar, g2i.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
        }
        alertDialog$Builder.b();
        alertDialog$Builder.n(j);
        bfVar.a = Math.min(pm.M(320.0f), (pm.q.x * 85) / 100);
        alertDialog$Builder.j(rf6.M0(2131751277, null), new n(editTextBoldCursor, yjfVar, (byte) 5));
        alertDialog$Builder.g(rf6.M0(2131752532, null), new uh((byte) 10));
        if (n62Var != null) {
            alertDialog$Builder.h(rf6.M0(2131751521, null), new l0(n62Var, (byte) 16));
        }
        bfVarArr[0] = bfVar;
        bfVar.n0 = false;
        bfVar.setOnDismissListener(new n1(editTextBoldCursor, (byte) 2));
        bfVarArr[0].setOnShowListener(new fi(editTextBoldCursor, (byte) 0));
        bfVarArr[0].show();
        TextView textView = (TextView) bfVarArr[0].d(-3);
        if (textView != null) {
            bwe.X(textView, ave.k7, null);
        }
    }

    public static void e(TextView textView, vv7 vv7Var, xj xjVar, yj yjVar) {
        String str;
        String str2;
        int value = vv7Var.getValue();
        int value2 = xjVar.getValue();
        int value3 = yjVar.getValue();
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
            str = rf6.G(i, "Days", new Object[0]);
        }
        if (i2 <= 0) {
            str2 = "";
        } else {
            str2 = rf6.G(i2, "Hours", new Object[0]);
        }
        if (i3 > 0) {
            str3 = rf6.G(i3, "Minutes", new Object[0]);
        }
        textView.setText(rf6.a0(null, null, 2131746705, rf6.a0(null, null, 2131746704, str, str2, str3).trim()));
    }

    public static void e0(jxb jxbVar, e eVar, boolean z, boolean z2, TLObject tLObject) {
        if (jxbVar != null && jxbVar.code != 406 && jxbVar.text != null && eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
            String M0 = rf6.M0(2131689472, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            String str = jxbVar.text;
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
                    bfVar.X = rf6.M0(2131748364, null);
                    break;
                case 1:
                    bfVar.X = rf6.M0(2131746123, null);
                    break;
                case 2:
                    bfVar.X = rf6.M0(2131751671, null);
                    break;
                case 3:
                case '\b':
                case '\r':
                    if (z) {
                        bfVar.X = rf6.M0(2131752195, null);
                        break;
                    } else {
                        bfVar.X = rf6.M0(2131749031, null);
                        break;
                    }
                case 4:
                    bfVar.X = rf6.M0(2131743141, null);
                    break;
                case 5:
                    bfVar.X = rf6.M0(2131747662, null);
                    alertDialog$Builder.g(rf6.M0(2131747932, null), new j6(eVar, (byte) 1));
                    break;
                case 6:
                    if (z) {
                        bfVar.X = rf6.M0(2131752193, null);
                        break;
                    } else {
                        bfVar.X = rf6.M0(2131749029, null);
                        break;
                    }
                case 7:
                case 11:
                    if (tLObject instanceof y2e) {
                        bfVar.X = rf6.M0(2131754357, null);
                        break;
                    } else {
                        bfVar.X = rf6.M0(2131754470, null);
                        break;
                    }
                case '\t':
                    bfVar.X = rf6.M0(2131742151, null);
                    break;
                case '\n':
                    bfVar.X = rf6.M0(2131754458, null);
                    break;
                case '\f':
                    if (z) {
                        bfVar.X = rf6.M0(2131752196, null);
                        break;
                    } else {
                        bfVar.X = rf6.M0(2131749032, null);
                        break;
                    }
                case 14:
                    if (z) {
                        bfVar.X = rf6.M0(2131752194, null);
                        break;
                    } else {
                        bfVar.X = rf6.M0(2131749030, null);
                        break;
                    }
                case 15:
                    bfVar.V = rf6.M0(2131752207, null);
                    if (tLObject instanceof a2e) {
                        bfVar.X = rf6.M0(2131752209, null);
                        break;
                    } else {
                        bfVar.X = rf6.M0(2131752208, null);
                        break;
                    }
                case 16:
                    bfVar.V = rf6.M0(2131752207, null);
                    bfVar.X = rf6.M0(2131743170, null);
                    break;
                case 17:
                    if (z) {
                        bfVar.X = rf6.M0(2131752192, null);
                        break;
                    } else {
                        bfVar.X = rf6.M0(2131749028, null);
                        break;
                    }
                case 18:
                    bfVar.X = rf6.M0(2131754469, null);
                    break;
                case 19:
                    if (z2) {
                        bfVar.X = rf6.M0(2131748753, null);
                        break;
                    } else if (z) {
                        bfVar.X = rf6.M0(2131748754, null);
                        break;
                    } else {
                        bfVar.X = rf6.M0(2131748751, null);
                        break;
                    }
                case 20:
                    bfVar.V = rf6.M0(2131742714, null);
                    bfVar.X = rf6.M0(2131742784, null);
                    break;
                default:
                    bfVar.X = rf6.M0(2131751028, null) + "\n" + jxbVar.text;
                    break;
            }
            c50.v(null, 2131747363, alertDialog$Builder, null);
        }
    }

    public static void f(int i, iqb iqbVar, lnd lndVar) {
        s8d s8dVar;
        if (lndVar != null && !lndVar.missing_invitees.isEmpty() && iqbVar != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList<cjc> arrayList4 = lndVar.missing_invitees;
            int size = arrayList4.size();
            int i2 = 0;
            while (i2 < size) {
                cjc cjcVar = arrayList4.get(i2);
                i2++;
                cjc cjcVar2 = cjcVar;
                if (lndVar.updates != null) {
                    for (int i3 = 0; i3 < lndVar.updates.users.size(); i3++) {
                        s8dVar = lndVar.updates.users.get(i3);
                        if (s8dVar.id == cjcVar2.user_id) {
                            break;
                        }
                    }
                }
                s8dVar = null;
                if (s8dVar == null) {
                    s8dVar = gg7.w1(i).b2(Long.valueOf(cjcVar2.user_id));
                }
                if (s8dVar != null) {
                    arrayList.add(s8dVar);
                    if (cjcVar2.premium_required_for_pm) {
                        arrayList2.add(Long.valueOf(s8dVar.id));
                    }
                    if (cjcVar2.premium_would_allow_invite) {
                        arrayList3.add(Long.valueOf(s8dVar.id));
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                pm.i3(new ua7(i, iqbVar, arrayList, arrayList2, arrayList3, (byte) 3), 200L);
            }
        }
    }

    public static bf f0(Activity activity, String str, CharSequence charSequence, CharSequence charSequence2, String str2, yjf yjfVar, wue wueVar, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int M;
        if (activity == null) {
            yjfVar.a(Boolean.FALSE);
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, activity);
        bh2[] bh2VarArr = new bh2[1];
        boolean[] zArr = {false};
        ac acVar = new ac(activity, (byte) 14);
        ws7.i(acVar);
        bwe.X(acVar, ave.d5, wueVar);
        acVar.setTextSize(1, 16.0f);
        if (rf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        acVar.setGravity(i | 48);
        acVar.setText(charSequence);
        hj hjVar = new hj(activity, bh2VarArr, (byte) 4);
        bf bfVar = alertDialog$Builder.a;
        bfVar.K = (byte) 6;
        alertDialog$Builder.n(hjVar);
        TextView textView = new TextView(activity);
        of4.x(textView, ave.y8, wueVar, 1, 20.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        if (rf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(str);
        if (rf6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        hjVar.addView(textView, g2i.d(-1, -2.0f, i3 | 48, 24.0f, 8.0f, 24.0f, 0.0f));
        if (rf6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        hjVar.addView(acVar, g2i.d(-2, -2.0f, i4 | 48, 24.0f, 48.0f, 24.0f, 6.0f));
        if (!TextUtils.isEmpty(charSequence2)) {
            bh2 bh2Var = new bh2(1, wueVar, activity);
            bh2VarArr[0] = bh2Var;
            int i7 = ave.c6;
            rq9 d0 = ave.d0(ave.u0(i7, wueVar), 7, pm.M(12.0f));
            xve M2 = bwe.M(i7);
            bh2Var.setBackground(d0);
            bwe.j(bh2Var, d0, null, M2, wueVar);
            bh2VarArr[0].setMultiline(true);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) bh2VarArr[0].getCheckBoxView().getLayoutParams();
            layoutParams.topMargin = 0;
            if (rf6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            layoutParams.gravity = i5 | 16;
            bh2VarArr[0].getCheckBoxView().setLayoutParams(layoutParams);
            bh2VarArr[0].e(charSequence2, "", false, false, false);
            bh2 bh2Var2 = bh2VarArr[0];
            if (rf6.a0) {
                i6 = pm.M(4.0f);
            } else {
                i6 = 0;
            }
            int M3 = pm.M(12.0f);
            if (rf6.a0) {
                M = 0;
            } else {
                M = pm.M(4.0f);
            }
            bh2Var2.setPadding(i6, M3, M, pm.M(12.0f));
            hjVar.addView(bh2VarArr[0], g2i.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 0.0f));
            bh2VarArr[0].setOnClickListener(new nf(zArr, (byte) 5));
        }
        alertDialog$Builder.j(str2, new kf((byte) 0, yjfVar, zArr));
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        if (z) {
            bfVar.Y0 = true;
        }
        bfVar.show();
        return bfVar;
    }

    public static boolean g(TextView textView, TextView textView2, long j, long j2, int i, vv7 vv7Var, vv7 vv7Var2, vv7 vv7Var3) {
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
        int value = vv7Var.getValue();
        int value2 = vv7Var2.getValue();
        int value3 = vv7Var3.getValue();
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
        vv7Var.setMinValue(0);
        int i15 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
        if (i15 > 0) {
            vv7Var.setMaxValue(i3);
        }
        int value4 = vv7Var.getValue();
        if (value4 == 0) {
            i6 = i13;
        } else {
            i6 = 0;
        }
        vv7Var2.setMinValue(i6);
        if (i15 > 0) {
            if (value4 == i3) {
                i10 = i4;
            } else {
                i10 = 23;
            }
            vv7Var2.setMaxValue(i10);
        }
        int value5 = vv7Var2.getValue();
        if (value4 == 0 && value5 == i13) {
            i7 = i14;
        } else {
            i7 = 0;
        }
        vv7Var3.setMinValue(i7);
        if (i15 > 0) {
            if (value4 == i3 && value5 == i4) {
                i9 = i12;
            } else {
                i9 = 59;
            }
            vv7Var3.setMaxValue(i9);
        }
        int value6 = vv7Var3.getValue();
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
            textView.setText(rf6.D0().w0((i * 3) + i8).format(timeInMillis2));
        }
        if (textView2 != null) {
            int i17 = (int) ((timeInMillis2 - j3) / 1000);
            if (i17 > 86400) {
                z2 = false;
                G = rf6.G(Math.round(i17 / 86400.0f), "DaysSchedule", new Object[0]);
            } else {
                z2 = false;
                z2 = false;
                z2 = false;
                if (i17 >= 3600) {
                    G = rf6.G(Math.round(i17 / 3600.0f), "HoursSchedule", new Object[0]);
                } else if (i17 >= 60) {
                    G = rf6.G(Math.round(i17 / 60.0f), "MinutesSchedule", new Object[0]);
                } else {
                    G = rf6.G(i17, "SecondsSchedule", new Object[0]);
                }
            }
            if (textView2.getTag() != null) {
                z = true;
                Object[] objArr = new Object[1];
                objArr[z2 ? 1 : 0] = G;
                textView2.setText(rf6.a0("VoipChannelScheduleInfo", null, 2131742871, objArr));
            } else {
                z = true;
                Object[] objArr2 = new Object[1];
                objArr2[z2 ? 1 : 0] = G;
                textView2.setText(rf6.a0("VoipGroupScheduleInfo", null, 2131742750, objArr2));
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

    public static void g0(org.telegram.ui.ActionBar.e r29, long r30, final defpackage.s8d r32, final defpackage.iqb r33, final org.telegram.tgnet.TLRPC.EncryptedChat r34, final boolean r35, defpackage.lqb r36, final defpackage.pi7 r37, defpackage.wue r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sk.g0(org.telegram.ui.ActionBar.e, long, s8d, iqb, org.telegram.tgnet.TLRPC$EncryptedChat, boolean, lqb, pi7, wue):void");
    }

    public static boolean h(Context context, int i, long j, boolean z) {
        iqb O0;
        if (nth.y(j) && (O0 = gg7.w1(i).O0(Long.valueOf(-j))) != null && O0.slowmode_enabled && !gd2.N(O0)) {
            if (!z) {
                lqb P0 = gg7.w1(i).P0(O0.id);
                if (P0 == null) {
                    P0 = wi7.c0(i).J0(O0.id, gd2.T(O0), new CountDownLatch(1), false, false, 0);
                }
                if (P0 != null && P0.slowmode_next_send_date >= ConnectionsManager.getInstance(i).getCurrentTime()) {
                    z = true;
                }
            }
            if (z) {
                K(context, O0.title, rf6.M0(2131744794, null)).o();
                return true;
            }
            return false;
        }
        return false;
    }

    public static void h0(wu1 wu1Var, z77 z77Var, long j, wue wueVar, om1 om1Var) {
        s8d s8dVar;
        iqb iqbVar;
        int M;
        int M2;
        if (wu1Var.getParentActivity() != null && z77Var != null) {
            l5 accountInstance = wu1Var.getAccountInstance();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i > 0) {
                s8dVar = gg7.w1(accountInstance.a).b2(Long.valueOf(j));
            } else {
                s8dVar = null;
            }
            if (i < 0) {
                iqbVar = gg7.w1(accountInstance.a).O0(Long.valueOf(-j));
            } else {
                iqbVar = null;
            }
            if (s8dVar != null || iqbVar != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, wu1Var.getParentActivity());
                bf bfVar = alertDialog$Builder.a;
                bfVar.Q0 = false;
                bfVar.R = new n1(om1Var, (byte) 3);
                bfVar.V = rf6.M0(2131753646, null);
                if (s8dVar != null) {
                    bfVar.X = pm.X2(rf6.a0("BlockUserReplyAlert", null, 2131753640, iif.k(s8dVar, true)));
                } else {
                    bfVar.X = pm.X2(rf6.a0("BlockUserReplyAlert", null, 2131753640, iqbVar.title));
                }
                LinearLayout linearLayout = new LinearLayout(wu1Var.getParentActivity());
                linearLayout.setOrientation(1);
                bh2[] bh2VarArr = {new bh2(1, wueVar, wu1Var.getParentActivity())};
                bh2VarArr[0].setBackgroundDrawable(ave.L0(false));
                bh2VarArr[0].setTag(0);
                bh2VarArr[0].e(rf6.M0(2131751425, null), "", true, false, false);
                bh2 bh2Var = bh2VarArr[0];
                if (rf6.a0) {
                    M = pm.M(16.0f);
                } else {
                    M = pm.M(8.0f);
                }
                if (rf6.a0) {
                    M2 = pm.M(8.0f);
                } else {
                    M2 = pm.M(16.0f);
                }
                bh2Var.setPadding(M, 0, M2, 0);
                linearLayout.addView(bh2VarArr[0], g2i.o(-1, -2));
                bh2VarArr[0].setOnClickListener(new ui(bh2VarArr, (byte) 1));
                alertDialog$Builder.n(linearLayout);
                alertDialog$Builder.j(rf6.M0(2131753649, null), new wi(s8dVar, accountInstance, wu1Var, iqbVar, z77Var, bh2VarArr, wueVar));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                wu1Var.showDialog(bfVar);
                TextView textView = (TextView) bfVar.d(-1);
                if (textView != null) {
                    bwe.X(textView, ave.k7, null);
                }
            }
        }
    }

    public static bf i(Activity activity, ok okVar) {
        if (zhf.c() < 2) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        bf bfVar = alertDialog$Builder.a;
        ee eeVar = bfVar.M0;
        bf[] bfVarArr = new bf[1];
        LinearLayout n = of4.n(activity, 1);
        for (int i = 0; i < 4; i++) {
            if (zhf.h(i).f() != null) {
                m5 m5Var = new m5(activity, false);
                m5Var.f = i;
                s8d f = zhf.h(i).f();
                nd0 nd0Var = m5Var.e;
                nd0Var.p(f);
                m5Var.a.l(uv2.m(0, f.first_name, f.last_name), false);
                wf0 wf0Var = m5Var.c;
                wf0Var.getImageReceiver().d = i;
                wf0Var.g(f, nd0Var);
                m5Var.d.setVisibility(4);
                m5Var.setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
                m5Var.setBackgroundDrawable(ave.L0(false));
                n.addView(m5Var, g2i.o(-1, 50));
                m5Var.setOnClickListener(new b0(bfVarArr, eeVar, okVar, (byte) 4));
            }
        }
        bfVar.V = rf6.M0(2131745194, null);
        alertDialog$Builder.n(n);
        alertDialog$Builder.j(rf6.M0(2131752532, null), null);
        bfVarArr[0] = bfVar;
        return bfVar;
    }

    public static void i0(Context context, int i, long j) {
        sy0 g = dd8.g(1, null, context, false);
        LinearLayout j2 = dd8.j(context, 1);
        j2.setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j2.addView(frameLayout, g2i.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232805);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, g2i.e(-1, -1, 17));
        int M = pm.M(80.0f);
        int i2 = ave.xi;
        ShapeDrawable I = ave.I(M, ave.v0(null, i2, false));
        xve M2 = bwe.M(i2);
        frameLayout2.setBackground(I);
        bwe.j(frameLayout2, I, M2, null, null);
        frameLayout.addView(frameLayout2, g2i.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        int i3 = ave.A6;
        of4.x(textView, i3, null, 1, 20.0f);
        textView.setText(rf6.M0(2131752567, null));
        textView.setGravity(17);
        TextView l = dd8.l(j2, textView, g2i.k(32.0f, 16.0f, 32.0f, 8.0f, -1, -2), context);
        bwe.X(l, i3, null);
        l.setTextSize(1, 14.0f);
        dd8.p(null, null, 2131752568, new Object[]{nth.k(i, j)}, l);
        l.setGravity(17);
        j2.addView(l, g2i.k(32.0f, 0.0f, 32.0f, 18.0f, -1, -2));
        k61 k61Var = new k61(null, context, true);
        k61Var.i(rf6.M0(2131752569, null), false, true);
        j2.addView(k61Var, g2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
        g.Q = j2;
        k61Var.setOnClickListener(new zi(i, k61Var, g, j));
        g.D();
        g.show();
    }

    public static bf j(Context context, wue wueVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
        String M0 = rf6.M0(2131754196, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.X = M0;
        int i = ave.F5;
        alertDialog$Builder.l(2131624136, 72, ave.v0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(rf6.M0(2131746832, null), new oi(context, (byte) 1));
        alertDialog$Builder.g(rf6.M0(2131751695, null), null);
        return bfVar;
    }

    public static void j0(String str, e eVar) {
        String G;
        if (str != null && str.startsWith("FLOOD_WAIT") && eVar != null && eVar.getParentActivity() != null) {
            int intValue = Utilities.A(str).intValue();
            if (intValue < 60) {
                G = rf6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = rf6.G(intValue / 60, "Minutes", new Object[0]);
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
            String M0 = rf6.M0(2131689472, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.a0("FloodWaitTime", null, 2131750604, G);
            alertDialog$Builder.j(rf6.M0(2131747363, null), null);
            eVar.showDialog(bfVar, true, null);
        }
    }

    public static void k(Context context, wue wueVar, qk qkVar) {
        int v0;
        int v02;
        int v03;
        int v04;
        int v05;
        if (context == null) {
            return;
        }
        int i = ave.d5;
        if (wueVar != null) {
            v0 = wueVar.f(i);
            v02 = wueVar.f(ave.b5);
            wueVar.f(ave.sj);
            wueVar.f(ave.wj);
            wueVar.f(ave.y8);
            wueVar.f(ave.A8);
            wueVar.f(ave.c6);
            v03 = wueVar.f(ave.Bi);
            v04 = wueVar.f(ave.xi);
            v05 = wueVar.f(ave.zi);
        } else {
            v0 = ave.v0(null, i, false);
            v02 = ave.v0(null, ave.b5, false);
            ave.v0(null, ave.sj, false);
            ave.v0(null, ave.wj, false);
            ave.v0(null, ave.y8, false);
            ave.v0(null, ave.A8, false);
            ave.v0(null, ave.c6, false);
            v03 = ave.v0(null, ave.Bi, false);
            v04 = ave.v0(null, ave.xi, false);
            v05 = ave.v0(null, ave.zi, false);
        }
        int i2 = v04;
        int i3 = v05;
        int i4 = v02;
        int i5 = v03;
        jt2 jt2Var = new jt2(context, wueVar);
        Object obj = jt2Var.b;
        ((sy0) obj).x0 = false;
        int[] iArr = {0, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        ck ckVar = new ck(context, wueVar, iArr);
        ckVar.setMinValue(0);
        ckVar.setMaxValue(16);
        ckVar.setTextColor(v0);
        ckVar.setValue(0);
        ckVar.setFormatter(new ki(iArr, (byte) 0));
        dk dkVar = new dk(context, ckVar, (byte) 0);
        dkVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        dkVar.addView(frameLayout, g2i.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(rf6.M0(2131753831, null));
        textView.setTextColor(v0);
        os2.t(textView, 1, 20.0f);
        frameLayout.addView(textView, g2i.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 9));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        dkVar.addView(linearLayout, g2i.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        ek ekVar = new ek(context, true, true, false, (byte) 0);
        linearLayout.addView(ckVar, g2i.l(1.0f, 0, 270));
        ekVar.setPadding(0, 0, 0, 0);
        ekVar.setGravity(17);
        ekVar.setTextColor(i5);
        ekVar.setTextSize(pm.M(14.0f));
        ekVar.setTypeface(pm.o());
        int M = pm.M(8.0f);
        ekVar.setBackgroundDrawable(ave.h0(M, M, M, M, i2, i3, i3));
        dkVar.addView(ekVar, g2i.t(-1, 48, 83, 16, 15, 16, 16));
        ekVar.setText(rf6.M0(2131751357, null));
        ckVar.setOnValueChangedListener(new l0(ekVar, (byte) 17));
        ekVar.setOnClickListener(new vh(iArr, ckVar, qkVar, jt2Var, (byte) 1));
        sy0 sy0Var = (sy0) obj;
        sy0Var.Q = dkVar;
        sy0Var.show();
        sy0Var.o0(i4);
        sy0Var.E(i4);
    }

    public static void k0(Context context, wue wueVar, int i, fwc fwcVar, long j, Runnable runnable) {
        TLObject f2 = gg7.w1(i).f2(j);
        LinearLayout j2 = dd8.j(context, 1);
        j2.addView(new bd(context, fwcVar, f2), g2i.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(context);
        bwe.X(textView, ave.d5, wueVar);
        textView.setTextSize(1, 16.0f);
        dd8.p(null, null, 2131749265, new Object[]{nth.G(null, null, f2)}, textView);
        j2.addView(textView, g2i.t(-1, -2, 48, 24, 0, 24, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
        alertDialog$Builder.n(j2);
        alertDialog$Builder.j(rf6.M0(2131749266, null), new eg(runnable, (byte) 2));
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        alertDialog$Builder.o();
    }

    public static jt2 l(Context context, String str, String str2, elb elbVar, yjf yjfVar, Runnable runnable, boolean z, boolean z2, wue wueVar) {
        int i;
        int i2;
        if (context == null) {
            return null;
        }
        jt2 jt2Var = new jt2(context, wueVar);
        Object obj = jt2Var.b;
        ((sy0) obj).x0 = false;
        vv7 vv7Var = new vv7(context, wueVar);
        vv7Var.setTextOffset(pm.M(10.0f));
        vv7Var.setItemCount(5);
        vv7 vv7Var2 = new vv7(context, wueVar);
        vv7Var2.setItemCount(5);
        vv7Var2.setTextOffset(-pm.M(10.0f));
        vv7 vv7Var3 = new vv7(context, wueVar);
        vv7Var3.setItemCount(5);
        vv7Var3.setTextOffset(-pm.M(24.0f));
        vj vjVar = new vj(context, vv7Var, vv7Var2, vv7Var3, (byte) 0);
        vjVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        vjVar.addView(frameLayout, g2i.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(str);
        of4.x(textView, ave.d5, wueVar, 1, 20.0f);
        frameLayout.addView(textView, g2i.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        vjVar.addView(linearLayout, g2i.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar = Calendar.getInstance();
        int i3 = calendar.get(1) - 149;
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i4 = calendar.get(5);
        int i5 = calendar.get(2);
        int i6 = calendar.get(1);
        int i7 = i6 + 1;
        yf yfVar = new yf(vv7Var3, i7, vv7Var, vv7Var2, i6, i5, i4);
        System.currentTimeMillis();
        ac acVar = new ac(context, (byte) 6);
        linearLayout.addView(vv7Var, g2i.l(0.25f, 0, 270));
        vv7Var.setMinValue(1);
        vv7Var.setMaxValue(31);
        vv7Var.setWrapSelectorWheel(false);
        vv7Var.setFormatter(new aa3((byte) 17));
        l0 l0Var = new l0(yfVar, (byte) 11);
        vv7Var.setOnScrollListener(l0Var);
        vv7Var2.setMinValue(0);
        vv7Var2.setMaxValue(11);
        vv7Var2.setWrapSelectorWheel(false);
        linearLayout.addView(vv7Var2, g2i.l(0.5f, 0, 270));
        vv7Var2.setFormatter(new aa3((byte) 18));
        vv7Var2.setOnScrollListener(l0Var);
        vv7Var3.setMinValue(i3);
        vv7Var3.setMaxValue(i7);
        vv7Var3.setWrapSelectorWheel(false);
        vv7Var3.setFormatter(new zf(i7, (byte) 0));
        linearLayout.addView(vv7Var3, g2i.l(0.25f, 0, 270));
        vv7Var3.setOnScrollListener(l0Var);
        if (elbVar != null) {
            vv7Var.setValue(elbVar.day);
            vv7Var2.setValue(elbVar.month - 1);
            if ((elbVar.flags & 1) != 0) {
                vv7Var3.setValue(elbVar.year);
            } else {
                vv7Var3.setValue(i7);
            }
        } else {
            vv7Var.setValue(calendar.get(5));
            vv7Var2.setValue(calendar.get(2));
            vv7Var3.setValue(i7);
        }
        yfVar.run();
        if (runnable != null) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            aa6 aa6Var = new aa6(context, null);
            aa6Var.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
            aa6Var.setTextSize(1, 13.0f);
            bwe.X(aa6Var, ave.k5, wueVar);
            bwe.G(aa6Var, ave.Rc, wueVar);
            aa6Var.setGravity(17);
            frameLayout2.addView(aa6Var, g2i.e(-2, -2, 17));
            vjVar.addView(frameLayout2, g2i.o(-1, -2));
            int i8 = zhf.w0;
            ze zeVar = new ze(i8, aa6Var, (byte) 1);
            zeVar.run();
            ws7.f(i8).h(frameLayout2, ws7.m0, new af2(zeVar, (byte) 2));
            uv2.r(i8).D(false);
        }
        if (z) {
            k61 k61Var = new k61(wueVar, context, false);
            k61Var.i(rf6.M0(2131751593, null), false, true);
            k61Var.setOnClickListener(new ag(vv7Var3, i7, yfVar, (byte) 0));
            vjVar.addView(k61Var, g2i.t(-1, 48, 83, 16, 15, 16, 4));
        }
        acVar.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
        acVar.setGravity(17);
        bwe.X(acVar, ave.Bi, wueVar);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(pm.o());
        acVar.setText(str2);
        int M = pm.M(24.0f);
        int i9 = ave.xi;
        int u0 = ave.u0(i9, wueVar);
        int i10 = ave.zi;
        int u02 = ave.u0(i10, wueVar);
        rq9 h0 = ave.h0(M, M, M, M, u0, u02, u02);
        xve M2 = bwe.M(i9);
        xve M3 = bwe.M(i10);
        acVar.setBackground(h0);
        bwe.j(acVar, h0, M2, M3, wueVar);
        u8i.b(acVar, 0.02f, 1.2f);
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
        vjVar.addView(acVar, g2i.t(-1, 48, 83, 16, i, 16, i2));
        acVar.setOnClickListener(new bg(vv7Var, vv7Var2, vv7Var3, i7, jt2Var, yjfVar));
        if (z2) {
            k61 k61Var2 = new k61(wueVar, context, false);
            k61Var2.i(rf6.M0(2131753669, null), false, true);
            k61Var2.f();
            k61Var2.setOnClickListener(new s(jt2Var, yjfVar, (byte) 13));
            vjVar.addView(k61Var2, g2i.t(-1, 48, 83, 16, 4, 16, 16));
        }
        ((sy0) obj).Q = vjVar;
        return jt2Var;
    }

    public static void l0(Context context, wue wueVar, String str, boolean z, final rjf rjfVar) {
        int i;
        if (!pm.G1(context)) {
            return;
        }
        final bf[] bfVarArr = new bf[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
        String M0 = rf6.M0(2131747311, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextSize(1, 14.0f);
        int i2 = ave.d5;
        bwe.X(textView, i2, wueVar);
        textView.setGravity(17);
        textView.setMaxLines(5);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(pm.M(14.0f), pm.M(12.0f), pm.M(14.0f), pm.M(12.0f));
        ShapeDrawable Z = ave.Z(pm.M(22.0f), ave.q1(0.06f, ave.u0(i2, wueVar)));
        xve K = bwe.K(0.06f, i2);
        textView.setBackground(Z);
        bwe.j(textView, Z, K, null, wueVar);
        final bh2 bh2Var = new bh2(1, wueVar, context);
        bh2Var.setMultiline(true);
        bh2Var.getTextView().getLayoutParams().width = -1;
        bh2Var.getTextView().setSingleLine(false);
        bh2Var.getTextView().setMaxLines(3);
        bh2Var.getTextView().setTextSize(1, 16.0f);
        if (z) {
            i = 2131752820;
        } else {
            i = 2131752819;
        }
        bh2Var.e(rf6.M0(i, null), "", false, false, false);
        bh2Var.setOnClickListener(new dj(bh2Var, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(textView, g2i.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
        linearLayout.addView(bh2Var, g2i.t(-1, -2, 3, 8, 6, 8, 4));
        alertDialog$Builder.n(linearLayout);
        bfVar.a = Math.min(pm.M(320.0f), (pm.q.x * 85) / 100);
        alertDialog$Builder.j(rf6.M0(2131747349, null), new te() {
            @Override
            public final void q(bf bfVar2, int i3) {
                byte b = r4;
                bf[] bfVarArr2 = bfVarArr;
                bh2 bh2Var2 = bh2Var;
                rjf rjfVar2 = rjfVar;
                switch (b) {
                    case 0:
                        rjfVar2.a(Boolean.TRUE, Boolean.valueOf(bh2Var2.b()));
                        bf bfVar3 = bfVarArr2[0];
                        if (bfVar3 != null) {
                            bfVar3.dismiss();
                            return;
                        }
                        return;
                    default:
                        rjfVar2.a(Boolean.FALSE, Boolean.valueOf(bh2Var2.b()));
                        bf bfVar4 = bfVarArr2[0];
                        if (bfVar4 != null) {
                            bfVar4.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        alertDialog$Builder.g(rf6.M0(2131752532, null), new te() {
            @Override
            public final void q(bf bfVar2, int i3) {
                byte b = r4;
                bf[] bfVarArr2 = bfVarArr;
                bh2 bh2Var2 = bh2Var;
                rjf rjfVar2 = rjfVar;
                switch (b) {
                    case 0:
                        rjfVar2.a(Boolean.TRUE, Boolean.valueOf(bh2Var2.b()));
                        bf bfVar3 = bfVarArr2[0];
                        if (bfVar3 != null) {
                            bfVar3.dismiss();
                            return;
                        }
                        return;
                    default:
                        rjfVar2.a(Boolean.FALSE, Boolean.valueOf(bh2Var2.b()));
                        bf bfVar4 = bfVarArr2[0];
                        if (bfVar4 != null) {
                            bfVar4.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        bfVarArr[0] = alertDialog$Builder.o();
    }

    public static void m(e eVar, s8d s8dVar, Runnable runnable, Runnable runnable2) {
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
        kk kkVar = new kk(context, null, (byte) 0);
        ws7.i(kkVar);
        bwe.X(kkVar, ave.d5, null);
        bwe.G(kkVar, ave.Rc, null);
        kkVar.setTextSize(1, 16.0f);
        if (rf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        kkVar.setGravity(i | 48);
        FrameLayout frameLayout = new FrameLayout(context);
        bf bfVar = alertDialog$Builder.a;
        bfVar.K = (byte) 6;
        alertDialog$Builder.n(frameLayout);
        nd0 nd0Var = new nd0((wue) null);
        nd0Var.s(pm.M(18.0f));
        wf0 wf0Var = new wf0(context);
        wf0Var.setRoundRadius(pm.M(20.0f));
        if (rf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(wf0Var, g2i.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        kpa kpaVar = new kpa(context);
        bwe.W(kpaVar, ave.y8, null);
        kpaVar.setTextSize(20);
        kpaVar.setTypeface(pm.o());
        if (rf6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        kpaVar.setGravity(i3 | 16);
        kpaVar.setEllipsizeByGradient(true);
        kpaVar.l(s8dVar.first_name, false);
        if (s8dVar.scam) {
            kpaVar.i(ave.d1);
        } else if (s8dVar.fake) {
            kpaVar.i(ave.e1);
        } else if (s8dVar.verified) {
            Drawable e = c50.e(context, 2131232831);
            int i11 = ave.t9;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            bwe.x(kpaVar, e, i11, null, mode);
            Drawable e2 = c50.e(context, 2131232832);
            bwe.x(kpaVar, e2, ave.u9, null, mode);
            kpaVar.i(new in2(e, e2));
        }
        TextView textView = new TextView(context);
        bwe.X(textView, ave.g5, null);
        qp8.x(textView, 1, 14.0f, 1, 1);
        textView.setSingleLine(true);
        if (rf6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        textView.setGravity(i4 | 16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new dg(s8dVar, eVar, alertDialog$Builder, (byte) 0));
        SpannableString valueOf = SpannableString.valueOf(rf6.M0(2131747936, null).concat("  "));
        fn2 fn2Var = new fn2(2131230879, 0);
        fn2Var.n = 1;
        fn2Var.c(pm.M(10.0f));
        valueOf.setSpan(fn2Var, valueOf.length() - 1, valueOf.length(), 33);
        textView.setText(valueOf);
        boolean z = rf6.a0;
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
        frameLayout.addView(kpaVar, g2i.d(-1, -2.0f, i12, f, 0.0f, i7, 0.0f));
        boolean z2 = rf6.a0;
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
        frameLayout.addView(textView, g2i.d(-1, -2.0f, i14, f2, 24.0f, i13, 0.0f));
        if (rf6.a0) {
            i10 = 5;
        } else {
            i10 = 3;
        }
        frameLayout.addView(kkVar, g2i.d(-2, -2.0f, i10 | 48, 24.0f, 57.0f, 24.0f, 1.0f));
        if (iif.B(s8dVar)) {
            nd0Var.p = 0.8f;
            nd0Var.f(12);
            r5 = 0;
            wf0Var.n(null, null, nd0Var, s8dVar);
        } else {
            r5 = 0;
            nd0Var.p = 1.0f;
            eVar.getCurrentAccount();
            nd0Var.p(s8dVar);
            wf0Var.g(s8dVar, nd0Var);
        }
        alertDialog$Builder.j(rf6.M0(2131744333, r5), new eg(runnable, (byte) 0));
        alertDialog$Builder.g(rf6.M0(2131752532, r5), r5);
        eVar.showDialog(bfVar, false, new fg(runnable2, (byte) 0));
        kkVar.setText(pm.S2(rf6.M0(2131752839, r5), -1, 0, new gg(bfVar, context, (byte) 0), r5));
    }

    public static void m0(Context context, String str, boolean z, boolean z2, boolean z3, boolean z4, long j, t11 t11Var, tcd tcdVar, wue wueVar) {
        String scheme;
        boolean z5;
        boolean z6;
        if (!pm.G1(context)) {
            return;
        }
        if (str == null) {
            scheme = null;
        } else {
            scheme = Uri.parse(str).getScheme();
        }
        if (!j4h.h(str) && z3 && !"mailto".equalsIgnoreCase(scheme)) {
            String d = j4h.d(str, z);
            ef2 ef2Var = new ef2(context, str, j, z2, t11Var);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
            String M0 = rf6.M0(2131747311, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            TextView textView = new TextView(context);
            textView.setText(d);
            textView.setTextSize(1, 14.0f);
            int i = ave.d5;
            bwe.X(textView, i, wueVar);
            textView.setGravity(17);
            textView.setMaxLines(5);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(pm.M(14.0f), pm.M(12.0f), pm.M(14.0f), pm.M(12.0f));
            ShapeDrawable Z = ave.Z(pm.M(22.0f), ave.q1(0.06f, ave.u0(i, wueVar)));
            xve K = bwe.K(0.06f, i);
            textView.setBackground(Z);
            bwe.j(textView, Z, K, null, wueVar);
            LinearLayout j2 = dd8.j(context, 1);
            j2.addView(textView, g2i.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
            int i2 = e7g.f;
            if (tcdVar != null && (tcdVar.site_name != null || tcdVar.title != null || tcdVar.description != null || tcdVar.photo != null || tcdVar.document != null)) {
                e7g e7gVar = new e7g(context, wueVar);
                e7gVar.setWebPage(tcdVar);
                j2.addView(e7gVar, g2i.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
            }
            alertDialog$Builder.n(j2);
            bfVar.a = Math.min(pm.M(320.0f), (pm.q.x * 85) / 100);
            alertDialog$Builder.j(rf6.M0(2131747349, null), new l0(ef2Var, (byte) 18));
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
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
        j4h.t(context, parse, z5, z2, z6, t11Var, null, false, true, false, false);
    }

    public static void n(org.telegram.ui.ActionBar.e r30, java.util.concurrent.atomic.AtomicBoolean r31, defpackage.s8d r32, java.lang.Runnable r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sk.n(org.telegram.ui.ActionBar.e, java.util.concurrent.atomic.AtomicBoolean, s8d, java.lang.Runnable):void");
    }

    public static void n0(e eVar, String str, boolean z, boolean z2) {
        o0(eVar, str, z, true, z2, false, null, null, null);
    }

    public static jt2 o(Activity activity, pi7 pi7Var, wue wueVar) {
        if (activity == null) {
            return null;
        }
        jt2 jt2Var = new jt2(activity, wueVar);
        Object obj = jt2Var.b;
        ((sy0) obj).x0 = false;
        vv7 vv7Var = new vv7(activity, wueVar);
        vv7Var.setTextOffset(pm.M(10.0f));
        vv7Var.setItemCount(5);
        vv7 vv7Var2 = new vv7(activity, wueVar);
        vv7Var2.setItemCount(5);
        vv7Var2.setTextOffset(-pm.M(10.0f));
        vv7 vv7Var3 = new vv7(activity, wueVar);
        vv7Var3.setItemCount(5);
        vv7Var3.setTextOffset(-pm.M(24.0f));
        vj vjVar = new vj(activity, vv7Var, vv7Var2, vv7Var3, (byte) 1);
        vjVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        vjVar.addView(frameLayout, g2i.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(activity);
        textView.setText(rf6.M0(2131752055, null));
        of4.x(textView, ave.d5, wueVar, 1, 20.0f);
        frameLayout.addView(textView, g2i.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 10));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        vjVar.addView(linearLayout, g2i.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        System.currentTimeMillis();
        ac acVar = new ac(activity, (byte) 11);
        linearLayout.addView(vv7Var, g2i.l(0.25f, 0, 270));
        vv7Var.setMinValue(1);
        vv7Var.setMaxValue(31);
        vv7Var.setWrapSelectorWheel(false);
        vv7Var.setFormatter(new uh((byte) 12));
        kh khVar = new kh(vv7Var, vv7Var2, vv7Var3, (byte) 2);
        vv7Var.setOnValueChangedListener(khVar);
        vv7Var2.setMinValue(0);
        vv7Var2.setMaxValue(11);
        vv7Var2.setWrapSelectorWheel(false);
        linearLayout.addView(vv7Var2, g2i.l(0.5f, 0, 270));
        vv7Var2.setFormatter(new uh((byte) 13));
        vv7Var2.setOnValueChangedListener(khVar);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(1375315200000L);
        int i = calendar.get(1);
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i2 = calendar.get(1);
        vv7Var3.setMinValue(i);
        vv7Var3.setMaxValue(i2);
        vv7Var3.setWrapSelectorWheel(false);
        vv7Var3.setFormatter(new uh((byte) 14));
        linearLayout.addView(vv7Var3, g2i.l(0.25f, 0, 270));
        vv7Var3.setOnValueChangedListener(khVar);
        vv7Var.setValue(31);
        vv7Var2.setValue(12);
        vv7Var3.setValue(i2);
        b(vv7Var, vv7Var2, vv7Var3);
        acVar.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
        acVar.setGravity(17);
        bwe.X(acVar, ave.Bi, wueVar);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(pm.o());
        acVar.setText(rf6.M0(2131748707, null));
        int M = pm.M(8.0f);
        int i3 = ave.xi;
        int u0 = ave.u0(i3, wueVar);
        int i4 = ave.zi;
        int u02 = ave.u0(i4, wueVar);
        rq9 h0 = ave.h0(M, M, M, M, u0, u02, u02);
        xve M2 = bwe.M(i3);
        xve M3 = bwe.M(i4);
        acVar.setBackground(h0);
        bwe.j(acVar, h0, M2, M3, wueVar);
        vjVar.addView(acVar, g2i.t(-1, 48, 83, 16, 15, 16, 16));
        acVar.setOnClickListener(new qh(vv7Var, vv7Var2, vv7Var3, calendar, pi7Var, jt2Var, (byte) 2));
        ((sy0) obj).Q = vjVar;
        return jt2Var;
    }

    public static void o0(e eVar, String str, boolean z, boolean z2, boolean z3, boolean z4, t11 t11Var, tcd tcdVar, wue wueVar) {
        long j;
        if (eVar != null && eVar.getParentActivity() != null) {
            if (eVar instanceof wu1) {
                j = ((wu1) eVar).E8;
            } else {
                j = 0;
            }
            m0(eVar.getParentActivity(), str, z, z2, z3, z4, j, t11Var, tcdVar, wueVar);
        }
    }

    public static void p(e eVar, s8d s8dVar, boolean z) {
        String M0;
        String a0;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        if (eVar.getParentActivity() != null && s8dVar != null && !iif.z(s8dVar) && zhf.h(eVar.getCurrentAccount()).e() != s8dVar.id) {
            eVar.getCurrentAccount();
            Activity parentActivity = eVar.getParentActivity();
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            if (z) {
                M0 = rf6.M0(2131743022, null);
                a0 = rf6.a0("VideoCallAlert", null, 2131743023, iif.r(s8dVar));
            } else {
                M0 = rf6.M0(2131752574, null);
                a0 = rf6.a0("CallAlert", null, 2131752575, iif.r(s8dVar));
            }
            int i6 = 3;
            ac acVar = new ac(parentActivity, (byte) 3);
            ws7.i(acVar);
            bwe.X(acVar, ave.d5, null);
            acVar.setTextSize(1, 16.0f);
            if (rf6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            acVar.setGravity(i | 48);
            acVar.setText(pm.X2(a0));
            nd0 nd0Var = new nd0((wue) null);
            nd0Var.s(pm.M(12.0f));
            nd0Var.p = 1.0f;
            eVar.getCurrentAccount();
            nd0Var.p(s8dVar);
            wf0 wf0Var = new wf0(parentActivity);
            wf0Var.setRoundRadius(pm.M(20.0f));
            wf0Var.g(s8dVar, nd0Var);
            if (rf6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            frameLayout.addView(wf0Var, g2i.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
            TextView textView = new TextView(parentActivity);
            of4.x(textView, ave.y8, null, 1, 20.0f);
            textView.setLines(1);
            textView.setMaxLines(1);
            textView.setSingleLine(true);
            if (rf6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView.setGravity(i3 | 16);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setText(M0);
            boolean z2 = rf6.a0;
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
            frameLayout.addView(textView, g2i.d(-1, -2.0f, i7, f, 11.0f, i8, 0.0f));
            if (rf6.a0) {
                i6 = 5;
            }
            frameLayout.addView(acVar, g2i.d(-2, -2.0f, i6 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
            alertDialog$Builder.n(frameLayout);
            alertDialog$Builder.j(rf6.M0(2131752577, null), new li(eVar, s8dVar, z, (byte) 0));
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
            eVar.showDialog(alertDialog$Builder.a);
        }
    }

    public static void p0(Activity activity, int i, Runnable runnable, boolean z, wue wueVar) {
        boolean z2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i2 = gg7.w1(i).l3;
        if ((i2 & 1) != 0) {
            c50.t(null, 2131748292, arrayList, 0, arrayList2);
        }
        if ((i2 & 2) != 0) {
            c50.t(null, 2131748294, arrayList, 1, arrayList2);
        }
        if ((i2 & 4) != 0) {
            c50.t(null, 2131748290, arrayList, 3, arrayList2);
        }
        arrayList.add(rf6.M0(2131748293, null));
        arrayList2.add(2);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, activity);
        alertDialog$Builder.a.V = rf6.M0(2131748291, null);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            i79 i79Var = new i79(activity, wueVar);
            i79Var.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
            i79Var.setTag(Integer.valueOf(i3));
            a(i79Var, ave.a7, ave.y5, null);
            CharSequence charSequence = (CharSequence) arrayList.get(i3);
            if (oia.j0 == ((Integer) arrayList2.get(i3)).intValue()) {
                z2 = true;
            } else {
                z2 = false;
            }
            i79Var.b(charSequence, z2);
            int i4 = ave.c6;
            rq9 d0 = ave.d0(ave.v0(null, i4, false), 2, -1);
            xve M = bwe.M(i4);
            i79Var.setBackground(d0);
            bwe.j(i79Var, d0, null, M, null);
            linearLayout.addView(i79Var);
            i79Var.setOnClickListener(new b0(arrayList2, runnable, alertDialog$Builder, (byte) 2));
        }
        if (!z) {
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        }
        bf o = alertDialog$Builder.o();
        if (z) {
            o.setCanceledOnTouchOutside(false);
        }
    }

    public static void q(org.telegram.ui.ActionBar.e r31, int r32, defpackage.s8d r33, defpackage.iqb r34, boolean r35, defpackage.ni7 r36, defpackage.wue r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sk.q(org.telegram.ui.ActionBar.e, int, s8d, iqb, boolean, ni7, wue):void");
    }

    public static void q0(int i, wue wueVar, e eVar) {
        if (i != 0 && eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, eVar.getParentActivity());
            String M0 = rf6.M0(2131743329, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            if (i == 1) {
                bfVar.X = rf6.M0(2131751010, null);
            } else if (i == 2) {
                bfVar.X = rf6.M0(2131751022, null);
            } else if (i == 3) {
                bfVar.X = rf6.M0(2131751016, null);
            } else if (i == 4) {
                bfVar.X = rf6.M0(2131751009, null);
            } else if (i == 5) {
                bfVar.X = rf6.M0(2131751021, null);
            } else if (i == 6) {
                bfVar.X = rf6.M0(2131751015, null);
            } else if (i == 7) {
                bfVar.X = rf6.M0(2131751013, null);
            } else if (i == 8) {
                bfVar.X = rf6.M0(2131751014, null);
            } else if (i == 9) {
                bfVar.X = rf6.M0(2131751005, null);
            } else if (i == 10) {
                bfVar.X = rf6.M0(2131751017, null);
            } else if (i == 11) {
                bfVar.X = rf6.M0(2131751006, null);
            } else if (i == 12) {
                bfVar.X = rf6.M0(2131751018, null);
            } else if (i == 13) {
                bfVar.X = rf6.M0(2131751003, null);
            } else if (i == 14) {
                bfVar.X = rf6.M0(2131751004, null);
            } else if (i == 15) {
                bfVar.X = rf6.M0(2131751011, null);
            } else if (i == 16) {
                bfVar.X = rf6.M0(2131751012, null);
            } else if (i == 17) {
                bfVar.X = rf6.M0(2131751023, null);
            } else if (i == 18) {
                bfVar.X = rf6.M0(2131751024, null);
            } else if (i == 19) {
                bfVar.X = rf6.M0(2131751019, null);
            } else if (i == 20) {
                bfVar.X = rf6.M0(2131751020, null);
            } else if (i == 21) {
                bfVar.X = rf6.M0(2131751007, null);
            } else if (i == 22) {
                bfVar.X = rf6.M0(2131751008, null);
            }
            alertDialog$Builder.j(rf6.M0(2131747363, null), null);
            eVar.showDialog(bfVar, true, null);
        }
    }

    public static void r(e eVar, boolean z, iqb iqbVar, s8d s8dVar, boolean z2, boolean z3, boolean z4, boolean z5, ni7 ni7Var) {
        wue wueVar;
        if (eVar != null) {
            wueVar = eVar.getResourceProvider();
        } else {
            wueVar = null;
        }
        s(eVar, z, false, iqbVar, s8dVar, z2, z3, z4, z5, ni7Var, wueVar);
    }

    public static bf r0(e eVar, String str, String str2, wue wueVar) {
        if (eVar == null) {
            eVar = LaunchActivity.T();
        }
        if (str2 != null && eVar != null && eVar.getParentActivity() != null) {
            bf bfVar = L(eVar.getParentActivity(), str, str2, null, null, wueVar).a;
            eVar.showDialog(bfVar);
            return bfVar;
        }
        return null;
    }

    public static void s(final org.telegram.ui.ActionBar.e r44, final boolean r45, final boolean r46, final defpackage.iqb r47, final defpackage.s8d r48, final boolean r49, final boolean r50, boolean r51, final boolean r52, final defpackage.ni7 r53, final defpackage.wue r54) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sk.s(org.telegram.ui.ActionBar.e, boolean, boolean, iqb, s8d, boolean, boolean, boolean, boolean, ni7, wue):void");
    }

    public static bf s0(e eVar, String str, CharSequence charSequence, String str2, boolean z, Runnable runnable) {
        TextView textView;
        bf M = M(eVar.getContext(), eVar.getResourceProvider(), str, charSequence, str2, runnable);
        eVar.showDialog(M);
        if (z && (textView = (TextView) M.d(-1)) != null) {
            bwe.X(textView, ave.k7, null);
        }
        return M;
    }

    public static bf t(Activity activity, final long j, final long j2, final int i, final Runnable runnable, wue wueVar) {
        int i2;
        boolean z;
        SharedPreferences sharedPreferences = gg7.w1(zhf.w0).c4;
        final String r = vu7.r(j, j2, false);
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i3 != 0) {
            if (sharedPreferences.contains("color_" + r)) {
                i2 = zo6.i("color_", r, sharedPreferences, -16776961);
            } else if (nth.y(j)) {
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
        LinearLayout n = of4.n(activity, 1);
        String[] strArr = {rf6.M0(2131751935, null), rf6.M0(2131751940, null), rf6.M0(2131751929, null), rf6.M0(2131751941, null), rf6.M0(2131751942, null), rf6.M0(2131751943, null), rf6.M0(2131751931, null), rf6.M0(2131751936, null), rf6.M0(2131751930, null)};
        final int[] iArr = {i2};
        for (int i4 = 0; i4 < 9; i4++) {
            i79 i79Var = new i79(activity, wueVar);
            i79Var.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
            i79Var.setTag(Integer.valueOf(i4));
            int i5 = xre.e[i4];
            i79Var.a(i5, i5);
            String str = strArr[i4];
            if (i2 == xre.f[i4]) {
                z = true;
            } else {
                z = false;
            }
            i79Var.b(str, z);
            n.addView(i79Var);
            i79Var.setOnClickListener(new gh(n, iArr));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, activity);
        String M0 = rf6.M0(2131748625, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        alertDialog$Builder.n(n);
        alertDialog$Builder.j(rf6.M0(2131745073, null), new te() {
            @Override
            public final void q(bf bfVar2, int i6) {
                SharedPreferences.Editor edit = gg7.w1(zhf.w0).c4.edit();
                long j3 = j;
                int i7 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                int[] iArr2 = iArr;
                if (i7 != 0) {
                    edit.putInt(c50.i("color_", r), iArr2[0]);
                    vu7.o(zhf.w0).f(j3, j2);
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
                    vu7.o(zhf.w0).g(i8);
                }
                edit.commit();
                runnable.run();
            }
        });
        alertDialog$Builder.h(rf6.M0(2131748624, null), new eh(j, i, runnable, (byte) 1));
        if (i3 != 0) {
            alertDialog$Builder.g(rf6.M0(2131751523, null), new n(r, runnable, (byte) 2));
        }
        return bfVar;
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
        String M0 = rf6.M0(2131751711, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.a0("ContactNotRegistered", null, 2131751712, uv2.m(0, str, str2));
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        alertDialog$Builder.j(rf6.M0(2131748816, null), new pg((byte) 0, str3, eVar));
        eVar.showDialog(bfVar);
    }

    public static bf u0(Context context, String str, boolean z) {
        if (context == null || str == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = rf6.M0(2131689472, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = str;
        alertDialog$Builder.j(rf6.M0(2131747363, null), null);
        if (z) {
            alertDialog$Builder.g(rf6.M0(2131743234, null), new oi(context, (byte) 0));
        }
        return alertDialog$Builder.o();
    }

    public static AlertDialog$Builder v(Activity activity, final pi7 pi7Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        int i = ave.F5;
        alertDialog$Builder.l(2131624138, 72, ave.v0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.a.X = pm.X2(rf6.M0(2131751697, null));
        alertDialog$Builder.j(rf6.M0(2131751696, null), new te() {
            @Override
            public final void q(bf bfVar, int i2) {
                byte b = r2;
                pi7 pi7Var2 = pi7Var;
                switch (b) {
                    case 0:
                        pi7Var2.a(1);
                        return;
                    default:
                        pi7Var2.a(0);
                        return;
                }
            }
        });
        alertDialog$Builder.g(rf6.M0(2131751695, null), new te() {
            @Override
            public final void q(bf bfVar, int i2) {
                byte b = r2;
                pi7 pi7Var2 = pi7Var;
                switch (b) {
                    case 0:
                        pi7Var2.a(1);
                        return;
                    default:
                        pi7Var2.a(0);
                        return;
                }
            }
        });
        return alertDialog$Builder;
    }

    public static void v0(vv7 vv7Var, vv7 vv7Var2, vv7 vv7Var3) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(2, vv7Var2.getValue());
        calendar.set(1, vv7Var3.getValue());
        vv7Var.setMinValue(1);
        vv7Var.setMaxValue(calendar.getActualMaximum(5));
    }

    public static AlertDialog$Builder w(Context context, int i, int i2, int i3, int i4, int i5, int i6, String str, final boolean z, ug ugVar) {
        if (context == null) {
            return null;
        }
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        final vv7 vv7Var = new vv7(context, null);
        final vv7 vv7Var2 = new vv7(context, null);
        final vv7 vv7Var3 = new vv7(context, null);
        linearLayout.addView(vv7Var2, g2i.l(0.3f, 0, -2));
        vv7Var2.setOnScrollListener(new sv7() {
            @Override
            public final void c(int i7) {
                byte b = r5;
                vv7 vv7Var4 = vv7Var3;
                vv7 vv7Var5 = vv7Var;
                vv7 vv7Var6 = vv7Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i7 == 0) {
                            sk.d(vv7Var6, vv7Var5, vv7Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i7 == 0) {
                            sk.d(vv7Var6, vv7Var5, vv7Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i7 == 0) {
                            sk.d(vv7Var6, vv7Var5, vv7Var4);
                            return;
                        }
                        return;
                }
            }
        });
        vv7Var.setMinValue(0);
        vv7Var.setMaxValue(11);
        linearLayout.addView(vv7Var, g2i.l(0.3f, 0, -2));
        vv7Var.setFormatter(new aa3((byte) 23));
        vv7Var.setOnValueChangedListener(new kh(vv7Var2, vv7Var, vv7Var3, (byte) 0));
        vv7Var.setOnScrollListener(new sv7() {
            @Override
            public final void c(int i7) {
                byte b = r5;
                vv7 vv7Var4 = vv7Var3;
                vv7 vv7Var5 = vv7Var;
                vv7 vv7Var6 = vv7Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i7 == 0) {
                            sk.d(vv7Var6, vv7Var5, vv7Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i7 == 0) {
                            sk.d(vv7Var6, vv7Var5, vv7Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i7 == 0) {
                            sk.d(vv7Var6, vv7Var5, vv7Var4);
                            return;
                        }
                        return;
                }
            }
        });
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i7 = calendar.get(1);
        vv7Var3.setMinValue(i + i7);
        vv7Var3.setMaxValue(i2 + i7);
        vv7Var3.setValue(i7 + i3);
        linearLayout.addView(vv7Var3, g2i.l(0.4f, 0, -2));
        vv7Var3.setOnValueChangedListener(new kh(vv7Var2, vv7Var, vv7Var3, (byte) 1));
        vv7Var3.setOnScrollListener(new sv7() {
            @Override
            public final void c(int i72) {
                byte b = r5;
                vv7 vv7Var4 = vv7Var3;
                vv7 vv7Var5 = vv7Var;
                vv7 vv7Var6 = vv7Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i72 == 0) {
                            sk.d(vv7Var6, vv7Var5, vv7Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i72 == 0) {
                            sk.d(vv7Var6, vv7Var5, vv7Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i72 == 0) {
                            sk.d(vv7Var6, vv7Var5, vv7Var4);
                            return;
                        }
                        return;
                }
            }
        });
        v0(vv7Var2, vv7Var, vv7Var3);
        if (z) {
            d(vv7Var2, vv7Var, vv7Var3);
        }
        if (i4 != -1) {
            vv7Var2.setValue(i4);
            vv7Var.setValue(i5);
            vv7Var3.setValue(i6);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        alertDialog$Builder.a.V = str;
        alertDialog$Builder.n(linearLayout);
        alertDialog$Builder.j(rf6.M0(2131745073, null), new lh(z, vv7Var2, vv7Var, vv7Var3, ugVar));
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        return alertDialog$Builder;
    }

    public static void x(Context context, String str, String str2, long j, qk qkVar) {
        Object obj;
        int i;
        if (context == null) {
            return;
        }
        int v0 = ave.v0(null, ave.d5, false);
        int v02 = ave.v0(null, ave.b5, false);
        ave.v0(null, ave.sj, false);
        ave.v0(null, ave.wj, false);
        ave.v0(null, ave.y8, false);
        ave.v0(null, ave.A8, false);
        ave.v0(null, ave.c6, false);
        int v03 = ave.v0(null, ave.Bi, false);
        int v04 = ave.v0(null, ave.xi, false);
        int v05 = ave.v0(null, ave.zi, false);
        jt2 jt2Var = new jt2(context, (wue) null);
        Object obj2 = jt2Var.b;
        ((sy0) obj2).x0 = false;
        vv7 vv7Var = new vv7(context, null);
        vv7Var.setTextColor(v0);
        vv7Var.setTextOffset(pm.M(10.0f));
        vv7Var.setItemCount(5);
        vv7 vv7Var2 = new vv7(context, null);
        vv7Var2.setItemCount(5);
        vv7Var2.setTextColor(v0);
        vv7Var2.setTextOffset(-pm.M(10.0f));
        vv7 vv7Var3 = new vv7(context, null);
        vv7Var3.setItemCount(5);
        vv7Var3.setTextColor(v0);
        vv7Var3.setTextOffset(-pm.M(34.0f));
        nj njVar = new nj(context, vv7Var, vv7Var2, vv7Var3, (byte) 2);
        njVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        njVar.addView(frameLayout, g2i.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextColor(v0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        frameLayout.addView(textView, g2i.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 4));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        njVar.addView(linearLayout, g2i.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar = Calendar.getInstance();
        ac acVar = new ac(context, (byte) 5);
        linearLayout.addView(vv7Var, g2i.l(0.5f, 0, 270));
        vv7Var.setMinValue(0);
        vv7Var.setMaxValue(365);
        vv7Var.setWrapSelectorWheel(false);
        vv7Var.setFormatter(new aa3((byte) 26));
        cg cgVar = new cg(vv7Var, vv7Var2, vv7Var3, (byte) 1);
        vv7Var.setOnValueChangedListener(cgVar);
        vv7Var2.setMinValue(0);
        vv7Var2.setMaxValue(23);
        linearLayout.addView(vv7Var2, g2i.l(0.2f, 0, 270));
        vv7Var2.setFormatter(new aa3((byte) 27));
        vv7Var2.setOnValueChangedListener(cgVar);
        vv7Var3.setMinValue(0);
        vv7Var3.setMaxValue(59);
        vv7Var3.setValue(0);
        vv7Var3.setFormatter(new aa3((byte) 28));
        linearLayout.addView(vv7Var3, g2i.l(0.3f, 0, 270));
        vv7Var3.setOnValueChangedListener(cgVar);
        if (j > 0 && j != 2147483646) {
            long j2 = 1000 * j;
            obj = obj2;
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(11, 0);
            i = v04;
            int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
            calendar.setTimeInMillis(j2);
            if (timeInMillis >= 0) {
                vv7Var3.setValue(calendar.get(12));
                vv7Var2.setValue(calendar.get(11));
                vv7Var.setValue(timeInMillis);
            }
        } else {
            obj = obj2;
            i = v04;
        }
        g(null, null, 0L, 0L, 0, vv7Var, vv7Var2, vv7Var3);
        acVar.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
        acVar.setGravity(17);
        acVar.setTextColor(v03);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(pm.o());
        int M = pm.M(8.0f);
        acVar.setBackgroundDrawable(ave.h0(M, M, M, M, i, v05, v05));
        acVar.setText(str2);
        njVar.addView(acVar, g2i.t(-1, 48, 83, 16, 15, 16, 16));
        acVar.setOnClickListener(new qh(vv7Var, vv7Var2, vv7Var3, calendar, qkVar, jt2Var, (byte) 0));
        sy0 sy0Var = (sy0) obj;
        sy0Var.Q = njVar;
        sy0Var.show();
        sy0Var.o0(v02);
        sy0Var.E(v02);
    }

    public static void y(final org.telegram.ui.ActionBar.e r51, final defpackage.s8d r52, final defpackage.iqb r53, final org.telegram.tgnet.TLRPC.EncryptedChat r54, final defpackage.lqb r55, final long r56, final defpackage.z77 r58, final android.util.SparseArray[] r59, final defpackage.u77 r60, final int r61, final int r62, org.telegram.tgnet.TLRPC.ChannelParticipant[] r63, final java.lang.Runnable r64, final defpackage.om1 r65, final defpackage.wue r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sk.y(org.telegram.ui.ActionBar.e, s8d, iqb, org.telegram.tgnet.TLRPC$EncryptedChat, lqb, long, z77, android.util.SparseArray[], u77, int, int, org.telegram.tgnet.TLRPC$ChannelParticipant[], java.lang.Runnable, om1, wue):void");
    }

    public static bf z(LaunchActivity launchActivity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
        String M0 = rf6.M0(2131748323, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.M0(2131748324, null);
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        alertDialog$Builder.j(rf6.M0(2131748326, null), new jf(launchActivity, (byte) 1));
        return bfVar;
    }
}
