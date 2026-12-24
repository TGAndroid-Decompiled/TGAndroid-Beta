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
import org.telegram.tlgen.TLMethod_channels_createChannel;
import org.telegram.tlgen.TLMethod_channels_inviteToChannel;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public abstract class el {
    public static final Pattern a = Pattern.compile("^([a-zA-Z][a-zA-Z0-9+\\-.]*://)?([a-zA-Z0-9\\-]+\\.)+[a-zA-Z]{2,}(:\\d+)?(/[^\\s]*)?$");

    public static ef A(Activity activity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        SpannableStringBuilder W2 = cn.W2(xo6.M0(2131746866, null));
        ef efVar = alertDialog$Builder.a;
        efVar.X = W2;
        int i = l8c.F5;
        alertDialog$Builder.l(2131624140, 72, l8c.v0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(xo6.M0(2131746862, null), new kg(activity, (byte) 0));
        alertDialog$Builder.g(xo6.M0(2131751695, null), null);
        return efVar;
    }

    public static ef B(Activity activity, boolean z, TLRPC.User user, xs7 xs7Var, h8c h8cVar) {
        int i;
        int i2;
        int v0;
        boolean z2;
        int[] iArr = new int[1];
        String[] strArr = {xo6.M0(2131745170, null), xo6.M0(2131745169, null), xo6.M0(2131745168, null), xo6.M0(2131745167, null)};
        LinearLayout m = rl4.m(activity, 1);
        m.setPadding(0, 0, 0, cn.M(4.0f));
        TextView textView = new TextView(activity);
        if (z) {
            textView.setText(xo6.M0(2131748480, null));
        } else if (user != null) {
            textView.setText(xo6.a0(null, null, 2131748477, uwc.k(user, true)));
        } else {
            textView.setText(xo6.M0(2131748478, null));
        }
        n9c.X(textView, l8c.d5, h8cVar);
        textView.setTextSize(1, 16.0f);
        int i3 = 3;
        if (xo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        if (xo6.a0) {
            i3 = 5;
        }
        int i4 = i3 | 48;
        if (z) {
            i2 = 4;
        } else {
            i2 = 0;
        }
        m.addView(textView, mgf.t(-2, -2, i4, 24, i2, 24, 8));
        for (int i5 = 0; i5 < 4; i5++) {
            dk9 dk9Var = new dk9(activity, h8cVar);
            dk9Var.d = (byte) 42;
            dk9Var.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
            dk9Var.setTag(Integer.valueOf(i5));
            a(dk9Var, l8c.a7, l8c.y5, h8cVar);
            String str = strArr[i5];
            if (iArr[0] == i5) {
                z2 = true;
            } else {
                z2 = false;
            }
            dk9Var.b(str, z2);
            m.addView(dk9Var);
            dk9Var.setOnClickListener(new ih(iArr, m));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, activity);
        ef efVar = alertDialog$Builder.a;
        if (z) {
            efVar.V = xo6.M0(2131748479, null);
        } else {
            int i6 = l8c.F5;
            if (h8cVar != null) {
                v0 = h8cVar.f(i6);
            } else {
                v0 = l8c.v0(null, i6, false);
            }
            efVar.f0 = new nxa(activity, 0);
            efVar.g0 = v0;
            efVar.h0 = -1;
            if (h8cVar == null) {
                alertDialog$Builder.m(i6, null);
            }
        }
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(xo6.M0(2131745012, null), new n(iArr, xs7Var, (byte) 7));
        alertDialog$Builder.h(xo6.M0(2131752532, null), null);
        return efVar;
    }

    public static i01 C(final long j, final long j2, final h8c h8cVar, final e eVar) {
        if (eVar.getParentActivity() == null) {
            return null;
        }
        i01 j3 = j19.j(eVar.getParentActivity(), false, 1, h8cVar);
        j3.R = xo6.M0(2131747486, null);
        j3.S = true;
        CharSequence[] charSequenceArr = {xo6.a0("MuteFor", null, 2131747943, xo6.G(1, "Hours", new Object[0])), xo6.a0("MuteFor", null, 2131747943, xo6.G(8, "Hours", new Object[0])), xo6.a0("MuteFor", null, 2131747943, xo6.G(2, "Days", new Object[0])), xo6.M0(2131747944, null)};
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
                h58.n(hwc.w0).T(j, i2, j2);
                e eVar2 = eVar;
                if (d61.a(eVar2)) {
                    d61.z(eVar2, i2, 0, h8cVar).j();
                }
            }
        };
        j3.O = charSequenceArr;
        j3.N = onClickListener;
        return j3;
    }

    public static void D(Context context, h8c h8cVar, cl clVar) {
        int v0;
        int v02;
        int v03;
        int v04;
        int v05;
        if (context == null) {
            return;
        }
        int i = l8c.d5;
        if (h8cVar != null) {
            v0 = h8cVar.f(i);
            v02 = h8cVar.f(l8c.b5);
            h8cVar.f(l8c.sj);
            h8cVar.f(l8c.wj);
            h8cVar.f(l8c.y8);
            h8cVar.f(l8c.A8);
            h8cVar.f(l8c.c6);
            v03 = h8cVar.f(l8c.Bi);
            v04 = h8cVar.f(l8c.xi);
            v05 = h8cVar.f(l8c.zi);
        } else {
            v0 = l8c.v0(null, i, false);
            v02 = l8c.v0(null, l8c.b5, false);
            l8c.v0(null, l8c.sj, false);
            l8c.v0(null, l8c.wj, false);
            l8c.v0(null, l8c.y8, false);
            l8c.v0(null, l8c.A8, false);
            l8c.v0(null, l8c.c6, false);
            v03 = l8c.v0(null, l8c.Bi, false);
            v04 = l8c.v0(null, l8c.xi, false);
            v05 = l8c.v0(null, l8c.zi, false);
        }
        int i2 = v04;
        int i3 = v05;
        fxd fxdVar = new fxd(context, h8cVar);
        Object obj = fxdVar.b;
        ((i01) obj).x0 = false;
        int[] iArr = {30, 60, 120, 180, 480, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        rk rkVar = new rk(context, h8cVar, iArr);
        rkVar.setMinValue(0);
        rkVar.setMaxValue(20);
        rkVar.setTextColor(v0);
        rkVar.setValue(0);
        rkVar.setFormatter(new ki(iArr, (byte) 1));
        mk mkVar = new mk(context, rkVar, (byte) 1);
        mkVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        mkVar.addView(frameLayout, mgf.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(xo6.M0(2131747941, null));
        textView.setTextColor(v0);
        ax2.t(textView, 1, 20.0f);
        frameLayout.addView(textView, mgf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 13));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        mkVar.addView(linearLayout, mgf.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        ac acVar = new ac(context, (byte) 6);
        linearLayout.addView(rkVar, mgf.l(1.0f, 0, 270));
        rkVar.setOnValueChangedListener(new wh((byte) 19));
        acVar.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
        acVar.setGravity(17);
        acVar.setTextColor(v03);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(cn.o());
        int M = cn.M(8.0f);
        acVar.setBackgroundDrawable(l8c.h0(M, M, M, M, i2, i3, i3));
        acVar.setText(xo6.M0(2131753820, null));
        mkVar.addView(acVar, mgf.t(-1, 48, 83, 16, 15, 16, 16));
        acVar.setOnClickListener(new xh(iArr, rkVar, clVar, fxdVar, (byte) 2));
        i01 i01Var = (i01) obj;
        i01Var.Q = mkVar;
        i01Var.show();
        i01Var.o0(v02);
        i01Var.F(v02);
    }

    public static AlertDialog$Builder E(Context context, String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        ef efVar = alertDialog$Builder.a;
        efVar.V = str;
        HashMap hashMap = new HashMap();
        int i = l8c.F5;
        hashMap.put("info1", Integer.valueOf(l8c.v0(null, i, false)));
        hashMap.put("info2", Integer.valueOf(l8c.v0(null, i, false)));
        alertDialog$Builder.l(2131624128, 52, l8c.v0(null, i, false), hashMap);
        alertDialog$Builder.m(i, null);
        efVar.a0 = true;
        alertDialog$Builder.j(xo6.M0(2131751964, null), null);
        efVar.X = str2;
        return alertDialog$Builder;
    }

    public static ef F(Activity activity, long j, final long j2, int i, final Runnable runnable, h8c h8cVar) {
        int i2;
        int i3;
        char c;
        CharSequence[] charSequenceArr;
        boolean z;
        final long j3 = j;
        final int i4 = i;
        final SharedPreferences sharedPreferences = pq7.v1(hwc.w0).c4;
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
            charSequenceArr = new String[]{xo6.M0(2131747442, null), xo6.M0(2131747444, null), xo6.M0(2131747443, null), xo6.M0(2131747445, null), xo6.M0(2131747441, null)};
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
                charSequenceArr2[0] = xo6.M0(2131747444, null);
                charSequenceArr2[1] = xo6.M0(2131747443, null);
                charSequenceArr2[c] = xo6.M0(2131747445, null);
                charSequenceArr2[3] = xo6.M0(2131747441, null);
                charSequenceArr = charSequenceArr2;
            }
            c = 2;
            CharSequence[] charSequenceArr22 = new String[4];
            charSequenceArr22[0] = xo6.M0(2131747444, null);
            charSequenceArr22[1] = xo6.M0(2131747443, null);
            charSequenceArr22[c] = xo6.M0(2131747445, null);
            charSequenceArr22[3] = xo6.M0(2131747441, null);
            charSequenceArr = charSequenceArr22;
        }
        LinearLayout m = rl4.m(activity, i2);
        int i7 = i3;
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, h8cVar, activity);
        int i8 = i7;
        while (i8 < charSequenceArr.length) {
            dk9 dk9Var = new dk9(activity, h8cVar);
            dk9Var.setPadding(cn.M(4.0f), i7, cn.M(4.0f), i7);
            dk9Var.setTag(Integer.valueOf(i8));
            a(dk9Var, l8c.a7, l8c.y5, h8cVar);
            CharSequence charSequence = charSequenceArr[i8];
            if (iArr[i7] == i8) {
                z = 1;
            } else {
                z = i7;
            }
            dk9Var.b(charSequence, z);
            m.addView(dk9Var);
            dk9Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    int i9;
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    int i10 = 0;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = pq7.v1(hwc.w0).c4.edit();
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
                        h58.n(hwc.w0).f(j4, j2);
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
                        h58.n(hwc.w0).g(i13);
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
        String M0 = xo6.M0(2131747468, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(xo6.M0(2131752532, null), null);
        return efVar;
    }

    public static void G(int i, long j, cb3 cb3Var, Context context, TLRPC.Photo photo) {
        if (context != null) {
            ii iiVar = new ii(i, j, cb3Var, context, photo);
            i01 i01Var = new i01(1, (h8c) cb3Var, context, true);
            i01Var.E();
            i01Var.R = xo6.M0(2131745771, null);
            i01Var.S = true;
            ji jiVar = new ji(new int[]{0, 6, 1, 2, 3, 4, 5, 100}, context, cb3Var, iiVar, (byte) 0);
            i01Var.O = new CharSequence[]{xo6.M0(2131745780, null), xo6.M0(2131745786, null), xo6.M0(2131745779, null), xo6.M0(2131745788, null), xo6.M0(2131745785, null), xo6.M0(2131745783, null), xo6.M0(2131745782, null), xo6.M0(2131745784, null)};
            i01Var.P = new int[]{2131232110, 2131232350, 2131232353, 2131232083, 2131232349, 2131232352, 2131232354, 2131232351};
            i01Var.N = jiVar;
            i01Var.show();
        }
    }

    public static fxd H(final Context context, final long j, long j2, int i, boolean z, final cl clVar, Runnable runnable, bl blVar, h8c h8cVar) {
        ?? r22;
        Context context2;
        ViewGroup viewGroup;
        Object obj;
        long j3;
        FrameLayout frameLayout;
        char c;
        vj vjVar;
        ViewGroup viewGroup2;
        boolean[] zArr;
        t7 t7Var;
        Calendar calendar;
        int[] iArr;
        String[] strArr;
        om7 om7Var;
        int[] iArr2;
        final yj yjVar;
        t7 t7Var2;
        int i2;
        View view;
        int i3;
        String[] strArr2;
        vj9 vj9Var;
        om7 om7Var2;
        ?? r4;
        int i4;
        final i01 i01Var;
        TLRPC.User a2;
        TLRPC.UserStatus userStatus;
        boolean z2;
        if (context == null) {
            return null;
        }
        final int[] iArr3 = {i};
        long e = hwc.h(hwc.w0).e();
        final fxd fxdVar = new fxd(context, h8cVar);
        Object obj2 = fxdVar.b;
        ((i01) obj2).x0 = false;
        final h68 h68Var = new h68(context, h8cVar);
        int i5 = blVar.a;
        int i6 = blVar.c;
        int i7 = blVar.b;
        h68Var.setTextColor(i5);
        h68Var.setTextOffset(cn.M(10.0f));
        h68Var.setItemCount(5);
        final ?? h68Var2 = new h68(context, h8cVar);
        h68Var2.setWrapSelectorWheel(true);
        h68Var2.setAllItemsCount(24);
        h68Var2.setItemCount(5);
        h68Var2.setTextColor(i5);
        h68Var2.setTextOffset(-cn.M(10.0f));
        final ?? h68Var3 = new h68(context, h8cVar);
        h68Var3.setWrapSelectorWheel(true);
        h68Var3.setAllItemsCount(60);
        h68Var3.setItemCount(5);
        h68Var3.setTextColor(i5);
        h68Var3.setTextOffset(-cn.M(34.0f));
        ViewGroup frameLayout2 = new FrameLayout(context);
        vj vjVar2 = new vj(context, h68Var, h68Var2, h68Var3, (byte) 1);
        vjVar2.setClipToPadding(false);
        vjVar2.setClipChildren(false);
        vjVar2.setOrientation(1);
        frameLayout2.addView(vjVar2, mgf.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout2.addView(frameLayout3, mgf.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
        ViewGroup frameLayout4 = new FrameLayout(context);
        vjVar2.addView(frameLayout4, mgf.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        if (j == e) {
            r22 = 0;
            textView.setText(xo6.M0(2131745067, null));
        } else {
            r22 = 0;
            textView.setText(xo6.M0(2131745418, null));
        }
        textView.setTextColor(i5);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        frameLayout4.addView(textView, mgf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 12));
        boolean[] zArr2 = new boolean[1];
        zArr2[r22] = true;
        if (!km3.D(j) || j == e || (a2 = pq7.v1(hwc.w0).a2(Long.valueOf(j))) == null || a2.bot || (userStatus = a2.status) == null || userStatus.expires <= 0) {
            context2 = context;
            viewGroup = frameLayout2;
            obj = obj2;
            j3 = e;
            frameLayout = frameLayout3;
            c = 2;
            vjVar = vjVar2;
            viewGroup2 = frameLayout4;
            zArr = zArr2;
            t7Var = null;
        } else {
            String k = uwc.k(a2, true);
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
            vjVar = vjVar2;
            c = 2;
            zArr = zArr2;
            j3 = e;
            ViewGroup viewGroup3 = frameLayout4;
            t7Var = new t7(context, null, 0, blVar.a, false, h8cVar);
            context2 = context;
            t7Var.setLongClickEnabled(z2);
            t7Var.setSubMenuOpenSide(2);
            t7Var.setIcon(2131231253);
            t7Var.setBackground(l8c.d0(i6, 1, -1));
            viewGroup3.addView(t7Var, mgf.d(40, 40.0f, 53, 0.0f, 8.0f, 5.0f, 0.0f));
            t7Var.g(1, xo6.a0(null, null, 2131745409, str));
            t7Var.setContentDescription(xo6.M0(2131754834, null));
            viewGroup2 = viewGroup3;
        }
        if (t7Var != null) {
            t7Var.setOnClickListener(new s(t7Var, blVar, (byte) 13));
            t7Var.setDelegate(new eg(clVar, zArr, fxdVar, (byte) 0));
        }
        ?? imageView = new ImageView(context2);
        vj9 vj9Var2 = new vj9(2131624129, cn.M(24.0f), cn.M(24.0f), true, null);
        vj9Var2.F(true);
        vj9Var2.h = true;
        vj9Var2.start();
        vj9Var2.I(40);
        vj9Var2.L(40);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAnimation(vj9Var2);
        imageView.setColorFilter(new PorterDuffColorFilter(i5, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(l8c.d0(i6, 1, -1));
        viewGroup2.addView(imageView, mgf.d(40, 40.0f, 53, 0.0f, 8.0f, (t7Var != null ? 42 : 0) + 8, 0.0f));
        ?? linearLayout = new LinearLayout(context2);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        vjVar.addView(linearLayout, mgf.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar2 = Calendar.getInstance();
        char c2 = c;
        final ac acVar = new ac(context2, (byte) 1);
        linearLayout.addView(h68Var, mgf.l(0.5f, 0, 270));
        h68Var.setMinValue(0);
        h68Var.setMaxValue(365);
        h68Var.setWrapSelectorWheel(false);
        h68Var.setFormatter(new te3((byte) 19));
        Object obj3 = obj;
        final boolean[] zArr3 = zArr;
        final long j4 = j3;
        f68 f68Var = new f68() {
            @Override
            public final void g(h68 h68Var4, int i8) {
                int i9;
                if (j4 == j) {
                    i9 = 1;
                } else {
                    i9 = 0;
                }
                el.g(ac.this, null, 0L, 0L, i9, h68Var, h68Var2, h68Var3);
            }
        };
        h68Var.setOnValueChangedListener(f68Var);
        h68Var2.setMinValue(0);
        h68Var2.setMaxValue(23);
        t7 t7Var3 = t7Var;
        linearLayout.addView(h68Var2, mgf.l(0.2f, 0, 270));
        h68Var2.setFormatter(new te3((byte) 21));
        h68Var2.setOnValueChangedListener(f68Var);
        h68Var3.setMinValue(0);
        h68Var3.setMaxValue(59);
        h68Var3.setValue(0);
        h68Var3.setFormatter(new te3((byte) 22));
        linearLayout.addView(h68Var3, mgf.l(0.3f, 0, 270));
        h68Var3.setOnValueChangedListener(f68Var);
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
                h68Var3.setValue(calendar.get(12));
                h68Var2.setValue(calendar.get(11));
                h68Var.setValue(timeInMillis);
            }
        }
        final boolean[] zArr4 = {true};
        g(acVar, null, 0L, 0L, j4 == j ? 1 : 0, h68Var, h68Var2, h68Var3);
        if (ConnectionsManager.getInstance(hwc.w0).isTestBackend()) {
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
            strArr[0] = xo6.M0(2131748136, null);
            strArr[1] = "Every minute";
            strArr[c2] = "Every 5 minutes";
            strArr[3] = xo6.M0(2131748138, null);
            strArr[4] = xo6.M0(2131748135, null);
            strArr[5] = xo6.M0(2131748139, null);
            strArr[6] = xo6.M0(2131748137, null);
            strArr[7] = xo6.M0(2131748141, null);
            strArr[8] = xo6.M0(2131748140, null);
            strArr[9] = xo6.M0(2131748134, null);
            om7Var = null;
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
            om7Var = null;
            strArr[0] = xo6.M0(2131748136, null);
            strArr[1] = xo6.M0(2131748138, null);
            strArr[c2] = xo6.M0(2131748135, null);
            strArr[3] = xo6.M0(2131748139, null);
            strArr[4] = xo6.M0(2131748137, null);
            strArr[5] = xo6.M0(2131748141, null);
            strArr[6] = xo6.M0(2131748140, null);
            strArr[7] = xo6.M0(2131748134, null);
        }
        String[] strArr3 = strArr;
        if (z) {
            iArr2 = iArr;
            yjVar = h68Var2;
            t7Var2 = t7Var3;
            i2 = i7;
            view = imageView;
            i3 = 0;
            strArr2 = strArr3;
            vj9Var = vj9Var2;
            om7Var2 = om7Var;
            r4 = om7Var2;
        } else {
            ?? frameLayout5 = new FrameLayout(context2);
            i2 = i7;
            int s = l8c.s(i2, l8c.q1(0.075f, i5));
            int[] iArr4 = iArr;
            int q1 = l8c.q1(0.1f, i5);
            ?? textView2 = new TextView(context2);
            strArr2 = strArr3;
            textView2.setTextSize(1, 13.0f);
            textView2.setTextColor(i5);
            textView2.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
            int M = cn.M(14.0f);
            int s2 = l8c.s(s, q1);
            textView2.setBackground(l8c.h0(M, M, M, M, s, s2, s2));
            textView2.setGravity(17);
            yjVar = h68Var2;
            i3 = 0;
            t7Var2 = t7Var3;
            view = imageView;
            vj9Var = vj9Var2;
            om7Var2 = new om7(iArr4, iArr3, strArr2, textView2, (byte) 6);
            iArr2 = iArr4;
            om7Var2.run();
            frameLayout5.addView(textView2, mgf.d(-2, 28.0f, 1, 32.0f, 4.0f, 32.0f, 5.0f));
            vjVar.addView(frameLayout5, mgf.o(-1, -2));
            om7Var = textView2;
            r4 = frameLayout5;
        }
        acVar.setPadding(cn.M(34.0f), i3, cn.M(34.0f), i3);
        acVar.setGravity(17);
        acVar.setTextColor(blVar.g);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(cn.o());
        int i8 = blVar.h;
        float[] fArr = new float[1];
        fArr[i3] = 24.0f;
        acVar.setBackground(d8c.e(i8, fArr));
        vjVar.addView(acVar, mgf.t(-1, 48, 83, 16, 15, 16, 16));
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
                h68 h68Var4 = h68Var;
                yj yjVar2 = yjVar;
                zj zjVar = h68Var3;
                boolean g = el.g(null, null, 0L, 0L, i10, h68Var4, yjVar2, zjVar);
                long currentTimeMillis = System.currentTimeMillis();
                Calendar calendar4 = calendar3;
                calendar4.setTimeInMillis(currentTimeMillis);
                calendar4.add(6, h68Var4.getValue());
                calendar4.set(11, yjVar2.getValue());
                calendar4.set(12, zjVar.getValue());
                if (g) {
                    calendar4.set(13, 0);
                    calendar4.set(14, 0);
                }
                boolean z3 = zArr3[0];
                clVar.B((int) (calendar4.getTimeInMillis() / 1000), iArr3[0], z3);
                ((i01) fxdVar.b).z0.run();
            }
        });
        i01 i01Var2 = (i01) obj3;
        i01Var2.Q = viewGroup;
        i01Var2.show();
        i01Var2.setOnDismissListener(new rh(runnable, zArr4));
        i01Var2.o0(i9);
        i01Var2.F(i9);
        if (om7Var != null) {
            i4 = 1;
            i01Var = i01Var2;
            om7Var.setOnClickListener(new ti(frameLayout, h8cVar, i01Var2, (FrameLayout) r4, iArr2, strArr2, iArr3, om7Var2));
        } else {
            i4 = 1;
            i01Var = i01Var2;
        }
        final ws5[] ws5VarArr = new ws5[i4];
        final t7 t7Var4 = t7Var2;
        final vj9 vj9Var3 = vj9Var;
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
                vj9 vj9Var4 = vj9Var3;
                int i15 = vj9Var4.e0;
                if (!z3) {
                    if (i15 >= 40) {
                        vj9Var4.I(0);
                    }
                    vj9Var4.L(40);
                    vj9Var4.start();
                } else {
                    if (i15 < 40) {
                        vj9Var4.I(40);
                    }
                    vj9Var4.L(80);
                    vj9Var4.start();
                }
                ws5[] ws5VarArr2 = ws5VarArr;
                ws5 ws5Var = ws5VarArr2[0];
                if (ws5Var != null) {
                    ws5Var.f(true);
                    ws5VarArr2[0] = null;
                }
                pq7 v1 = pq7.v1(hwc.w0);
                long j6 = j;
                TLRPC.User a22 = v1.a2(Long.valueOf(j6));
                TLRPC.Chat N0 = pq7.v1(hwc.w0).N0(Long.valueOf(-j6));
                ws5 ws5Var2 = new ws5(context, 3);
                ws5VarArr2[0] = ws5Var2;
                ws5Var2.t();
                ws5Var2.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
                ws5Var2.s(20.0f);
                ws5Var2.u(cn.M(12.0f), cn.M(4.0f), l8c.q1(0.25f, -16777216));
                if (hh2.V(N0)) {
                    if (zArr5[0]) {
                        i14 = 2131745413;
                    } else {
                        i14 = 2131745417;
                    }
                    M0 = xo6.M0(i14, null);
                } else if (N0 == null && a22 != null) {
                    if (j6 == j4) {
                        if (zArr5[0]) {
                            i12 = 2131745410;
                        } else {
                            i12 = 2131745414;
                        }
                        M0 = xo6.M0(i12, null);
                    } else {
                        if (zArr5[0]) {
                            i11 = 2131745412;
                        } else {
                            i11 = 2131745416;
                        }
                        M0 = xo6.a0(null, null, i11, uwc.l(a22));
                    }
                } else {
                    if (zArr5[0]) {
                        i10 = 2131745411;
                    } else {
                        i10 = 2131745415;
                    }
                    M0 = xo6.M0(i10, null);
                }
                ws5Var2.v(M0);
                ws5Var2.d = 5000L;
                if (t7Var4 != null) {
                    i13 = 42;
                } else {
                    i13 = -8;
                }
                ws5Var2.p(1.0f, -(i13 + 20));
                ws5Var2.u0 = new pi(ws5Var2, (byte) 0);
                i01 i01Var3 = i01Var;
                i01Var3.b.setClipToPadding(false);
                i01Var3.b.setClipChildren(false);
                i01Var3.b.addView(ws5Var2, mgf.d(-1, 200.0f, 48, 0.0f, -194.0f, 0.0f, 0.0f));
                ws5Var2.y();
            }
        });
        return fxdVar;
    }

    public static fxd I(Context context, long j, cl clVar, h8c h8cVar) {
        return H(context, j, -1L, 0, false, clVar, null, new bl(h8cVar), h8cVar);
    }

    public static void J(Context context, long j, cl clVar) {
        H(context, j, -1L, 0, false, clVar, null, new bl(null), null);
    }

    public static AlertDialog$Builder K(Context context, String str, String str2) {
        return L(context, str, str2, null, null, null);
    }

    public static AlertDialog$Builder L(Context context, String str, String str2, String str3, Runnable runnable, h8c h8cVar) {
        if (context == null || str2 == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
        if (str == null) {
            str = xo6.M0(2131689472, null);
        }
        ef efVar = alertDialog$Builder.a;
        efVar.V = str;
        efVar.X = str2;
        if (str3 == null) {
            alertDialog$Builder.j(xo6.M0(2131747393, null), null);
            return alertDialog$Builder;
        }
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        alertDialog$Builder.j(str3, new qf(runnable, (byte) 3));
        return alertDialog$Builder;
    }

    public static ef M(Context context, h8c h8cVar, String str, CharSequence charSequence, String str2, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
        ef efVar = alertDialog$Builder.a;
        efVar.V = str;
        efVar.X = charSequence;
        alertDialog$Builder.j(str2, new qf(runnable, (byte) 4));
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        return efVar;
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
            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), Integer.MIN_VALUE));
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

    public static void O(Context context, e eVar, String str, String str2, String str3, String str4, int i, String str5, h8c h8cVar, ct7 ct7Var) {
        View view;
        Activity X = cn.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        ef[] efVarArr = new ef[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
        ef efVar = alertDialog$Builder.a;
        efVar.V = str;
        efVar.X = str2;
        ?? editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i2 = l8c.d5;
        n9c.X(editTextBoldCursor, i2, h8cVar);
        n9c.D(editTextBoldCursor, l8c.Gi, h8cVar);
        editTextBoldCursor.setHint(str3);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setInputType(147457);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setMaxLines(10);
        editTextBoldCursor.setPadding(cn.M(16.0f), cn.M(11.0f), cn.M(16.0f), cn.M(11.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.B(l8c.k6, h8cVar);
        if (str4 != null) {
            editTextBoldCursor.setText(str4);
        }
        editTextBoldCursor.setOnEditorActionListener(new wg(editTextBoldCursor, i, ct7Var, efVarArr, view, (byte) 0));
        editTextBoldCursor.addTextChangedListener(new bk(i, editTextBoldCursor));
        ShapeDrawable Z = l8c.Z(cn.M(22.0f), l8c.q1(0.06f, l8c.u0(i2, h8cVar)));
        j9c K = n9c.K(0.06f, i2);
        editTextBoldCursor.setBackground(Z);
        n9c.j(editTextBoldCursor, Z, K, null, h8cVar);
        LinearLayout j = dg9.j(context, 1);
        j.addView((View) editTextBoldCursor, mgf.k(20.0f, 9.0f, 20.0f, 9.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(j);
        efVar.a = Math.min(cn.M(320.0f), (cn.q.x * 85) / 100);
        alertDialog$Builder.j(str5, new xg((Object) editTextBoldCursor, i, ct7Var, (byte) 0));
        alertDialog$Builder.g(xo6.M0(2131752532, null), new te3((byte) 20));
        efVarArr[0] = efVar;
        if (eVar != null) {
            cn.Y2(X, eVar.getClassGuid());
        }
        ef efVar2 = efVarArr[0];
        efVar2.n0 = false;
        efVar2.setOnDismissListener(new yg(editTextBoldCursor, eVar, X, (byte) 0));
        efVarArr[0].setOnShowListener(new zg(editTextBoldCursor, (byte) 0));
        efVarArr[0].show();
        editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
    }

    public static void P(Context context, e eVar, h8c h8cVar, ct7 ct7Var) {
        O(context, eVar, xo6.M0(2131744249, null), xo6.M0(2131744256, null), xo6.M0(2131744230, null), null, 12, xo6.M0(2131751676, null), h8cVar, ct7Var);
    }

    public static fxd Q(Context context, long j, final cl clVar, h8c h8cVar, int i) {
        int i2;
        final int i3;
        int i4;
        int i5;
        int i6;
        int v0 = l8c.v0(null, l8c.d5, false);
        int v02 = l8c.v0(null, l8c.b5, false);
        l8c.v0(null, l8c.sj, false);
        l8c.v0(null, l8c.wj, false);
        l8c.v0(null, l8c.y8, false);
        l8c.v0(null, l8c.A8, false);
        int i7 = l8c.c6;
        l8c.v0(null, i7, false);
        int v03 = l8c.v0(null, l8c.Bi, false);
        int v04 = l8c.v0(null, l8c.xi, false);
        l8c.v0(null, l8c.zi, false);
        if (context == null) {
            return null;
        }
        final fxd fxdVar = new fxd(context, h8cVar);
        Object obj = fxdVar.b;
        ((i01) obj).x0 = false;
        final h68 h68Var = new h68(context, h8cVar);
        h68Var.setTextColor(v0);
        h68Var.setTextOffset(cn.M(10.0f));
        h68Var.setItemCount(5);
        final ?? h68Var2 = new h68(context, h8cVar);
        h68Var2.setWrapSelectorWheel(true);
        h68Var2.setAllItemsCount(24);
        h68Var2.setItemCount(5);
        h68Var2.setTextColor(v0);
        h68Var2.setTextOffset(-cn.M(10.0f));
        final ?? h68Var3 = new h68(context, h8cVar);
        h68Var3.setWrapSelectorWheel(true);
        h68Var3.setAllItemsCount(60);
        h68Var3.setItemCount(5);
        h68Var3.setTextColor(v0);
        h68Var3.setTextOffset(-cn.M(34.0f));
        vj vjVar = new vj(context, h68Var, h68Var2, h68Var3, (byte) 7);
        vjVar.setOrientation(1);
        LinearLayout j2 = dg9.j(context, 1);
        vjVar.addView(j2, mgf.t(-1, -2, 51, 22, 0, 22, 4));
        TextView textView = new TextView(context);
        if (i == 1) {
            i2 = 2131743820;
        } else {
            i2 = 2131746656;
        }
        textView.setText(xo6.M0(i2, null));
        textView.setTextColor(v0);
        ax2.t(textView, 1, 20.0f);
        j2.addView(textView, mgf.t(-2, -2, 51, 0, 12, 0, 0));
        textView.setOnTouchListener(new s8((byte) 2));
        TextView textView2 = new TextView(context);
        n9c.X(textView2, l8c.t6, h8cVar);
        ax2.q(14.0f, 1, 2131746655, textView2, null);
        j2.addView(textView2, mgf.t(-2, -2, 51, 0, 2, 0, 0));
        textView2.setOnTouchListener(new s8((byte) 3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        vjVar.addView(linearLayout, mgf.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        long currentTimeMillis = System.currentTimeMillis();
        final Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i8 = calendar.get(1);
        nx2 nx2Var = pq7.v1(hwc.w0).r4.i;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        final long g = nx2Var.g(timeUnit) << 1;
        final long g2 = pq7.v1(hwc.w0).r4.j.g(timeUnit) - 86400;
        final ac acVar = new ac(context, (byte) 8);
        linearLayout.addView(h68Var, mgf.l(0.5f, 0, 270));
        h68Var.setMinValue(0);
        h68Var.setMaxValue(365);
        h68Var.setWrapSelectorWheel(false);
        h68Var.setFormatter(new vf(i8, (byte) 1));
        if (i == 1) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        f68 f68Var = new f68() {
            @Override
            public final void g(h68 h68Var4, int i9) {
                el.g(ac.this, null, g, g2, i3, h68Var, h68Var2, h68Var3);
            }
        };
        h68Var.setOnValueChangedListener(f68Var);
        h68Var2.setMinValue(0);
        h68Var2.setMaxValue(23);
        linearLayout.addView((View) h68Var2, mgf.l(0.2f, 0, 270));
        h68Var2.setFormatter(new te3((byte) 24));
        h68Var2.setOnValueChangedListener(f68Var);
        h68Var3.setMinValue(0);
        h68Var3.setMaxValue(59);
        h68Var3.setValue(0);
        h68Var3.setFormatter(new te3((byte) 25));
        linearLayout.addView((View) h68Var3, mgf.l(0.3f, 0, 270));
        h68Var3.setOnValueChangedListener(f68Var);
        if (j > 0 && j != 2147483646) {
            long j3 = 1000 * j;
            i4 = v02;
            i5 = i7;
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(11, 0);
            int timeInMillis = (int) ((j3 - calendar.getTimeInMillis()) / 86400000);
            calendar.setTimeInMillis(j3);
            if (timeInMillis >= 0) {
                h68Var3.setValue(calendar.get(12));
                h68Var2.setValue(calendar.get(11));
                h68Var.setValue(timeInMillis);
            }
        } else {
            i4 = v02;
            i5 = i7;
        }
        final boolean[] zArr = {true};
        g(acVar, null, g, g2, i3, h68Var, h68Var2, h68Var3);
        acVar.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
        acVar.setGravity(17);
        acVar.setTextColor(v03);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(cn.o());
        acVar.setBackground(d8c.e(v04, 8.0f));
        vjVar.addView(acVar, mgf.t(-1, 48, 83, 16, 15, 16, 4));
        final int i9 = i3;
        acVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                zArr[0] = false;
                long j4 = g;
                long j5 = g2;
                byte b = i9;
                h68 h68Var4 = h68Var;
                wk wkVar = h68Var2;
                xk xkVar = h68Var3;
                boolean g3 = el.g(null, null, j4, j5, b, h68Var4, wkVar, xkVar);
                long epochMilli = LocalDate.now().plusDays(h68Var4.getValue()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
                Calendar calendar2 = calendar;
                calendar2.setTimeInMillis(epochMilli);
                calendar2.set(11, wkVar.getValue());
                calendar2.set(12, xkVar.getValue());
                if (g3) {
                    calendar2.set(13, 0);
                }
                clVar.B((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                ((i01) fxdVar.b).z0.run();
            }
        });
        anf.b(acVar, 0.02f, 1.2f);
        ac acVar2 = new ac(context, (byte) 9);
        acVar2.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
        acVar2.setGravity(17);
        if (i == 1) {
            i6 = 2131748102;
        } else {
            i6 = 2131746653;
        }
        acVar2.setText(xo6.M0(i6, null));
        acVar2.setTextColor(v04);
        acVar2.setTextSize(1, 14.0f);
        int M = cn.M(8.0f);
        int i10 = l8c.X5;
        int v05 = l8c.v0(null, i10, false);
        int v06 = l8c.v0(null, i5, false);
        l4a h0 = l8c.h0(M, M, M, M, v05, v06, v06);
        j9c M2 = n9c.M(i10);
        j9c M3 = n9c.M(i5);
        acVar2.setBackground(h0);
        n9c.j(acVar2, h0, M2, M3, null);
        vjVar.addView(acVar2, mgf.t(-1, 48, 83, 16, 0, 16, 16));
        acVar2.setOnClickListener(new b0(zArr, clVar, fxdVar, (byte) 3));
        anf.b(acVar2, 0.02f, 1.2f);
        i01 i01Var = (i01) obj;
        i01Var.Q = vjVar;
        i01Var.show();
        i01Var.setOnDismissListener(new h5(zArr));
        i01Var.o0(i4);
        i01Var.F(i4);
        return fxdVar;
    }

    public static ef R(e eVar, h8c h8cVar) {
        URLSpan[] uRLSpanArr;
        if (eVar == null || eVar.getParentActivity() == null) {
            return null;
        }
        vj6 vj6Var = new vj6(eVar.getParentActivity(), eVar.getResourceProvider());
        SpannableString spannableString = new SpannableString(Html.fromHtml(xo6.M0(2131753938, null).replace("\n", "<br>")));
        for (URLSpan uRLSpan : (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class)) {
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            spannableString.setSpan(new qk(uRLSpan.getURL(), eVar), spanStart, spanEnd, 0);
        }
        vj6Var.setText(spannableString);
        vj6Var.setTextSize(1, 16.0f);
        n9c.G(vj6Var, l8c.e5, h8cVar);
        n9c.C(vj6Var, l8c.f5, h8cVar);
        vj6Var.setPadding(cn.M(23.0f), 0, cn.M(23.0f), 0);
        vj6Var.setMovementMethod(new ym((byte) 0));
        n9c.X(vj6Var, l8c.d5, h8cVar);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, eVar.getParentActivity());
        alertDialog$Builder.n(vj6Var);
        String M0 = xo6.M0(2131753939, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        alertDialog$Builder.j(xo6.M0(2131753937, null), new i6(eVar, (byte) 2));
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        return efVar;
    }

    public static AlertDialog$Builder S(Context context, TLRPC.EncryptedChat encryptedChat, h8c h8cVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
        alertDialog$Builder.a.V = xo6.M0(2131748223, null);
        h68 h68Var = new h68(context, null);
        h68Var.setMinValue(0);
        h68Var.setMaxValue(20);
        int i = encryptedChat.ttl;
        if (i > 0 && i < 16) {
            h68Var.setValue(i);
        } else if (i == 30) {
            h68Var.setValue(16);
        } else if (i == 60) {
            h68Var.setValue(17);
        } else if (i == 3600) {
            h68Var.setValue(18);
        } else if (i == 86400) {
            h68Var.setValue(19);
        } else if (i == 604800) {
            h68Var.setValue(20);
        } else if (i == 0) {
            h68Var.setValue(0);
        }
        h68Var.setFormatter(new wh((byte) 9));
        alertDialog$Builder.n(h68Var);
        alertDialog$Builder.g(xo6.M0(2131751277, null), new n(encryptedChat, h68Var, (byte) 9));
        return alertDialog$Builder;
    }

    public static void T(e eVar, int i, k8c k8cVar, j8c j8cVar) {
        j8c j8cVar2;
        int i2;
        String str;
        if (eVar.getParentActivity() == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        ?? editTextBoldCursor = new EditTextBoldCursor(parentActivity);
        String str2 = null;
        editTextBoldCursor.setBackground(null);
        n9c.F(editTextBoldCursor, l8c.o5, l8c.p5, l8c.k7, null);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
        alertDialog$Builder.a.V = xo6.M0(2131747889, null);
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        char c = '\b';
        alertDialog$Builder.j(xo6.M0(2131751676, null), new vga((byte) 8));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(parentActivity);
        if (i != 0) {
            textView.setText(cn.W2(xo6.M0(2131751037, null)));
        } else {
            textView.setText(xo6.M0(2131751038, null));
        }
        textView.setTextSize(1, 16.0f);
        textView.setPadding(cn.M(23.0f), cn.M(12.0f), cn.M(23.0f), cn.M(6.0f));
        int i3 = l8c.d5;
        n9c.X(textView, i3, null);
        linearLayout.addView(textView, mgf.o(-1, -2));
        editTextBoldCursor.setTextSize(1, 16.0f);
        n9c.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.B(l8c.A6, null);
        editTextBoldCursor.setCursorSize(cn.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, cn.M(4.0f), 0, 0);
        linearLayout.addView((View) editTextBoldCursor, mgf.t(-1, 36, 51, 24, 6, 24, 0));
        editTextBoldCursor.setOnEditorActionListener(new hj((byte) 0));
        List asList = Arrays.asList("Ancient", "Antique", "Autumn", "Baby", "Barely", "Baroque", "Blazing", "Blushing", "Bohemian", "Bubbly", "Burning", "Buttered", "Classic", "Clear", "Cool", "Cosmic", "Cotton", "Cozy", "Crystal", "Dark", "Daring", "Darling", "Dawn", "Dazzling", "Deep", "Deepest", "Delicate", "Delightful", "Divine", "Double", "Downtown", "Dreamy", "Dusky", "Dusty", "Electric", "Enchanted", "Endless", "Evening", "Fantastic", "Flirty", "Forever", "Frigid", "Frosty", "Frozen", "Gentle", "Heavenly", "Hyper", "Icy", "Infinite", "Innocent", "Instant", "Luscious", "Lunar", "Lustrous", "Magic", "Majestic", "Mambo", "Midnight", "Millenium", "Morning", "Mystic", "Natural", "Neon", "Night", "Opaque", "Paradise", "Perfect", "Perky", "Polished", "Powerful", "Rich", "Royal", "Sheer", "Simply", "Sizzling", "Solar", "Sparkling", "Splendid", "Spicy", "Spring", "Stellar", "Sugared", "Summer", "Sunny", "Super", "Sweet", "Tender", "Tenacious", "Tidal", "Toasted", "Totally", "Tranquil", "Tropical", "True", "Twilight", "Twinkling", "Ultimate", "Ultra", "Velvety", "Vibrant", "Vintage", "Virtual", "Warm", "Warmest", "Whipped", "Wild", "Winsome");
        List asList2 = Arrays.asList("Ambrosia", "Attack", "Avalanche", "Blast", "Bliss", "Blossom", "Blush", "Burst", "Butter", "Candy", "Carnival", "Charm", "Chiffon", "Cloud", "Comet", "Delight", "Dream", "Dust", "Fantasy", "Flame", "Flash", "Fire", "Freeze", "Frost", "Glade", "Glaze", "Gleam", "Glimmer", "Glitter", "Glow", "Grande", "Haze", "Highlight", "Ice", "Illusion", "Intrigue", "Jewel", "Jubilee", "Kiss", "Lights", "Lollypop", "Love", "Luster", "Madness", "Matte", "Mirage", "Mist", "Moon", "Muse", "Myth", "Nectar", "Nova", "Parfait", "Passion", "Pop", "Rain", "Reflection", "Rhapsody", "Romance", "Satin", "Sensation", "Silk", "Shine", "Shadow", "Shimmer", "Sky", "Spice", "Star", "Sugar", "Sunrise", "Sunset", "Sun", "Twist", "Unbound", "Velvet", "Vibrant", "Waters", "Wine", "Wink", "Wonder", "Zone");
        HashMap hashMap = new HashMap();
        y50.s(9306112, hashMap, "Berry", 14598550, "Brandy");
        y50.s(8391495, hashMap, "Cherry", 16744272, "Coral");
        y50.s(14372985, hashMap, "Cranberry", 14423100, "Crimson");
        y50.s(14725375, hashMap, "Mauve", 16761035, "Pink");
        y50.s(16711680, hashMap, "Red", 16711807, "Rose");
        y50.s(8406555, hashMap, "Russet", 16720896, "Scarlet");
        y50.s(15856113, hashMap, "Seashell", 16724889, "Strawberry");
        y50.s(16760576, hashMap, "Amber", 15438707, "Apricot");
        y50.s(16508850, hashMap, "Banana", 10601738, "Citrus");
        y50.s(11560192, hashMap, "Ginger", 16766720, "Gold");
        y50.s(16640272, hashMap, "Lemon", 16753920, "Orange");
        y50.s(16770484, hashMap, "Peach", 16739155, "Persimmon");
        y50.s(14996514, hashMap, "Sunflower", 15893760, "Tangerine");
        y50.s(16763004, hashMap, "Topaz", 16776960, "Yellow");
        y50.s(3688720, hashMap, "Clover", 8628829, "Cucumber");
        y50.s(5294200, hashMap, "Emerald", 11907932, "Olive");
        y50.s(65280, hashMap, "Green", 43115, "Jade");
        y50.s(2730887, hashMap, "Jungle", 12582656, "Lime");
        y50.s(776785, hashMap, "Malachite", 10026904, "Mint");
        y50.s(11394989, hashMap, "Moss", 3234721, "Azure");
        y50.s(255, hashMap, "Blue", 18347, "Cobalt");
        y50.s(5204422, hashMap, "Indigo", 96647, "Lagoon");
        y50.s(7461346, hashMap, "Aquamarine", 1182351, "Ultramarine");
        y50.s(128, hashMap, "Navy", 3101086, "Sapphire");
        y50.s(7788522, hashMap, "Sky", 32896, "Teal");
        y50.s(4251856, hashMap, "Turquoise", 10053324, "Amethyst");
        y50.s(5046581, hashMap, "Blackberry", 6373457, "Eggplant");
        y50.s(13148872, hashMap, "Lilac", 11894492, "Lavender");
        y50.s(13421823, hashMap, "Periwinkle", 8663417, "Plum");
        y50.s(6684825, hashMap, "Purple", 14204888, "Thistle");
        y50.s(14315734, hashMap, "Orchid", 2361920, "Violet");
        y50.s(4137225, hashMap, "Bronze", 3604994, "Chocolate");
        y50.s(8077056, hashMap, "Cinnamon", 3153694, "Cocoa");
        y50.s(7365973, hashMap, "Coffee", 7956873, "Rum");
        y50.s(5113350, hashMap, "Mahogany", 7875865, "Mocha");
        y50.s(12759680, hashMap, "Sand", 8924439, "Sienna");
        y50.s(7864585, hashMap, "Maple", 15787660, "Khaki");
        y50.s(12088115, hashMap, "Copper", 12144200, "Chestnut");
        y50.s(15653316, hashMap, "Almond", 16776656, "Cream");
        y50.s(12186367, hashMap, "Diamond", 11109127, "Honey");
        y50.s(16777200, hashMap, "Ivory", 15392968, "Pearl");
        y50.s(15725299, hashMap, "Porcelain", 13745832, "Vanilla");
        y50.s(16777215, hashMap, "White", 8421504, "Gray");
        y50.s(0, hashMap, "Black", 15266260, "Chrome");
        y50.s(3556687, hashMap, "Charcoal", 789277, "Ebony");
        y50.s(12632256, hashMap, "Silver", 16119285, "Smoke");
        y50.s(2499381, hashMap, "Steel", 5220413, "Apple");
        y50.s(8434628, hashMap, "Glacier", 16693933, "Melon");
        y50.s(12929932, hashMap, "Mulberry", 11126466, "Opal");
        hashMap.put(5547512, "Blue");
        if (j8cVar == null) {
            j8cVar2 = l8c.B0().i(false);
        } else {
            j8cVar2 = j8cVar;
        }
        if (j8cVar2 == null || (i2 = j8cVar2.c) == 0) {
            i2 = cn.q(l8c.q0())[0];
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
            char c2 = c;
            int i7 = ((green2 << 2) * green2) + ((((i5 + 512) * i6) * i6) >> 8) + ((((767 - i5) * blue2) * blue2) >> 8);
            if (i7 < i4) {
                str2 = (String) entry.getValue();
                i4 = i7;
            }
            c = c2;
        }
        SecureRandom secureRandom = Utilities.b;
        if (secureRandom.nextInt() % 2 == 0) {
            str = yz6.o((String) asList.get(secureRandom.nextInt(asList.size())), " ", str2, new StringBuilder());
        } else {
            str = str2 + " " + ((String) asList2.get(secureRandom.nextInt(asList2.size())));
        }
        editTextBoldCursor.setText(str);
        editTextBoldCursor.setSelection(editTextBoldCursor.length());
        zg zgVar = new zg(editTextBoldCursor, (byte) 2);
        ef efVar = alertDialog$Builder.a;
        efVar.setOnShowListener(zgVar);
        eVar.showDialog(efVar);
        editTextBoldCursor.requestFocus();
        efVar.d(-1).setOnClickListener(new ij(eVar, editTextBoldCursor, j8cVar, k8cVar, efVar, (byte) 0));
    }

    public static void U(Activity activity, String str, int i, int i2, int i3, kyc kycVar) {
        if (activity == null) {
            return;
        }
        int v0 = l8c.v0(null, l8c.d5, false);
        int v02 = l8c.v0(null, l8c.b5, false);
        l8c.v0(null, l8c.sj, false);
        l8c.v0(null, l8c.wj, false);
        l8c.v0(null, l8c.y8, false);
        l8c.v0(null, l8c.A8, false);
        l8c.v0(null, l8c.c6, false);
        l8c.v0(null, l8c.Bi, false);
        l8c.v0(null, l8c.xi, false);
        l8c.v0(null, l8c.zi, false);
        i01 j = j19.j(activity, false, 1, null);
        j.x0 = false;
        ?? h68Var = new h68(activity, null);
        vj vjVar = new vj(activity, h68Var);
        vjVar.setOrientation(0);
        vjVar.setWeightSum(1.0f);
        h68Var.setAllItemsCount(24);
        h68Var.setItemCount(5);
        h68Var.setTextColor(v0);
        h68Var.setGravity(5);
        h68Var.setTextOffset(-cn.M(12.0f));
        ?? h68Var2 = new h68(activity, null);
        h68Var2.setWrapSelectorWheel(true);
        h68Var2.setAllItemsCount(60);
        h68Var2.setItemCount(5);
        h68Var2.setTextColor(v0);
        h68Var2.setGravity(3);
        h68Var2.setTextOffset(cn.M(12.0f));
        final ei eiVar = new ei(i2, i3, (uj) h68Var, (wj) h68Var2, i, vjVar);
        vjVar.addView((View) h68Var, mgf.l(0.5f, 0, 270));
        h68Var.setFormatter(new wh((byte) 10));
        h68Var.setOnValueChangedListener(new f68() {
            @Override
            public final void g(h68 h68Var3, int i4) {
                byte b = r2;
                ei eiVar2 = eiVar;
                switch (b) {
                    case 0:
                        eiVar2.a(Boolean.TRUE);
                        return;
                    default:
                        eiVar2.a(Boolean.TRUE);
                        return;
                }
            }
        });
        vjVar.addView((View) h68Var2, mgf.l(0.5f, 0, 270));
        h68Var2.setFormatter(new wh((byte) 11));
        h68Var2.setOnValueChangedListener(new f68() {
            @Override
            public final void g(h68 h68Var3, int i4) {
                byte b = r2;
                ei eiVar2 = eiVar;
                switch (b) {
                    case 0:
                        eiVar2.a(Boolean.TRUE);
                        return;
                    default:
                        eiVar2.a(Boolean.TRUE);
                        return;
                }
            }
        });
        eiVar.a(Boolean.FALSE);
        xj xjVar = new xj(activity, h68Var, h68Var2);
        xjVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextColor(v0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        frameLayout.addView(textView, mgf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 8));
        xjVar.addView(frameLayout, mgf.t(-1, -2, 51, 22, 0, 0, 4));
        xjVar.addView(vjVar, mgf.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        f81 f81Var = new f81(null, activity, true);
        f81Var.setRoundRadius(24);
        f81Var.i(xo6.M0(2131745225, null), false, true);
        f81Var.setOnClickListener(new g5(r1, (byte) 1));
        xjVar.addView(f81Var, mgf.t(-1, 48, 0, 16, 12, 16, 12));
        j.Q = xjVar;
        j.show();
        j.setOnDismissListener(new yg(kycVar, h68Var, h68Var2, (byte) 1));
        j.o0(v02);
        j.F(v02);
        i01[] i01VarArr = {j};
    }

    public static ef V(Activity activity, final long j, final long j2, String str, final Runnable runnable, h8c h8cVar) {
        String[] strArr;
        boolean z;
        final String str2 = str;
        SharedPreferences sharedPreferences = pq7.v1(hwc.w0).c4;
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
            strArr = new String[]{xo6.M0(2131743059, null), xo6.M0(2131744919, null), xo6.M0(2131748359, null), xo6.M0(2131743058, null)};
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
            strArr = new String[]{xo6.M0(2131743058, null), xo6.M0(2131743059, null), xo6.M0(2131744919, null), xo6.M0(2131748359, null), xo6.M0(2131747383, null)};
        }
        String[] strArr2 = strArr;
        LinearLayout m = rl4.m(activity, 1);
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, activity);
        int i3 = 0;
        while (i3 < strArr2.length) {
            dk9 dk9Var = new dk9(activity, h8cVar);
            dk9Var.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
            dk9Var.setTag(Integer.valueOf(i3));
            a(dk9Var, l8c.a7, l8c.y5, h8cVar);
            String str3 = strArr2[i3];
            if (iArr[0] == i3) {
                z = z2;
            } else {
                z = false;
            }
            dk9Var.b(str3, z);
            m.addView(dk9Var);
            dk9Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = pq7.v1(hwc.w0).c4.edit();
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
                        h58.n(hwc.w0).f(j3, j2);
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
                            h58.n(hwc.w0).g(2);
                        } else if (str4.equals("vibrate_group")) {
                            h58.n(hwc.w0).g(0);
                        } else {
                            boolean equals = str4.equals("vibrate_react");
                            int i7 = hwc.w0;
                            if (equals) {
                                h58.n(i7).g(4);
                            } else {
                                h58.n(i7).g(1);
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
        String M0 = xo6.M0(2131743060, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(xo6.M0(2131752532, null), null);
        return efVar;
    }

    public static ef W(Context context, h8c h8cVar, String[] strArr, int i, String str, String str2, oy2 oy2Var) {
        h8c h8cVar2;
        boolean z;
        int i2;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            for (String str3 : strArr) {
                if (activity.checkSelfPermission(str3) != 0 && activity.shouldShowRequestPermissionRationale(str3)) {
                    h8cVar2 = h8cVar;
                    z = true;
                    break;
                }
            }
        }
        h8cVar2 = h8cVar;
        z = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar2, context);
        int i3 = l8c.F5;
        alertDialog$Builder.l(i, 72, l8c.v0(null, i3, false), null);
        alertDialog$Builder.m(i3, null);
        if (z) {
            str = str2;
        }
        SpannableStringBuilder W2 = cn.W2(str);
        ef efVar = alertDialog$Builder.a;
        efVar.X = W2;
        if (z) {
            i2 = 2131746862;
        } else {
            i2 = 2131752852;
        }
        alertDialog$Builder.j(xo6.M0(i2, null), new vh(z, context, atomicBoolean, oy2Var, (byte) 0));
        alertDialog$Builder.g(xo6.M0(2131752847, null), new n(atomicBoolean, oy2Var, (byte) 6));
        efVar.setOnDismissListener(new ch(atomicBoolean, oy2Var, (byte) 1));
        return efVar;
    }

    public static void X(int i, long j, int i2, kyc kycVar) {
        Y(i, j, i2, kycVar, 0L);
    }

    public static boolean Y(final int r24, final long r25, int r27, defpackage.kyc r28, long r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.el.Y(int, long, int, kyc, long):boolean");
    }

    public static boolean Z(int i, ArrayList arrayList, int i2, kyc kycVar) {
        h8c cb3Var;
        h8c h8cVar;
        if (arrayList.isEmpty()) {
            kycVar.a(new HashMap());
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
            long P1 = pq7.v1(i).P1(longValue);
            if (P1 <= j && longValue > j) {
                P1 = km3.j(pq7.v1(i).S2(longValue));
            }
            hashMap.put(l, Long.valueOf(P1));
            j2 += P1;
            long j3 = j;
            ygb.v(i, false).P.put(l, Integer.valueOf(i2));
            int i6 = (P1 > j3 ? 1 : (P1 == j3 ? 0 : -1));
            if (i6 > 0) {
                i5++;
            }
            if (i6 > 0 && z && pq7.v1(i).d4.getLong(j19.n(longValue, "ask_paid_message_", "_price"), j3) < P1) {
                z = false;
            }
            i3 = i5;
            j = 0;
        }
        int i7 = i3;
        long max = j2 * Math.max(1, i2);
        if (!z && max > 0) {
            Activity v0 = cn.v0();
            e T = LaunchActivity.T();
            if (!PhotoViewer.r0().W0()) {
                if (T != null) {
                    if (!T.hasShownSheet()) {
                        cb3Var = T.getResourceProvider();
                        h8cVar = cb3Var;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) cn.W2(xo6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
                        spannableStringBuilder.append((CharSequence) " ");
                        spannableStringBuilder.append((CharSequence) cn.W2(xo6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', xo6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
                        f0(v0, xo6.M0(2131748190, null), spannableStringBuilder, xo6.M0(2131748203, null), xo6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new hg(i, max, h8cVar, kycVar, v0, arrayList, hashMap), h8cVar, true);
                        return true;
                    }
                } else {
                    h8cVar = null;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    spannableStringBuilder2.append((CharSequence) cn.W2(xo6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
                    spannableStringBuilder2.append((CharSequence) " ");
                    spannableStringBuilder2.append((CharSequence) cn.W2(xo6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', xo6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
                    f0(v0, xo6.M0(2131748190, null), spannableStringBuilder2, xo6.M0(2131748203, null), xo6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new hg(i, max, h8cVar, kycVar, v0, arrayList, hashMap), h8cVar, true);
                    return true;
                }
            }
            cb3Var = new cb3();
            h8cVar = cb3Var;
            SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
            spannableStringBuilder22.append((CharSequence) cn.W2(xo6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
            spannableStringBuilder22.append((CharSequence) " ");
            spannableStringBuilder22.append((CharSequence) cn.W2(xo6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', xo6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
            f0(v0, xo6.M0(2131748190, null), spannableStringBuilder22, xo6.M0(2131748203, null), xo6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new hg(i, max, h8cVar, kycVar, v0, arrayList, hashMap), h8cVar, true);
            return true;
        }
        kycVar.a(hashMap);
        return false;
    }

    public static void a(dk9 dk9Var, int i, int i2, h8c h8cVar) {
        for (int i3 = 0; i3 < dk9Var.getChildCount(); i3++) {
            View childAt = dk9Var.getChildAt(i3);
            if (childAt instanceof RadioButton) {
                n9c.O((RadioButton) childAt, i, i2, h8cVar);
                return;
            }
        }
        dk9Var.a(l8c.u0(i, h8cVar), l8c.u0(i2, h8cVar));
    }

    public static boolean a0(int i, long j) {
        long P1 = pq7.v1(i).P1(j);
        if (P1 <= 0 && j > 0) {
            P1 = km3.j(pq7.v1(i).S2(j));
        }
        if (P1 > 0 && P1 > pq7.v1(i).d4.getLong(j19.n(j, "ask_paid_message_", "_price"), 0L)) {
            return true;
        }
        return false;
    }

    public static void b(h68 h68Var, h68 h68Var2, h68 h68Var3) {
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
        h68Var3.setMaxValue(i7);
        h68Var3.setMinValue(i4);
        int value = h68Var3.getValue();
        if (value == i7) {
            i = i8;
        } else {
            i = 11;
        }
        h68Var2.setMaxValue(i);
        if (value == i4) {
            i2 = i5;
        } else {
            i2 = 0;
        }
        h68Var2.setMinValue(i2);
        int value2 = h68Var2.getValue();
        calendar.set(1, value);
        calendar.set(2, value2);
        int actualMaximum = calendar.getActualMaximum(5);
        if (value == i7 && value2 == i8) {
            actualMaximum = Math.min(i9, actualMaximum);
        }
        h68Var.setMaxValue(actualMaximum);
        if (value == i4 && value2 == i5) {
            i3 = i6;
        }
        h68Var.setMinValue(i3);
    }

    public static void b0(dl dlVar, ef efVar, e eVar) {
        if (eVar.getParentActivity() != null) {
            cn.x1(dlVar);
            String obj = dlVar.getText().toString();
            int i = l8c.a;
            k8c k8cVar = new k8c();
            File h = a.h();
            k8cVar.b = new File(h, "theme" + Utilities.b.nextLong() + ".attheme").getAbsolutePath();
            k8cVar.a = obj;
            l8c.e0 = l8c.b1(l8c.I.m0);
            k8cVar.I = hwc.w0;
            l8c.w1(k8cVar, true, true, false);
            j38.e().k(j38.x4, new Object[0]);
            new ThemeEditorView().d(eVar.getParentActivity(), k8cVar);
            efVar.dismiss();
            SharedPreferences f1 = pq7.f1();
            if (f1.getBoolean("themehint", false)) {
                return;
            }
            f1.edit().putBoolean("themehint", true).commit();
            try {
                Toast.makeText(eVar.getParentActivity(), xo6.M0(2131751633, null), 1).show();
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }

    public static long c(f81 f81Var, h68 h68Var, h68 h68Var2, h68 h68Var3, h68 h68Var4) {
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i = 1;
        int i2 = calendar.get(1);
        int value = ((h68Var2.getValue() - 120) / 12) + i2;
        calendar.clear();
        calendar.set(1, value);
        calendar.set(2, (h68Var2.getValue() - 120) % 12);
        h68Var.setMinValue(1);
        h68Var.setMaxValue(calendar.getActualMaximum(5));
        int value2 = h68Var.getValue();
        int value3 = h68Var3.getValue();
        int value4 = h68Var4.getValue();
        calendar.set(5, value2);
        calendar.set(11, value3);
        calendar.set(12, value4);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.setTimeInMillis(timeInMillis);
        if (f81Var != null) {
            if (value2 == 0) {
                i = 0;
            } else if (i2 != value) {
                i = 2;
            }
            f81Var.setText(xo6.D0().w0(i + 9).format(timeInMillis));
        }
        return timeInMillis;
    }

    public static android.app.Dialog c0(final int r23, org.telegram.tgnet.TLRPC.TL_error r24, org.telegram.ui.ActionBar.e r25, org.telegram.tgnet.TLObject r26, java.lang.Object... r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.el.c0(int, org.telegram.tgnet.TLRPC$TL_error, org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLObject, java.lang.Object[]):android.app.Dialog");
    }

    public static void d(h68 h68Var, h68 h68Var2, h68 h68Var3) {
        int i;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i2 = 1;
        int i3 = calendar.get(1);
        int i4 = calendar.get(2);
        int i5 = calendar.get(5);
        h68Var3.setMinValue(i3);
        int value = h68Var3.getValue();
        if (value == i3) {
            i = i4;
        } else {
            i = 0;
        }
        h68Var2.setMinValue(i);
        int value2 = h68Var2.getValue();
        if (value == i3 && value2 == i4) {
            i2 = i5;
        }
        h68Var.setMinValue(i2);
    }

    public static void d0(Context context, h8c h8cVar, String str, TLRPC.WebPage webPage, final kyc kycVar, y92 y92Var) {
        final View view;
        Activity X = cn.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        final ef[] efVarArr = new ef[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
        String M0 = xo6.M0(2131746714, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = xo6.M0(2131746715, null);
        final ?? editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = l8c.d5;
        n9c.X(editTextBoldCursor, i, h8cVar);
        n9c.D(editTextBoldCursor, l8c.Gi, h8cVar);
        editTextBoldCursor.setHint(xo6.M0(2131746713, null));
        editTextBoldCursor.setInputType(17);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setMaxLines(10);
        editTextBoldCursor.setSingleLine(false);
        editTextBoldCursor.setPadding(cn.M(16.0f), cn.M(13.0f), cn.M(16.0f), cn.M(13.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.B(l8c.k6, h8cVar);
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
                ik ikVar = ik.this;
                String trim = ikVar.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    matches = false;
                } else {
                    matches = el.a.matcher(trim.trim()).matches();
                }
                if (!matches) {
                    cn.D3(ikVar);
                    return true;
                }
                kycVar.a(trim);
                ef efVar2 = efVarArr[0];
                if (efVar2 != null) {
                    efVar2.dismiss();
                }
                View view2 = view;
                if (view2 != null) {
                    view2.requestFocus();
                }
                return true;
            }
        });
        ShapeDrawable Z = l8c.Z(cn.M(22.0f), l8c.q1(0.06f, l8c.u0(i, h8cVar)));
        j9c K = n9c.K(0.06f, i);
        editTextBoldCursor.setBackground(Z);
        n9c.j(editTextBoldCursor, Z, K, null, h8cVar);
        LinearLayout j = dg9.j(context, 1);
        j.addView((View) editTextBoldCursor, mgf.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
        int i2 = bmd.f;
        if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
            bmd bmdVar = new bmd(context, h8cVar);
            bmdVar.setWebPage(webPage);
            j.addView(bmdVar, mgf.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
        }
        alertDialog$Builder.b();
        alertDialog$Builder.n(j);
        efVar.a = Math.min(cn.M(320.0f), (cn.q.x * 85) / 100);
        alertDialog$Builder.j(xo6.M0(2131751277, null), new n(editTextBoldCursor, kycVar, (byte) 8));
        alertDialog$Builder.g(xo6.M0(2131752532, null), new wh((byte) 8));
        if (y92Var != null) {
            alertDialog$Builder.h(xo6.M0(2131751521, null), new l0(y92Var, (byte) 16));
        }
        efVarArr[0] = efVar;
        efVar.n0 = false;
        efVar.setOnDismissListener(new n1(editTextBoldCursor, (byte) 2));
        efVarArr[0].setOnShowListener(new di(editTextBoldCursor, (byte) 0));
        efVarArr[0].show();
        TextView textView = (TextView) efVarArr[0].d(-3);
        if (textView != null) {
            n9c.X(textView, l8c.k7, null);
        }
    }

    public static void e(TextView textView, h68 h68Var, gk gkVar, hk hkVar) {
        String str;
        String str2;
        int value = h68Var.getValue();
        int value2 = gkVar.getValue();
        int value3 = hkVar.getValue();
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
            str = xo6.G(i, "Days", new Object[0]);
        }
        if (i2 <= 0) {
            str2 = "";
        } else {
            str2 = xo6.G(i2, "Hours", new Object[0]);
        }
        if (i3 > 0) {
            str3 = xo6.G(i3, "Minutes", new Object[0]);
        }
        textView.setText(xo6.a0(null, null, 2131746735, xo6.a0(null, null, 2131746734, str, str2, str3).trim()));
    }

    public static void e0(TLRPC.TL_error tL_error, e eVar, boolean z, boolean z2, TLObject tLObject) {
        if (tL_error != null && tL_error.code != 406 && tL_error.text != null && eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
            String M0 = xo6.M0(2131689472, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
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
                    efVar.X = xo6.M0(2131748394, null);
                    break;
                case 1:
                    efVar.X = xo6.M0(2131746153, null);
                    break;
                case 2:
                    efVar.X = xo6.M0(2131751671, null);
                    break;
                case 3:
                case '\b':
                case '\r':
                    if (z) {
                        efVar.X = xo6.M0(2131752195, null);
                        break;
                    } else {
                        efVar.X = xo6.M0(2131749028, null);
                        break;
                    }
                case 4:
                    efVar.X = xo6.M0(2131743174, null);
                    break;
                case 5:
                    efVar.X = xo6.M0(2131747692, null);
                    alertDialog$Builder.g(xo6.M0(2131747962, null), new i6(eVar, (byte) 1));
                    break;
                case 6:
                    if (z) {
                        efVar.X = xo6.M0(2131752193, null);
                        break;
                    } else {
                        efVar.X = xo6.M0(2131749026, null);
                        break;
                    }
                case 7:
                case 11:
                    if (tLObject instanceof TLMethod_channels_inviteToChannel) {
                        efVar.X = xo6.M0(2131754357, null);
                        break;
                    } else {
                        efVar.X = xo6.M0(2131754470, null);
                        break;
                    }
                case '\t':
                    efVar.X = xo6.M0(2131742185, null);
                    break;
                case '\n':
                    efVar.X = xo6.M0(2131754458, null);
                    break;
                case '\f':
                    if (z) {
                        efVar.X = xo6.M0(2131752196, null);
                        break;
                    } else {
                        efVar.X = xo6.M0(2131749029, null);
                        break;
                    }
                case 14:
                    if (z) {
                        efVar.X = xo6.M0(2131752194, null);
                        break;
                    } else {
                        efVar.X = xo6.M0(2131749027, null);
                        break;
                    }
                case 15:
                    efVar.V = xo6.M0(2131752207, null);
                    if (tLObject instanceof TLMethod_channels_createChannel) {
                        efVar.X = xo6.M0(2131752209, null);
                        break;
                    } else {
                        efVar.X = xo6.M0(2131752208, null);
                        break;
                    }
                case 16:
                    efVar.V = xo6.M0(2131752207, null);
                    efVar.X = xo6.M0(2131743203, null);
                    break;
                case 17:
                    if (z) {
                        efVar.X = xo6.M0(2131752192, null);
                        break;
                    } else {
                        efVar.X = xo6.M0(2131749025, null);
                        break;
                    }
                case 18:
                    efVar.X = xo6.M0(2131754469, null);
                    break;
                case 19:
                    if (z2) {
                        efVar.X = xo6.M0(2131748750, null);
                        break;
                    } else if (z) {
                        efVar.X = xo6.M0(2131748751, null);
                        break;
                    } else {
                        efVar.X = xo6.M0(2131748748, null);
                        break;
                    }
                case 20:
                    efVar.V = xo6.M0(2131742748, null);
                    efVar.X = xo6.M0(2131742818, null);
                    break;
                default:
                    efVar.X = xo6.M0(2131751028, null) + "\n" + tL_error.text;
                    break;
            }
            y50.v(null, 2131747393, alertDialog$Builder, null);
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
                    user = pq7.v1(i).a2(Long.valueOf(tL_missingInvitee2.user_id));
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
                cn.h3(new fl7(i, chat, arrayList, arrayList2, arrayList3, (byte) 1), 200L);
            }
        }
    }

    public static ef f0(Activity activity, String str, CharSequence charSequence, CharSequence charSequence2, String str2, kyc kycVar, h8c h8cVar, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int M;
        if (activity == null) {
            kycVar.a(Boolean.FALSE);
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, activity);
        jl2[] jl2VarArr = new jl2[1];
        boolean[] zArr = {false};
        ac acVar = new ac(activity, (byte) 10);
        j38.i(acVar);
        n9c.X(acVar, l8c.d5, h8cVar);
        acVar.setTextSize(1, 16.0f);
        if (xo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        acVar.setGravity(i | 48);
        acVar.setText(charSequence);
        nj njVar = new nj(activity, jl2VarArr, (byte) 1);
        ef efVar = alertDialog$Builder.a;
        efVar.K = (byte) 6;
        alertDialog$Builder.n(njVar);
        TextView textView = new TextView(activity);
        rl4.w(textView, l8c.y8, h8cVar, 1, 20.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        if (xo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(str);
        if (xo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        njVar.addView(textView, mgf.d(-1, -2.0f, i3 | 48, 24.0f, 8.0f, 24.0f, 0.0f));
        if (xo6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        njVar.addView(acVar, mgf.d(-2, -2.0f, i4 | 48, 24.0f, 48.0f, 24.0f, 6.0f));
        if (!TextUtils.isEmpty(charSequence2)) {
            jl2 jl2Var = new jl2(1, h8cVar, activity);
            jl2VarArr[0] = jl2Var;
            int i7 = l8c.c6;
            l4a d0 = l8c.d0(l8c.u0(i7, h8cVar), 7, cn.M(12.0f));
            j9c M2 = n9c.M(i7);
            jl2Var.setBackground(d0);
            n9c.j(jl2Var, d0, null, M2, h8cVar);
            jl2VarArr[0].setMultiline(true);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) jl2VarArr[0].getCheckBoxView().getLayoutParams();
            layoutParams.topMargin = 0;
            if (xo6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            layoutParams.gravity = i5 | 16;
            jl2VarArr[0].getCheckBoxView().setLayoutParams(layoutParams);
            jl2VarArr[0].e(charSequence2, "", false, false, false);
            jl2 jl2Var2 = jl2VarArr[0];
            if (xo6.a0) {
                i6 = cn.M(4.0f);
            } else {
                i6 = 0;
            }
            int M3 = cn.M(12.0f);
            if (xo6.a0) {
                M = 0;
            } else {
                M = cn.M(4.0f);
            }
            jl2Var2.setPadding(i6, M3, M, cn.M(12.0f));
            njVar.addView(jl2VarArr[0], mgf.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 0.0f));
            jl2VarArr[0].setOnClickListener(new zf(zArr, (byte) 0));
        }
        alertDialog$Builder.j(str2, new ag((byte) 0, kycVar, zArr));
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        if (z) {
            efVar.Y0 = true;
        }
        efVar.show();
        return efVar;
    }

    public static boolean g(TextView textView, TextView textView2, long j, long j2, int i, h68 h68Var, h68 h68Var2, h68 h68Var3) {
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
        int value = h68Var.getValue();
        int value2 = h68Var2.getValue();
        int value3 = h68Var3.getValue();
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
        h68Var.setMinValue(0);
        int i15 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
        if (i15 > 0) {
            h68Var.setMaxValue(i3);
        }
        int value4 = h68Var.getValue();
        if (value4 == 0) {
            i6 = i13;
        } else {
            i6 = 0;
        }
        h68Var2.setMinValue(i6);
        if (i15 > 0) {
            if (value4 == i3) {
                i10 = i4;
            } else {
                i10 = 23;
            }
            h68Var2.setMaxValue(i10);
        }
        int value5 = h68Var2.getValue();
        if (value4 == 0 && value5 == i13) {
            i7 = i14;
        } else {
            i7 = 0;
        }
        h68Var3.setMinValue(i7);
        if (i15 > 0) {
            if (value4 == i3 && value5 == i4) {
                i9 = i12;
            } else {
                i9 = 59;
            }
            h68Var3.setMaxValue(i9);
        }
        int value6 = h68Var3.getValue();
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
            textView.setText(xo6.D0().w0((i * 3) + i8).format(timeInMillis2));
        }
        if (textView2 != null) {
            int i17 = (int) ((timeInMillis2 - j3) / 1000);
            if (i17 > 86400) {
                z2 = false;
                G = xo6.G(Math.round(i17 / 86400.0f), "DaysSchedule", new Object[0]);
            } else {
                z2 = false;
                z2 = false;
                z2 = false;
                if (i17 >= 3600) {
                    G = xo6.G(Math.round(i17 / 3600.0f), "HoursSchedule", new Object[0]);
                } else if (i17 >= 60) {
                    G = xo6.G(Math.round(i17 / 60.0f), "MinutesSchedule", new Object[0]);
                } else {
                    G = xo6.G(i17, "SecondsSchedule", new Object[0]);
                }
            }
            if (textView2.getTag() != null) {
                z = true;
                Object[] objArr = new Object[1];
                objArr[z2 ? 1 : 0] = G;
                textView2.setText(xo6.a0("VoipChannelScheduleInfo", null, 2131742905, objArr));
            } else {
                z = true;
                Object[] objArr2 = new Object[1];
                objArr2[z2 ? 1 : 0] = G;
                textView2.setText(xo6.a0("VoipGroupScheduleInfo", null, 2131742784, objArr2));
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

    public static void g0(org.telegram.ui.ActionBar.e r29, long r30, final org.telegram.tgnet.TLRPC.User r32, final org.telegram.tgnet.TLRPC.Chat r33, final org.telegram.tgnet.TLRPC.EncryptedChat r34, final boolean r35, org.telegram.tgnet.TLRPC.ChatFull r36, final defpackage.xs7 r37, defpackage.h8c r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.el.g0(org.telegram.ui.ActionBar.e, long, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$EncryptedChat, boolean, org.telegram.tgnet.TLRPC$ChatFull, xs7, h8c):void");
    }

    public static boolean h(Context context, int i, long j, boolean z) {
        TLRPC.Chat N0;
        if (km3.y(j) && (N0 = pq7.v1(i).N0(Long.valueOf(-j))) != null && N0.slowmode_enabled && !hh2.N(N0)) {
            if (!z) {
                TLRPC.ChatFull O0 = pq7.v1(i).O0(N0.id);
                if (O0 == null) {
                    O0 = et7.a0(i).H0(N0.id, hh2.T(N0), new CountDownLatch(1), false, false, 0);
                }
                if (O0 != null && O0.slowmode_next_send_date >= ConnectionsManager.getInstance(i).getCurrentTime()) {
                    z = true;
                }
            }
            if (z) {
                K(context, N0.title, xo6.M0(2131744826, null)).o();
                return true;
            }
            return false;
        }
        return false;
    }

    public static void h0(yx1 yx1Var, fi7 fi7Var, long j, h8c h8cVar, xo1 xo1Var) {
        TLRPC.User user;
        TLRPC.Chat chat;
        int M;
        int M2;
        if (yx1Var.getParentActivity() != null && fi7Var != null) {
            k5 accountInstance = yx1Var.getAccountInstance();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i > 0) {
                user = pq7.v1(accountInstance.a).a2(Long.valueOf(j));
            } else {
                user = null;
            }
            if (i < 0) {
                chat = pq7.v1(accountInstance.a).N0(Long.valueOf(-j));
            } else {
                chat = null;
            }
            if (user != null || chat != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, yx1Var.getParentActivity());
                ef efVar = alertDialog$Builder.a;
                efVar.Q0 = false;
                efVar.R = new n1(xo1Var, (byte) 3);
                efVar.V = xo6.M0(2131753646, null);
                if (user != null) {
                    efVar.X = cn.W2(xo6.a0("BlockUserReplyAlert", null, 2131753640, uwc.k(user, true)));
                } else {
                    efVar.X = cn.W2(xo6.a0("BlockUserReplyAlert", null, 2131753640, chat.title));
                }
                LinearLayout linearLayout = new LinearLayout(yx1Var.getParentActivity());
                linearLayout.setOrientation(1);
                jl2[] jl2VarArr = {new jl2(1, h8cVar, yx1Var.getParentActivity())};
                jl2VarArr[0].setBackgroundDrawable(l8c.L0(false));
                jl2VarArr[0].setTag(0);
                jl2VarArr[0].e(xo6.M0(2131751425, null), "", true, false, false);
                jl2 jl2Var = jl2VarArr[0];
                if (xo6.a0) {
                    M = cn.M(16.0f);
                } else {
                    M = cn.M(8.0f);
                }
                if (xo6.a0) {
                    M2 = cn.M(8.0f);
                } else {
                    M2 = cn.M(16.0f);
                }
                jl2Var.setPadding(M, 0, M2, 0);
                linearLayout.addView(jl2VarArr[0], mgf.o(-1, -2));
                jl2VarArr[0].setOnClickListener(new fg(jl2VarArr, (byte) 1));
                alertDialog$Builder.n(linearLayout);
                alertDialog$Builder.j(xo6.M0(2131753649, null), new fj(user, accountInstance, yx1Var, chat, fi7Var, jl2VarArr, h8cVar));
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                yx1Var.showDialog(efVar);
                TextView textView = (TextView) efVar.d(-1);
                if (textView != null) {
                    n9c.X(textView, l8c.k7, null);
                }
            }
        }
    }

    public static ef i(Activity activity, al alVar) {
        if (hwc.c() < 2) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        ef efVar = alertDialog$Builder.a;
        ge geVar = efVar.M0;
        ef[] efVarArr = new ef[1];
        LinearLayout m = rl4.m(activity, 1);
        for (int i = 0; i < 4; i++) {
            if (hwc.h(i).f() != null) {
                l5 l5Var = new l5(activity, false);
                l5Var.f = i;
                TLRPC.User f = hwc.h(i).f();
                le0 le0Var = l5Var.e;
                le0Var.q(f);
                l5Var.a.l(j03.m(0, f.first_name, f.last_name), false);
                yg0 yg0Var = l5Var.c;
                yg0Var.getImageReceiver().d = i;
                yg0Var.g(f, le0Var);
                l5Var.d.setVisibility(4);
                l5Var.setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
                l5Var.setBackgroundDrawable(l8c.L0(false));
                m.addView(l5Var, mgf.o(-1, 50));
                l5Var.setOnClickListener(new b0(efVarArr, geVar, alVar, (byte) 4));
            }
        }
        efVar.V = xo6.M0(2131745224, null);
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(xo6.M0(2131752532, null), null);
        efVarArr[0] = efVar;
        return efVar;
    }

    public static void i0(Context context, int i, long j) {
        i01 h = dg9.h(1, null, context, false);
        LinearLayout j2 = dg9.j(context, 1);
        j2.setPadding(cn.M(16.0f), 0, cn.M(16.0f), cn.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j2.addView(frameLayout, mgf.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232805);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, mgf.e(-1, -1, 17));
        int M = cn.M(80.0f);
        int i2 = l8c.xi;
        ShapeDrawable I = l8c.I(M, l8c.v0(null, i2, false));
        j9c M2 = n9c.M(i2);
        frameLayout2.setBackground(I);
        n9c.j(frameLayout2, I, M2, null, null);
        frameLayout.addView(frameLayout2, mgf.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        int i3 = l8c.A6;
        rl4.w(textView, i3, null, 1, 20.0f);
        textView.setText(xo6.M0(2131752567, null));
        textView.setGravity(17);
        TextView l = dg9.l(j2, textView, mgf.k(32.0f, 16.0f, 32.0f, 8.0f, -1, -2), context);
        n9c.X(l, i3, null);
        l.setTextSize(1, 14.0f);
        dg9.r(null, null, 2131752568, new Object[]{km3.k(i, j)}, l);
        l.setGravity(17);
        j2.addView(l, mgf.k(32.0f, 0.0f, 32.0f, 18.0f, -1, -2));
        f81 f81Var = new f81(null, context, true);
        f81Var.i(xo6.M0(2131752569, null), false, true);
        j2.addView(f81Var, mgf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
        h.Q = j2;
        f81Var.setOnClickListener(new ej(i, f81Var, h, j));
        h.E();
        h.show();
    }

    public static ef j(Context context, h8c h8cVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
        String M0 = xo6.M0(2131754196, null);
        ef efVar = alertDialog$Builder.a;
        efVar.X = M0;
        int i = l8c.F5;
        alertDialog$Builder.l(2131624136, 72, l8c.v0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(xo6.M0(2131746862, null), new li(context, (byte) 0));
        alertDialog$Builder.g(xo6.M0(2131751695, null), null);
        return efVar;
    }

    public static void j0(String str, e eVar) {
        String G;
        if (str != null && str.startsWith("FLOOD_WAIT") && eVar != null && eVar.getParentActivity() != null) {
            int intValue = Utilities.z(str).intValue();
            if (intValue < 60) {
                G = xo6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = xo6.G(intValue / 60, "Minutes", new Object[0]);
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
            String M0 = xo6.M0(2131689472, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = xo6.a0("FloodWaitTime", null, 2131750604, G);
            alertDialog$Builder.j(xo6.M0(2131747393, null), null);
            eVar.showDialog(efVar, true, null);
        }
    }

    public static void k(Context context, h8c h8cVar, cl clVar) {
        int v0;
        int v02;
        int v03;
        int v04;
        int v05;
        if (context == null) {
            return;
        }
        int i = l8c.d5;
        if (h8cVar != null) {
            v0 = h8cVar.f(i);
            v02 = h8cVar.f(l8c.b5);
            h8cVar.f(l8c.sj);
            h8cVar.f(l8c.wj);
            h8cVar.f(l8c.y8);
            h8cVar.f(l8c.A8);
            h8cVar.f(l8c.c6);
            v03 = h8cVar.f(l8c.Bi);
            v04 = h8cVar.f(l8c.xi);
            v05 = h8cVar.f(l8c.zi);
        } else {
            v0 = l8c.v0(null, i, false);
            v02 = l8c.v0(null, l8c.b5, false);
            l8c.v0(null, l8c.sj, false);
            l8c.v0(null, l8c.wj, false);
            l8c.v0(null, l8c.y8, false);
            l8c.v0(null, l8c.A8, false);
            l8c.v0(null, l8c.c6, false);
            v03 = l8c.v0(null, l8c.Bi, false);
            v04 = l8c.v0(null, l8c.xi, false);
            v05 = l8c.v0(null, l8c.zi, false);
        }
        int i2 = v04;
        int i3 = v05;
        int i4 = v02;
        int i5 = v03;
        fxd fxdVar = new fxd(context, h8cVar);
        Object obj = fxdVar.b;
        ((i01) obj).x0 = false;
        int[] iArr = {0, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        lk lkVar = new lk(context, h8cVar, iArr);
        lkVar.setMinValue(0);
        lkVar.setMaxValue(16);
        lkVar.setTextColor(v0);
        lkVar.setValue(0);
        lkVar.setFormatter(new ki(iArr, (byte) 0));
        mk mkVar = new mk(context, lkVar, (byte) 0);
        mkVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        mkVar.addView(frameLayout, mgf.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(xo6.M0(2131753831, null));
        textView.setTextColor(v0);
        ax2.t(textView, 1, 20.0f);
        frameLayout.addView(textView, mgf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 9));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        mkVar.addView(linearLayout, mgf.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        nk nkVar = new nk(context, true, true, false, (byte) 0);
        linearLayout.addView(lkVar, mgf.l(1.0f, 0, 270));
        nkVar.setPadding(0, 0, 0, 0);
        nkVar.setGravity(17);
        nkVar.setTextColor(i5);
        nkVar.setTextSize(cn.M(14.0f));
        nkVar.setTypeface(cn.o());
        int M = cn.M(8.0f);
        nkVar.setBackgroundDrawable(l8c.h0(M, M, M, M, i2, i3, i3));
        mkVar.addView(nkVar, mgf.t(-1, 48, 83, 16, 15, 16, 16));
        nkVar.setText(xo6.M0(2131751357, null));
        lkVar.setOnValueChangedListener(new l0(nkVar, (byte) 17));
        nkVar.setOnClickListener(new xh(iArr, lkVar, clVar, fxdVar, (byte) 1));
        i01 i01Var = (i01) obj;
        i01Var.Q = mkVar;
        i01Var.show();
        i01Var.o0(i4);
        i01Var.F(i4);
    }

    public static void k0(Context context, h8c h8cVar, int i, TL_stars.StarGift starGift, long j, Runnable runnable) {
        TLObject e2 = pq7.v1(i).e2(j);
        LinearLayout j2 = dg9.j(context, 1);
        j2.addView(new mdb(context, starGift, e2), mgf.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(context);
        n9c.X(textView, l8c.d5, h8cVar);
        textView.setTextSize(1, 16.0f);
        dg9.r(null, null, 2131749262, new Object[]{km3.G(null, null, e2)}, textView);
        j2.addView(textView, mgf.t(-1, -2, 48, 24, 0, 24, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
        alertDialog$Builder.n(j2);
        alertDialog$Builder.j(xo6.M0(2131749263, null), new qf(runnable, (byte) 1));
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        alertDialog$Builder.o();
    }

    public static fxd l(Context context, String str, String str2, TL_account.TL_birthday tL_birthday, kyc kycVar, Runnable runnable, boolean z, boolean z2, h8c h8cVar) {
        int i;
        int i2;
        if (context == null) {
            return null;
        }
        fxd fxdVar = new fxd(context, h8cVar);
        Object obj = fxdVar.b;
        ((i01) obj).x0 = false;
        h68 h68Var = new h68(context, h8cVar);
        h68Var.setTextOffset(cn.M(10.0f));
        h68Var.setItemCount(5);
        h68 h68Var2 = new h68(context, h8cVar);
        h68Var2.setItemCount(5);
        h68Var2.setTextOffset(-cn.M(10.0f));
        h68 h68Var3 = new h68(context, h8cVar);
        h68Var3.setItemCount(5);
        h68Var3.setTextOffset(-cn.M(24.0f));
        dk dkVar = new dk(context, h68Var, h68Var2, h68Var3);
        dkVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        dkVar.addView(frameLayout, mgf.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(str);
        rl4.w(textView, l8c.d5, h8cVar, 1, 20.0f);
        frameLayout.addView(textView, mgf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        dkVar.addView(linearLayout, mgf.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar = Calendar.getInstance();
        int i3 = calendar.get(1) - 149;
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i4 = calendar.get(5);
        int i5 = calendar.get(2);
        int i6 = calendar.get(1);
        int i7 = i6 + 1;
        uf ufVar = new uf(h68Var3, i7, h68Var, h68Var2, i6, i5, i4);
        System.currentTimeMillis();
        TextView textView2 = new TextView(context);
        linearLayout.addView(h68Var, mgf.l(0.25f, 0, 270));
        h68Var.setMinValue(1);
        h68Var.setMaxValue(31);
        h68Var.setWrapSelectorWheel(false);
        h68Var.setFormatter(new te3((byte) 17));
        l0 l0Var = new l0(ufVar, (byte) 11);
        h68Var.setOnScrollListener(l0Var);
        h68Var2.setMinValue(0);
        h68Var2.setMaxValue(11);
        h68Var2.setWrapSelectorWheel(false);
        linearLayout.addView(h68Var2, mgf.l(0.5f, 0, 270));
        h68Var2.setFormatter(new te3((byte) 18));
        h68Var2.setOnScrollListener(l0Var);
        h68Var3.setMinValue(i3);
        h68Var3.setMaxValue(i7);
        h68Var3.setWrapSelectorWheel(false);
        h68Var3.setFormatter(new vf(i7, (byte) 0));
        linearLayout.addView(h68Var3, mgf.l(0.25f, 0, 270));
        h68Var3.setOnScrollListener(l0Var);
        if (tL_birthday != null) {
            h68Var.setValue(tL_birthday.day);
            h68Var2.setValue(tL_birthday.month - 1);
            if ((tL_birthday.flags & 1) != 0) {
                h68Var3.setValue(tL_birthday.year);
            } else {
                h68Var3.setValue(i7);
            }
        } else {
            h68Var.setValue(calendar.get(5));
            h68Var2.setValue(calendar.get(2));
            h68Var3.setValue(i7);
        }
        ufVar.run();
        if (runnable != null) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            vj6 vj6Var = new vj6(context, null);
            vj6Var.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
            vj6Var.setTextSize(1, 13.0f);
            n9c.X(vj6Var, l8c.k5, h8cVar);
            n9c.G(vj6Var, l8c.Rc, h8cVar);
            vj6Var.setGravity(17);
            frameLayout2.addView(vj6Var, mgf.e(-2, -2, 17));
            dkVar.addView(frameLayout2, mgf.o(-1, -2));
            int i8 = hwc.w0;
            cf cfVar = new cf(i8, vj6Var, (byte) 1);
            cfVar.run();
            j38.f(i8).h(frameLayout2, j38.m0, new hj2(cfVar, (byte) 2));
            j03.r(i8).D(false);
        }
        if (z) {
            f81 f81Var = new f81(h8cVar, context, false);
            f81Var.i(xo6.M0(2131751593, null), false, true);
            f81Var.setOnClickListener(new wf(h68Var3, i7, ufVar, (byte) 0));
            dkVar.addView(f81Var, mgf.t(-1, 48, 83, 16, 15, 16, 4));
        }
        textView2.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
        textView2.setGravity(17);
        n9c.X(textView2, l8c.Bi, h8cVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cn.o());
        textView2.setText(str2);
        int M = cn.M(24.0f);
        int i9 = l8c.xi;
        int u0 = l8c.u0(i9, h8cVar);
        int i10 = l8c.zi;
        int u02 = l8c.u0(i10, h8cVar);
        l4a h0 = l8c.h0(M, M, M, M, u0, u02, u02);
        j9c M2 = n9c.M(i9);
        j9c M3 = n9c.M(i10);
        textView2.setBackground(h0);
        n9c.j(textView2, h0, M2, M3, h8cVar);
        anf.b(textView2, 0.02f, 1.2f);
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
        dkVar.addView(textView2, mgf.t(-1, 48, 83, 16, i, 16, i2));
        textView2.setOnClickListener(new xf(h68Var, h68Var2, h68Var3, i7, fxdVar, kycVar));
        if (z2) {
            f81 f81Var2 = new f81(h8cVar, context, false);
            f81Var2.i(xo6.M0(2131753669, null), false, true);
            f81Var2.f();
            f81Var2.setOnClickListener(new s(fxdVar, kycVar, (byte) 12));
            dkVar.addView(f81Var2, mgf.t(-1, 48, 83, 16, 4, 16, 16));
        }
        ((i01) obj).Q = dkVar;
        return fxdVar;
    }

    public static void l0(Context context, h8c h8cVar, String str, boolean z, final dyc dycVar) {
        int i;
        if (!cn.G1(context)) {
            return;
        }
        final ef[] efVarArr = new ef[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
        String M0 = xo6.M0(2131747341, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextSize(1, 14.0f);
        int i2 = l8c.d5;
        n9c.X(textView, i2, h8cVar);
        textView.setGravity(17);
        textView.setMaxLines(5);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(cn.M(14.0f), cn.M(12.0f), cn.M(14.0f), cn.M(12.0f));
        ShapeDrawable Z = l8c.Z(cn.M(22.0f), l8c.q1(0.06f, l8c.u0(i2, h8cVar)));
        j9c K = n9c.K(0.06f, i2);
        textView.setBackground(Z);
        n9c.j(textView, Z, K, null, h8cVar);
        final jl2 jl2Var = new jl2(1, h8cVar, context);
        jl2Var.setMultiline(true);
        jl2Var.getTextView().getLayoutParams().width = -1;
        jl2Var.getTextView().setSingleLine(false);
        jl2Var.getTextView().setMaxLines(3);
        jl2Var.getTextView().setTextSize(1, 16.0f);
        if (z) {
            i = 2131752820;
        } else {
            i = 2131752819;
        }
        jl2Var.e(xo6.M0(i, null), "", false, false, false);
        jl2Var.setOnClickListener(new nf(jl2Var, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(textView, mgf.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
        linearLayout.addView(jl2Var, mgf.t(-1, -2, 3, 8, 6, 8, 4));
        alertDialog$Builder.n(linearLayout);
        efVar.a = Math.min(cn.M(320.0f), (cn.q.x * 85) / 100);
        alertDialog$Builder.j(xo6.M0(2131747379, null), new we() {
            @Override
            public final void y(ef efVar2, int i3) {
                byte b = r4;
                ef[] efVarArr2 = efVarArr;
                jl2 jl2Var2 = jl2Var;
                dyc dycVar2 = dycVar;
                switch (b) {
                    case 0:
                        dycVar2.a(Boolean.TRUE, Boolean.valueOf(jl2Var2.b()));
                        ef efVar3 = efVarArr2[0];
                        if (efVar3 != null) {
                            efVar3.dismiss();
                            return;
                        }
                        return;
                    default:
                        dycVar2.a(Boolean.FALSE, Boolean.valueOf(jl2Var2.b()));
                        ef efVar4 = efVarArr2[0];
                        if (efVar4 != null) {
                            efVar4.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        alertDialog$Builder.g(xo6.M0(2131752532, null), new we() {
            @Override
            public final void y(ef efVar2, int i3) {
                byte b = r4;
                ef[] efVarArr2 = efVarArr;
                jl2 jl2Var2 = jl2Var;
                dyc dycVar2 = dycVar;
                switch (b) {
                    case 0:
                        dycVar2.a(Boolean.TRUE, Boolean.valueOf(jl2Var2.b()));
                        ef efVar3 = efVarArr2[0];
                        if (efVar3 != null) {
                            efVar3.dismiss();
                            return;
                        }
                        return;
                    default:
                        dycVar2.a(Boolean.FALSE, Boolean.valueOf(jl2Var2.b()));
                        ef efVar4 = efVarArr2[0];
                        if (efVar4 != null) {
                            efVar4.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        efVarArr[0] = alertDialog$Builder.o();
    }

    public static void m(org.telegram.ui.ActionBar.e r30, java.util.concurrent.atomic.AtomicBoolean r31, org.telegram.tgnet.TLRPC.User r32, java.lang.Runnable r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.el.m(org.telegram.ui.ActionBar.e, java.util.concurrent.atomic.AtomicBoolean, org.telegram.tgnet.TLRPC$User, java.lang.Runnable):void");
    }

    public static void m0(Context context, String str, boolean z, boolean z2, boolean z3, boolean z4, long j, l31 l31Var, TLRPC.WebPage webPage, h8c h8cVar) {
        String scheme;
        boolean z5;
        boolean z6;
        if (!cn.G1(context)) {
            return;
        }
        if (str == null) {
            scheme = null;
        } else {
            scheme = Uri.parse(str).getScheme();
        }
        if (!m31.h(str) && z3 && !"mailto".equalsIgnoreCase(scheme)) {
            String d = m31.d(str, z);
            fj2 fj2Var = new fj2(context, str, j, z2, l31Var);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
            String M0 = xo6.M0(2131747341, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            TextView textView = new TextView(context);
            textView.setText(d);
            textView.setTextSize(1, 14.0f);
            int i = l8c.d5;
            n9c.X(textView, i, h8cVar);
            textView.setGravity(17);
            textView.setMaxLines(5);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(cn.M(14.0f), cn.M(12.0f), cn.M(14.0f), cn.M(12.0f));
            ShapeDrawable Z = l8c.Z(cn.M(22.0f), l8c.q1(0.06f, l8c.u0(i, h8cVar)));
            j9c K = n9c.K(0.06f, i);
            textView.setBackground(Z);
            n9c.j(textView, Z, K, null, h8cVar);
            LinearLayout j2 = dg9.j(context, 1);
            j2.addView(textView, mgf.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
            int i2 = bmd.f;
            if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
                bmd bmdVar = new bmd(context, h8cVar);
                bmdVar.setWebPage(webPage);
                j2.addView(bmdVar, mgf.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
            }
            alertDialog$Builder.n(j2);
            efVar.a = Math.min(cn.M(320.0f), (cn.q.x * 85) / 100);
            alertDialog$Builder.j(xo6.M0(2131747379, null), new l0(fj2Var, (byte) 18));
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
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
        m31.t(context, parse, z5, z2, z6, l31Var, null, false, true, false, false);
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
        vj6 vj6Var = new vj6(context, null);
        j38.i(vj6Var);
        n9c.X(vj6Var, l8c.d5, null);
        n9c.G(vj6Var, l8c.Rc, null);
        vj6Var.setTextSize(1, 16.0f);
        if (xo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        vj6Var.setGravity(i | 48);
        FrameLayout frameLayout = new FrameLayout(context);
        ef efVar = alertDialog$Builder.a;
        efVar.K = (byte) 6;
        alertDialog$Builder.n(frameLayout);
        le0 le0Var = new le0((h8c) null);
        le0Var.s(cn.M(18.0f));
        yg0 yg0Var = new yg0(context);
        yg0Var.setRoundRadius(cn.M(20.0f));
        if (xo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(yg0Var, mgf.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        p5b p5bVar = new p5b(context);
        n9c.W(p5bVar, l8c.y8, null);
        p5bVar.setTextSize(20);
        p5bVar.setTypeface(cn.o());
        if (xo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        p5bVar.setGravity(i3 | 16);
        p5bVar.setEllipsizeByGradient(true);
        p5bVar.l(user.first_name, false);
        if (user.scam) {
            p5bVar.i(l8c.d1);
        } else if (user.fake) {
            p5bVar.i(l8c.e1);
        } else if (user.verified) {
            Drawable e = y50.e(context, 2131232831);
            int i11 = l8c.t9;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            n9c.x(p5bVar, e, i11, null, mode);
            Drawable e2 = y50.e(context, 2131232832);
            n9c.x(p5bVar, e2, l8c.u9, null, mode);
            p5bVar.i(new sr2(e, e2));
        }
        TextView textView = new TextView(context);
        n9c.X(textView, l8c.g5, null);
        j19.x(textView, 1, 14.0f, 1, 1);
        textView.setSingleLine(true);
        if (xo6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        textView.setGravity(i4 | 16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new pf(user, eVar, alertDialog$Builder, (byte) 0));
        SpannableString valueOf = SpannableString.valueOf(xo6.M0(2131747966, null).concat("  "));
        pr2 pr2Var = new pr2(2131230879, 0);
        pr2Var.n = 1;
        pr2Var.c(cn.M(10.0f));
        valueOf.setSpan(pr2Var, valueOf.length() - 1, valueOf.length(), 33);
        textView.setText(valueOf);
        boolean z = xo6.a0;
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
        frameLayout.addView(p5bVar, mgf.d(-1, -2.0f, i12, f, 0.0f, i7, 0.0f));
        boolean z2 = xo6.a0;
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
        frameLayout.addView(textView, mgf.d(-1, -2.0f, i14, f2, 24.0f, i13, 0.0f));
        if (xo6.a0) {
            i10 = 5;
        } else {
            i10 = 3;
        }
        frameLayout.addView(vj6Var, mgf.d(-2, -2.0f, i10 | 48, 24.0f, 57.0f, 24.0f, 1.0f));
        if (uwc.B(user)) {
            le0Var.p = 0.8f;
            le0Var.f(12);
            r5 = 0;
            yg0Var.m(null, null, le0Var, user);
        } else {
            r5 = 0;
            le0Var.p = 1.0f;
            eVar.getCurrentAccount();
            le0Var.q(user);
            yg0Var.g(user, le0Var);
        }
        alertDialog$Builder.j(xo6.M0(2131744365, r5), new qf(runnable, (byte) 0));
        alertDialog$Builder.g(xo6.M0(2131752532, r5), r5);
        eVar.showDialog(efVar, false, new rf(runnable2, (byte) 0));
        vj6Var.setText(cn.R2(xo6.M0(2131752839, r5), -1, 0, new sf(efVar, context, (byte) 0), r5));
    }

    public static void n0(e eVar, String str, boolean z, boolean z2) {
        o0(eVar, str, z, true, z2, false, null, null, null);
    }

    public static fxd o(Activity activity, xs7 xs7Var, h8c h8cVar) {
        if (activity == null) {
            return null;
        }
        fxd fxdVar = new fxd(activity, h8cVar);
        Object obj = fxdVar.b;
        ((i01) obj).x0 = false;
        h68 h68Var = new h68(activity, h8cVar);
        h68Var.setTextOffset(cn.M(10.0f));
        h68Var.setItemCount(5);
        h68 h68Var2 = new h68(activity, h8cVar);
        h68Var2.setItemCount(5);
        h68Var2.setTextOffset(-cn.M(10.0f));
        h68 h68Var3 = new h68(activity, h8cVar);
        h68Var3.setItemCount(5);
        h68Var3.setTextOffset(-cn.M(24.0f));
        vj vjVar = new vj(activity, h68Var, h68Var2, h68Var3, (byte) 6);
        vjVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        vjVar.addView(frameLayout, mgf.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(activity);
        textView.setText(xo6.M0(2131752055, null));
        rl4.w(textView, l8c.d5, h8cVar, 1, 20.0f);
        frameLayout.addView(textView, mgf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 10));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        vjVar.addView(linearLayout, mgf.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        System.currentTimeMillis();
        ac acVar = new ac(activity, (byte) 7);
        linearLayout.addView(h68Var, mgf.l(0.25f, 0, 270));
        h68Var.setMinValue(1);
        h68Var.setMaxValue(31);
        h68Var.setWrapSelectorWheel(false);
        h68Var.setFormatter(new wh((byte) 12));
        mh mhVar = new mh(h68Var, h68Var2, h68Var3, (byte) 2);
        h68Var.setOnValueChangedListener(mhVar);
        h68Var2.setMinValue(0);
        h68Var2.setMaxValue(11);
        h68Var2.setWrapSelectorWheel(false);
        linearLayout.addView(h68Var2, mgf.l(0.5f, 0, 270));
        h68Var2.setFormatter(new wh((byte) 13));
        h68Var2.setOnValueChangedListener(mhVar);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(1375315200000L);
        int i = calendar.get(1);
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i2 = calendar.get(1);
        h68Var3.setMinValue(i);
        h68Var3.setMaxValue(i2);
        h68Var3.setWrapSelectorWheel(false);
        h68Var3.setFormatter(new wh((byte) 14));
        linearLayout.addView(h68Var3, mgf.l(0.25f, 0, 270));
        h68Var3.setOnValueChangedListener(mhVar);
        h68Var.setValue(31);
        h68Var2.setValue(12);
        h68Var3.setValue(i2);
        b(h68Var, h68Var2, h68Var3);
        acVar.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
        acVar.setGravity(17);
        n9c.X(acVar, l8c.Bi, h8cVar);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(cn.o());
        acVar.setText(xo6.M0(2131748704, null));
        int M = cn.M(8.0f);
        int i3 = l8c.xi;
        int u0 = l8c.u0(i3, h8cVar);
        int i4 = l8c.zi;
        int u02 = l8c.u0(i4, h8cVar);
        l4a h0 = l8c.h0(M, M, M, M, u0, u02, u02);
        j9c M2 = n9c.M(i3);
        j9c M3 = n9c.M(i4);
        acVar.setBackground(h0);
        n9c.j(acVar, h0, M2, M3, h8cVar);
        vjVar.addView(acVar, mgf.t(-1, 48, 83, 16, 15, 16, 16));
        acVar.setOnClickListener(new sh(h68Var, h68Var2, h68Var3, calendar, xs7Var, fxdVar, (byte) 2));
        ((i01) obj).Q = vjVar;
        return fxdVar;
    }

    public static void o0(e eVar, String str, boolean z, boolean z2, boolean z3, boolean z4, l31 l31Var, TLRPC.WebPage webPage, h8c h8cVar) {
        long j;
        if (eVar != null && eVar.getParentActivity() != null) {
            if (eVar instanceof yx1) {
                j = ((yx1) eVar).D8;
            } else {
                j = 0;
            }
            m0(eVar.getParentActivity(), str, z, z2, z3, z4, j, l31Var, webPage, h8cVar);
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
        if (eVar.getParentActivity() != null && user != null && !uwc.z(user) && hwc.h(eVar.getCurrentAccount()).e() != user.id) {
            eVar.getCurrentAccount();
            Activity parentActivity = eVar.getParentActivity();
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            if (z) {
                M0 = xo6.M0(2131743055, null);
                a0 = xo6.a0("VideoCallAlert", null, 2131743056, uwc.r(user));
            } else {
                M0 = xo6.M0(2131752574, null);
                a0 = xo6.a0("CallAlert", null, 2131752575, uwc.r(user));
            }
            TextView textView = new TextView(parentActivity);
            j38.i(textView);
            n9c.X(textView, l8c.d5, null);
            textView.setTextSize(1, 16.0f);
            int i6 = 3;
            if (xo6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(cn.W2(a0));
            le0 le0Var = new le0((h8c) null);
            le0Var.s(cn.M(12.0f));
            le0Var.p = 1.0f;
            eVar.getCurrentAccount();
            le0Var.q(user);
            yg0 yg0Var = new yg0(parentActivity);
            yg0Var.setRoundRadius(cn.M(20.0f));
            yg0Var.g(user, le0Var);
            if (xo6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            frameLayout.addView(yg0Var, mgf.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
            TextView textView2 = new TextView(parentActivity);
            rl4.w(textView2, l8c.y8, null, 1, 20.0f);
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            if (xo6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 16);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(M0);
            boolean z2 = xo6.a0;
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
            frameLayout.addView(textView2, mgf.d(-1, -2.0f, i7, f, 11.0f, i8, 0.0f));
            if (xo6.a0) {
                i6 = 5;
            }
            frameLayout.addView(textView, mgf.d(-2, -2.0f, i6 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
            alertDialog$Builder.n(frameLayout);
            alertDialog$Builder.j(xo6.M0(2131752577, null), new wi(eVar, user, z, (byte) 0));
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
            eVar.showDialog(alertDialog$Builder.a);
        }
    }

    public static void p0(Activity activity, int i, Runnable runnable, boolean z, h8c h8cVar) {
        boolean z2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i2 = pq7.v1(i).l3;
        if ((i2 & 1) != 0) {
            y50.t(null, 2131748322, arrayList, 0, arrayList2);
        }
        if ((i2 & 2) != 0) {
            y50.t(null, 2131748324, arrayList, 1, arrayList2);
        }
        if ((i2 & 4) != 0) {
            y50.t(null, 2131748320, arrayList, 3, arrayList2);
        }
        arrayList.add(xo6.M0(2131748323, null));
        arrayList2.add(2);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, activity);
        alertDialog$Builder.a.V = xo6.M0(2131748321, null);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            dk9 dk9Var = new dk9(activity, h8cVar);
            dk9Var.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
            dk9Var.setTag(Integer.valueOf(i3));
            a(dk9Var, l8c.a7, l8c.y5, null);
            CharSequence charSequence = (CharSequence) arrayList.get(i3);
            if (yxa.j0 == ((Integer) arrayList2.get(i3)).intValue()) {
                z2 = true;
            } else {
                z2 = false;
            }
            dk9Var.b(charSequence, z2);
            int i4 = l8c.c6;
            l4a d0 = l8c.d0(l8c.v0(null, i4, false), 2, -1);
            j9c M = n9c.M(i4);
            dk9Var.setBackground(d0);
            n9c.j(dk9Var, d0, null, M, null);
            linearLayout.addView(dk9Var);
            dk9Var.setOnClickListener(new b0(arrayList2, runnable, alertDialog$Builder, (byte) 2));
        }
        if (!z) {
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        }
        ef o = alertDialog$Builder.o();
        if (z) {
            o.setCanceledOnTouchOutside(false);
        }
    }

    public static void q(org.telegram.ui.ActionBar.e r32, int r33, org.telegram.tgnet.TLRPC.User r34, org.telegram.tgnet.TLRPC.Chat r35, boolean r36, defpackage.vs7 r37, defpackage.h8c r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.el.q(org.telegram.ui.ActionBar.e, int, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, boolean, vs7, h8c):void");
    }

    public static void q0(int i, h8c h8cVar, e eVar) {
        if (i != 0 && eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, eVar.getParentActivity());
            String M0 = xo6.M0(2131743362, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            if (i == 1) {
                efVar.X = xo6.M0(2131751010, null);
            } else if (i == 2) {
                efVar.X = xo6.M0(2131751022, null);
            } else if (i == 3) {
                efVar.X = xo6.M0(2131751016, null);
            } else if (i == 4) {
                efVar.X = xo6.M0(2131751009, null);
            } else if (i == 5) {
                efVar.X = xo6.M0(2131751021, null);
            } else if (i == 6) {
                efVar.X = xo6.M0(2131751015, null);
            } else if (i == 7) {
                efVar.X = xo6.M0(2131751013, null);
            } else if (i == 8) {
                efVar.X = xo6.M0(2131751014, null);
            } else if (i == 9) {
                efVar.X = xo6.M0(2131751005, null);
            } else if (i == 10) {
                efVar.X = xo6.M0(2131751017, null);
            } else if (i == 11) {
                efVar.X = xo6.M0(2131751006, null);
            } else if (i == 12) {
                efVar.X = xo6.M0(2131751018, null);
            } else if (i == 13) {
                efVar.X = xo6.M0(2131751003, null);
            } else if (i == 14) {
                efVar.X = xo6.M0(2131751004, null);
            } else if (i == 15) {
                efVar.X = xo6.M0(2131751011, null);
            } else if (i == 16) {
                efVar.X = xo6.M0(2131751012, null);
            } else if (i == 17) {
                efVar.X = xo6.M0(2131751023, null);
            } else if (i == 18) {
                efVar.X = xo6.M0(2131751024, null);
            } else if (i == 19) {
                efVar.X = xo6.M0(2131751019, null);
            } else if (i == 20) {
                efVar.X = xo6.M0(2131751020, null);
            } else if (i == 21) {
                efVar.X = xo6.M0(2131751007, null);
            } else if (i == 22) {
                efVar.X = xo6.M0(2131751008, null);
            }
            alertDialog$Builder.j(xo6.M0(2131747393, null), null);
            eVar.showDialog(efVar, true, null);
        }
    }

    public static void r(e eVar, boolean z, TLRPC.Chat chat, TLRPC.User user, boolean z2, boolean z3, boolean z4, boolean z5, vs7 vs7Var) {
        h8c h8cVar;
        if (eVar != null) {
            h8cVar = eVar.getResourceProvider();
        } else {
            h8cVar = null;
        }
        s(eVar, z, false, chat, user, z2, z3, z4, z5, vs7Var, h8cVar);
    }

    public static ef r0(e eVar, String str, String str2, h8c h8cVar) {
        if (eVar == null) {
            eVar = LaunchActivity.T();
        }
        if (str2 != null && eVar != null && eVar.getParentActivity() != null) {
            ef efVar = L(eVar.getParentActivity(), str, str2, null, null, h8cVar).a;
            eVar.showDialog(efVar);
            return efVar;
        }
        return null;
    }

    public static void s(final org.telegram.ui.ActionBar.e r44, final boolean r45, final boolean r46, final org.telegram.tgnet.TLRPC.Chat r47, final org.telegram.tgnet.TLRPC.User r48, final boolean r49, final boolean r50, boolean r51, final boolean r52, final defpackage.vs7 r53, final defpackage.h8c r54) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.el.s(org.telegram.ui.ActionBar.e, boolean, boolean, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$User, boolean, boolean, boolean, boolean, vs7, h8c):void");
    }

    public static ef s0(e eVar, String str, CharSequence charSequence, String str2, boolean z, Runnable runnable) {
        TextView textView;
        ef M = M(eVar.getContext(), eVar.getResourceProvider(), str, charSequence, str2, runnable);
        eVar.showDialog(M);
        if (z && (textView = (TextView) M.d(-1)) != null) {
            n9c.X(textView, l8c.k7, null);
        }
        return M;
    }

    public static ef t(Activity activity, final long j, final long j2, final int i, final Runnable runnable, h8c h8cVar) {
        int i2;
        boolean z;
        SharedPreferences sharedPreferences = pq7.v1(hwc.w0).c4;
        final String p = h58.p(j, j2, false);
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i3 != 0) {
            if (sharedPreferences.contains("color_" + p)) {
                i2 = yz6.f("color_", p, sharedPreferences, -16776961);
            } else if (km3.y(j)) {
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
        LinearLayout m = rl4.m(activity, 1);
        String[] strArr = {xo6.M0(2131751935, null), xo6.M0(2131751940, null), xo6.M0(2131751929, null), xo6.M0(2131751941, null), xo6.M0(2131751942, null), xo6.M0(2131751943, null), xo6.M0(2131751931, null), xo6.M0(2131751936, null), xo6.M0(2131751930, null)};
        final int[] iArr = {i2};
        for (int i4 = 0; i4 < 9; i4++) {
            dk9 dk9Var = new dk9(activity, h8cVar);
            dk9Var.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
            dk9Var.setTag(Integer.valueOf(i4));
            int i5 = i5c.e[i4];
            dk9Var.a(i5, i5);
            String str = strArr[i4];
            if (i2 == i5c.f[i4]) {
                z = true;
            } else {
                z = false;
            }
            dk9Var.b(str, z);
            m.addView(dk9Var);
            dk9Var.setOnClickListener(new ih(m, iArr));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, activity);
        String M0 = xo6.M0(2131748625, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(xo6.M0(2131745103, null), new we() {
            @Override
            public final void y(ef efVar2, int i6) {
                SharedPreferences.Editor edit = pq7.v1(hwc.w0).c4.edit();
                long j3 = j;
                int i7 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                int[] iArr2 = iArr;
                if (i7 != 0) {
                    edit.putInt(y50.i("color_", p), iArr2[0]);
                    h58.n(hwc.w0).f(j3, j2);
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
                    h58.n(hwc.w0).g(i8);
                }
                edit.commit();
                runnable.run();
            }
        });
        alertDialog$Builder.h(xo6.M0(2131748624, null), new gh(j, i, runnable, (byte) 1));
        if (i3 != 0) {
            alertDialog$Builder.g(xo6.M0(2131751523, null), new n(p, runnable, (byte) 5));
        }
        return efVar;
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
        String M0 = xo6.M0(2131751711, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = xo6.a0("ContactNotRegistered", null, 2131751712, j03.m(0, str, str2));
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        alertDialog$Builder.j(xo6.M0(2131748813, null), new vg((byte) 0, str3, eVar));
        eVar.showDialog(efVar);
    }

    public static ef u0(Context context, String str, boolean z) {
        if (context == null || str == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = xo6.M0(2131689472, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = str;
        alertDialog$Builder.j(xo6.M0(2131747393, null), null);
        if (z) {
            alertDialog$Builder.g(xo6.M0(2131743267, null), new li(context, (byte) 1));
        }
        return alertDialog$Builder.o();
    }

    public static AlertDialog$Builder v(Activity activity, final xs7 xs7Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        int i = l8c.F5;
        alertDialog$Builder.l(2131624138, 72, l8c.v0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.a.X = cn.W2(xo6.M0(2131751697, null));
        alertDialog$Builder.j(xo6.M0(2131751696, null), new we() {
            @Override
            public final void y(ef efVar, int i2) {
                byte b = r2;
                xs7 xs7Var2 = xs7Var;
                switch (b) {
                    case 0:
                        xs7Var2.a(1);
                        return;
                    default:
                        xs7Var2.a(0);
                        return;
                }
            }
        });
        alertDialog$Builder.g(xo6.M0(2131751695, null), new we() {
            @Override
            public final void y(ef efVar, int i2) {
                byte b = r2;
                xs7 xs7Var2 = xs7Var;
                switch (b) {
                    case 0:
                        xs7Var2.a(1);
                        return;
                    default:
                        xs7Var2.a(0);
                        return;
                }
            }
        });
        return alertDialog$Builder;
    }

    public static void v0(h68 h68Var, h68 h68Var2, h68 h68Var3) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(2, h68Var2.getValue());
        calendar.set(1, h68Var3.getValue());
        h68Var.setMinValue(1);
        h68Var.setMaxValue(calendar.getActualMaximum(5));
    }

    public static AlertDialog$Builder w(Context context, int i, int i2, int i3, int i4, int i5, int i6, String str, final boolean z, xg xgVar) {
        if (context == null) {
            return null;
        }
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        final h68 h68Var = new h68(context, null);
        final h68 h68Var2 = new h68(context, null);
        final h68 h68Var3 = new h68(context, null);
        linearLayout.addView(h68Var2, mgf.l(0.3f, 0, -2));
        h68Var2.setOnScrollListener(new e68() {
            @Override
            public final void b(int i7) {
                byte b = r5;
                h68 h68Var4 = h68Var3;
                h68 h68Var5 = h68Var;
                h68 h68Var6 = h68Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i7 == 0) {
                            el.d(h68Var6, h68Var5, h68Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i7 == 0) {
                            el.d(h68Var6, h68Var5, h68Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i7 == 0) {
                            el.d(h68Var6, h68Var5, h68Var4);
                            return;
                        }
                        return;
                }
            }
        });
        h68Var.setMinValue(0);
        h68Var.setMaxValue(11);
        linearLayout.addView(h68Var, mgf.l(0.3f, 0, -2));
        h68Var.setFormatter(new te3((byte) 23));
        h68Var.setOnValueChangedListener(new mh(h68Var2, h68Var, h68Var3, (byte) 0));
        h68Var.setOnScrollListener(new e68() {
            @Override
            public final void b(int i7) {
                byte b = r5;
                h68 h68Var4 = h68Var3;
                h68 h68Var5 = h68Var;
                h68 h68Var6 = h68Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i7 == 0) {
                            el.d(h68Var6, h68Var5, h68Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i7 == 0) {
                            el.d(h68Var6, h68Var5, h68Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i7 == 0) {
                            el.d(h68Var6, h68Var5, h68Var4);
                            return;
                        }
                        return;
                }
            }
        });
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i7 = calendar.get(1);
        h68Var3.setMinValue(i + i7);
        h68Var3.setMaxValue(i2 + i7);
        h68Var3.setValue(i7 + i3);
        linearLayout.addView(h68Var3, mgf.l(0.4f, 0, -2));
        h68Var3.setOnValueChangedListener(new mh(h68Var2, h68Var, h68Var3, (byte) 1));
        h68Var3.setOnScrollListener(new e68() {
            @Override
            public final void b(int i72) {
                byte b = r5;
                h68 h68Var4 = h68Var3;
                h68 h68Var5 = h68Var;
                h68 h68Var6 = h68Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i72 == 0) {
                            el.d(h68Var6, h68Var5, h68Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i72 == 0) {
                            el.d(h68Var6, h68Var5, h68Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i72 == 0) {
                            el.d(h68Var6, h68Var5, h68Var4);
                            return;
                        }
                        return;
                }
            }
        });
        v0(h68Var2, h68Var, h68Var3);
        if (z) {
            d(h68Var2, h68Var, h68Var3);
        }
        if (i4 != -1) {
            h68Var2.setValue(i4);
            h68Var.setValue(i5);
            h68Var3.setValue(i6);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        alertDialog$Builder.a.V = str;
        alertDialog$Builder.n(linearLayout);
        alertDialog$Builder.j(xo6.M0(2131745103, null), new nh(z, h68Var2, h68Var, h68Var3, xgVar));
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        return alertDialog$Builder;
    }

    public static void x(Context context, String str, String str2, long j, cl clVar) {
        Object obj;
        int i;
        if (context == null) {
            return;
        }
        int v0 = l8c.v0(null, l8c.d5, false);
        int v02 = l8c.v0(null, l8c.b5, false);
        l8c.v0(null, l8c.sj, false);
        l8c.v0(null, l8c.wj, false);
        l8c.v0(null, l8c.y8, false);
        l8c.v0(null, l8c.A8, false);
        l8c.v0(null, l8c.c6, false);
        int v03 = l8c.v0(null, l8c.Bi, false);
        int v04 = l8c.v0(null, l8c.xi, false);
        int v05 = l8c.v0(null, l8c.zi, false);
        fxd fxdVar = new fxd(context, (h8c) null);
        Object obj2 = fxdVar.b;
        ((i01) obj2).x0 = false;
        h68 h68Var = new h68(context, null);
        h68Var.setTextColor(v0);
        h68Var.setTextOffset(cn.M(10.0f));
        h68Var.setItemCount(5);
        h68 h68Var2 = new h68(context, null);
        h68Var2.setItemCount(5);
        h68Var2.setTextColor(v0);
        h68Var2.setTextOffset(-cn.M(10.0f));
        h68 h68Var3 = new h68(context, null);
        h68Var3.setItemCount(5);
        h68Var3.setTextColor(v0);
        h68Var3.setTextOffset(-cn.M(34.0f));
        vj vjVar = new vj(context, h68Var, h68Var2, h68Var3, (byte) 2);
        vjVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        vjVar.addView(frameLayout, mgf.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextColor(v0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        frameLayout.addView(textView, mgf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 4));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        vjVar.addView(linearLayout, mgf.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar = Calendar.getInstance();
        ac acVar = new ac(context, (byte) 2);
        linearLayout.addView(h68Var, mgf.l(0.5f, 0, 270));
        h68Var.setMinValue(0);
        h68Var.setMaxValue(365);
        h68Var.setWrapSelectorWheel(false);
        h68Var.setFormatter(new te3((byte) 26));
        eg egVar = new eg(h68Var, h68Var2, h68Var3, (byte) 1);
        h68Var.setOnValueChangedListener(egVar);
        h68Var2.setMinValue(0);
        h68Var2.setMaxValue(23);
        linearLayout.addView(h68Var2, mgf.l(0.2f, 0, 270));
        h68Var2.setFormatter(new te3((byte) 27));
        h68Var2.setOnValueChangedListener(egVar);
        h68Var3.setMinValue(0);
        h68Var3.setMaxValue(59);
        h68Var3.setValue(0);
        h68Var3.setFormatter(new te3((byte) 28));
        linearLayout.addView(h68Var3, mgf.l(0.3f, 0, 270));
        h68Var3.setOnValueChangedListener(egVar);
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
                h68Var3.setValue(calendar.get(12));
                h68Var2.setValue(calendar.get(11));
                h68Var.setValue(timeInMillis);
            }
        } else {
            obj = obj2;
            i = v04;
        }
        g(null, null, 0L, 0L, 0, h68Var, h68Var2, h68Var3);
        acVar.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
        acVar.setGravity(17);
        acVar.setTextColor(v03);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(cn.o());
        int M = cn.M(8.0f);
        acVar.setBackgroundDrawable(l8c.h0(M, M, M, M, i, v05, v05));
        acVar.setText(str2);
        vjVar.addView(acVar, mgf.t(-1, 48, 83, 16, 15, 16, 16));
        acVar.setOnClickListener(new sh(h68Var, h68Var2, h68Var3, calendar, clVar, fxdVar, (byte) 0));
        i01 i01Var = (i01) obj;
        i01Var.Q = vjVar;
        i01Var.show();
        i01Var.o0(v02);
        i01Var.F(v02);
    }

    public static void y(final org.telegram.ui.ActionBar.e r44, final org.telegram.tgnet.TLRPC.User r45, final org.telegram.tgnet.TLRPC.Chat r46, final org.telegram.tgnet.TLRPC.EncryptedChat r47, final org.telegram.tgnet.TLRPC.ChatFull r48, final long r49, final defpackage.fi7 r51, final android.util.SparseArray[] r52, final defpackage.ai7 r53, final int r54, final int r55, org.telegram.tgnet.TLRPC.ChannelParticipant[] r56, final java.lang.Runnable r57, final defpackage.xo1 r58, final defpackage.h8c r59) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.el.y(org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$EncryptedChat, org.telegram.tgnet.TLRPC$ChatFull, long, fi7, android.util.SparseArray[], ai7, int, int, org.telegram.tgnet.TLRPC$ChannelParticipant[], java.lang.Runnable, xo1, h8c):void");
    }

    public static ef z(LaunchActivity launchActivity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
        String M0 = xo6.M0(2131748353, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = xo6.M0(2131748354, null);
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        alertDialog$Builder.j(xo6.M0(2131748356, null), new mf(launchActivity, (byte) 2));
        return efVar;
    }
}
