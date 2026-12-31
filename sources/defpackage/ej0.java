package defpackage;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.ShapeDrawable;
import android.icu.text.DecimalFormatSymbols;
import android.icu.text.RelativeDateTimeFormatter;
import android.os.Handler;
import android.os.LocaleList;
import android.os.Looper;
import android.os.UserManager;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import android.text.TextUtils;
import android.view.FrameMetrics;
import android.view.PointerIcon;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Collection;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collectors;
import j$.util.stream.IntStream;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Predicate;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public abstract class ej0 {
    public static boolean a(NotificationManager notificationManager) {
        return notificationManager.areNotificationsEnabled();
    }

    public static IntStream b(CharSequence charSequence) {
        IntStream convert;
        convert = IntStream.VivifiedWrapper.convert(charSequence.chars());
        return convert;
    }

    public static IntStream c(CharSequence charSequence) {
        IntStream convert;
        convert = IntStream.VivifiedWrapper.convert(charSequence.codePoints());
        return convert;
    }

    public static Context d(Context context) {
        return context.createDeviceProtectedStorageContext();
    }

    public static LocaleList e(Locale... localeArr) {
        return new LocaleList(localeArr);
    }

    public static String f(File file) {
        StorageVolume storageVolume;
        try {
            StorageManager storageManager = (StorageManager) a.b.getSystemService("storage");
            if (storageManager != null) {
                storageVolume = storageManager.getStorageVolume(file);
            } else {
                storageVolume = null;
            }
            if (storageVolume == null) {
                return null;
            }
            return storageVolume.getDescription(a.b);
        } catch (Exception e) {
            qe4.g(e, true);
            return null;
        }
    }

    public static String g(long j, Locale locale) {
        boolean z;
        RelativeDateTimeFormatter.RelativeUnit relativeUnit;
        RelativeDateTimeFormatter relativeDateTimeFormatter = RelativeDateTimeFormatter.getInstance(locale);
        if (j > 0) {
            z = true;
        } else {
            z = false;
        }
        long max = Math.max(1L, Math.round(Math.abs(j) / 1000.0d));
        if (max < 60) {
            relativeUnit = RelativeDateTimeFormatter.RelativeUnit.SECONDS;
        } else if (max < 3600) {
            relativeUnit = RelativeDateTimeFormatter.RelativeUnit.MINUTES;
            max = Math.round(max / 60.0d);
        } else if (max < 86400) {
            relativeUnit = RelativeDateTimeFormatter.RelativeUnit.HOURS;
            max = Math.round(max / 3600.0d);
        } else if (max < 2592000) {
            relativeUnit = RelativeDateTimeFormatter.RelativeUnit.DAYS;
            max = Math.round(max / 86400.0d);
        } else if (max < 31536000) {
            relativeUnit = RelativeDateTimeFormatter.RelativeUnit.MONTHS;
            max = Math.round(max / 2592000.0d);
        } else {
            relativeUnit = RelativeDateTimeFormatter.RelativeUnit.YEARS;
            max = Math.round(max / 3.1536E7d);
        }
        return relativeDateTimeFormatter.format(max, z ? RelativeDateTimeFormatter.Direction.NEXT : RelativeDateTimeFormatter.Direction.LAST, relativeUnit);
    }

    public static File h(Context context) {
        return context.createDeviceProtectedStorageContext().getCodeCacheDir();
    }

    public static DecimalFormatSymbols i(Locale locale) {
        return DecimalFormatSymbols.getInstance(locale);
    }

    public static LocaleList j(Configuration configuration) {
        return configuration.getLocales();
    }

    public static boolean k(Context context) {
        return ((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked();
    }

    public static void l(bf bfVar, t11 t11Var, TLObject tLObject, final int i, Activity activity, f2c f2cVar, jxb jxbVar) {
        ConferenceCall conferenceCall;
        tyb tybVar;
        LaunchActivity launchActivity;
        if (bfVar != null) {
            bfVar.dismiss();
        }
        if (t11Var != null) {
            t11Var.b();
        }
        if (tLObject instanceof csd) {
            csd csdVar = (csd) tLObject;
            gg7.w1(i).o4(csdVar.users, false);
            gg7.w1(i).h4(csdVar.chats, false);
            if (VoIPService.getSharedInstance() != null && (conferenceCall = VoIPService.getSharedInstance().conference) != null && (tybVar = conferenceCall.groupCall) != null && csdVar.call.id == tybVar.id && (launchActivity = LaunchActivity.N1) != null) {
                rd5.O0(launchActivity, l5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                return;
            }
            ArrayList<xyb> arrayList = csdVar.participants;
            j63 j63Var = new j63();
            sy0 sy0Var = new sy0(1, (wue) j63Var, (Context) activity, false);
            sy0Var.D();
            LinearLayout n = of4.n(activity, 1);
            n.setPadding(pm.M(14.0f), 0, pm.M(14.0f), pm.M(8.0f));
            FrameLayout frameLayout = new FrameLayout(activity);
            int M = pm.M(80.0f);
            int i2 = ave.xi;
            ShapeDrawable I = ave.I(M, ave.u0(i2, j63Var));
            xve M2 = bwe.M(i2);
            frameLayout.setBackground(I);
            bwe.j(frameLayout, I, M2, null, j63Var);
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(2131231097);
            frameLayout.addView(imageView, g2i.e(56, 56, 17));
            n.addView(frameLayout, g2i.t(80, 80, 1, 2, 21, 2, 13));
            int i3 = ave.A6;
            aa6 a = nci.a(activity, 20.0f, i3, true, j63Var);
            a.setText(rf6.M0(2131749104, null));
            a.setGravity(17);
            n.addView(a, g2i.t(-1, -2, 1, 2, 0, 2, 4));
            List list = (List) Collection.EL.stream(arrayList).map(new q10((byte) 9)).filter(new Predicate() {
                public final Predicate and(Predicate predicate) {
                    return Predicate$CC.$default$and(this, predicate);
                }

                public final Predicate negate() {
                    return Predicate$CC.$default$negate(this);
                }

                public final Predicate or(Predicate predicate) {
                    return Predicate$CC.$default$or(this, predicate);
                }

                @Override
                public final boolean test(Object obj) {
                    Long l = (Long) obj;
                    if (l.longValue() != zhf.h(i).e() && l.longValue() != 0) {
                        return true;
                    }
                    return false;
                }
            }).collect(Collectors.toList());
            boolean isEmpty = list.isEmpty();
            aa6 a2 = nci.a(activity, 14.0f, i3, false, j63Var);
            a2.setText(pm.X2(rf6.M0(2131749110, null)));
            a2.setGravity(17);
            a2.setMaxWidth(wj5.a(a2.getText(), a2.getPaint()));
            n.addView(a2, g2i.t(-1, -2, 1, 2, 0, 2, 23));
            if (!isEmpty) {
                View view = new View(activity);
                view.setBackgroundColor(-14012362);
                n.addView(view, g2i.n(0.66f, -1, 7, 0, 0, 0, 0));
                de0 de0Var = new de0(activity, false);
                de0Var.setCentered(true);
                de0Var.setSize(pm.M(38.0f));
                int min = Math.min(3, list.size());
                de0Var.setCount(min);
                for (int i4 = 0; i4 < min; i4++) {
                    de0Var.b(i4, i, gg7.w1(i).b2((Long) list.get(i4)));
                }
                de0Var.a(false);
                n.addView(de0Var, g2i.k(2.0f, 11.0f, 5.0f, 0.0f, -1, 58));
                aa6 a3 = nci.a(activity, 14.0f, ave.A6, false, j63Var);
                a3.setGravity(17);
                if (list.size() == 1) {
                    a3.setText(pm.X2(rf6.a0(null, null, 2131749106, nth.r(i, ((Long) list.get(0)).longValue()))));
                } else if (list.size() == 2) {
                    a3.setText(pm.X2(rf6.a0(null, null, 2131749105, nth.r(i, ((Long) list.get(0)).longValue()), nth.r(i, ((Long) list.get(1)).longValue()))));
                } else {
                    a3.setText(pm.X2(rf6.K("GroupCallLinkText2Many", arrayList.size() - 2, ',', nth.r(i, ((Long) list.get(0)).longValue()), nth.r(i, ((Long) list.get(1)).longValue()))));
                }
                a3.setMaxWidth(wj5.a(a3.getText(), a3.getPaint()));
                n.addView(a3, g2i.t(-1, -2, 1, 2, 0, 2, 25));
            }
            LinearLayout linearLayout = new LinearLayout(activity);
            linearLayout.setPadding(pm.M(12.0f), pm.M(8.0f), pm.M(12.0f), pm.M(8.0f));
            linearLayout.setClipToPadding(false);
            linearLayout.setOrientation(0);
            int i5 = ave.c6;
            rq9 W = ave.W(ave.u0(i5, j63Var), 20, 20);
            xve M3 = bwe.M(i5);
            linearLayout.setBackground(W);
            bwe.j(linearLayout, W, null, M3, j63Var);
            xg2 xg2Var = new xg2(24, j63Var, activity);
            xg2Var.b(ave.b7, ave.d7, ave.e7);
            xg2Var.setDrawUnchecked(true);
            xg2Var.a(gg7.g1().getBoolean("callmiconstart", true), false);
            xg2Var.setDrawBackgroundAsArc(10);
            linearLayout.addView(xg2Var, g2i.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView = new TextView(activity);
            bwe.X(textView, ave.d5, j63Var);
            os2.q(14.0f, 1, 2131749111, textView, null);
            linearLayout.addView(textView, g2i.t(-2, -2, 16, 9, 0, 0, 0));
            n.addView(linearLayout, g2i.t(-2, 38, 1, 0, 4, 0, 12));
            u8i.b(linearLayout, 0.025f, 1.5f);
            linearLayout.setOnClickListener(new c15(xg2Var, (byte) 7));
            k61 k61Var = new k61(j63Var, activity, true);
            k61Var.setRoundRadius(24);
            k61Var.i(rf6.M0(2131749112, null), false, true);
            n.addView(k61Var, g2i.k(2.0f, 0.0f, 2.0f, 0.0f, -1, 48));
            sy0Var.Q = n;
            k61Var.setOnClickListener(new vc2(sy0Var, activity, xg2Var, i, f2cVar, (byte) 2));
            sy0Var.D();
            sy0Var.show();
        } else if (jxbVar != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(jxbVar.text)) {
                e T = LaunchActivity.T();
                if (T != null) {
                    os2.v(null, 2131748537, j41.b0(T), 2131624012, 36);
                    return;
                }
                return;
            }
            e T2 = LaunchActivity.T();
            if (T2 != null) {
                j41.b0(T2).f0(jxbVar, false);
            }
        }
    }

    public static void n(View view, String str) {
        str.getClass();
        int i = 0;
        char c = 65535;
        switch (str.hashCode()) {
            case -1445472863:
                if (str.equals("col-resize")) {
                    c = 0;
                    break;
                }
                break;
            case -1420126065:
                if (str.equals("se-resize")) {
                    c = 1;
                    break;
                }
                break;
            case -1215869197:
                if (str.equals("n-resize")) {
                    c = 2;
                    break;
                }
                break;
            case -1158137564:
                if (str.equals("vertical-text")) {
                    c = 3;
                    break;
                }
                break;
            case -1091752114:
                if (str.equals("s-resize")) {
                    c = 4;
                    break;
                }
                break;
            case -1001078227:
                if (str.equals("progress")) {
                    c = 5;
                    break;
                }
                break;
            case -972788342:
                if (str.equals("ne-resize")) {
                    c = 6;
                    break;
                }
                break;
            case -579752401:
                if (str.equals("ew-resize")) {
                    c = 7;
                    break;
                }
                break;
            case -400605635:
                if (str.equals("pointer")) {
                    c = '\b';
                    break;
                }
                break;
            case -114311107:
                if (str.equals("sw-resize")) {
                    c = '\t';
                    break;
                }
                break;
            case -110060193:
                if (str.equals("zoom-in")) {
                    c = '\n';
                    break;
                }
                break;
            case 3049826:
                if (str.equals("cell")) {
                    c = 11;
                    break;
                }
                break;
            case 3059573:
                if (str.equals("copy")) {
                    c = '\f';
                    break;
                }
                break;
            case 3181132:
                if (str.equals("grab")) {
                    c = '\r';
                    break;
                }
                break;
            case 3198785:
                if (str.equals("help")) {
                    c = 14;
                    break;
                }
                break;
            case 3357649:
                if (str.equals("move")) {
                    c = 15;
                    break;
                }
                break;
            case 3387192:
                if (str.equals("none")) {
                    c = 16;
                    break;
                }
                break;
            case 3556653:
                if (str.equals("text")) {
                    c = 17;
                    break;
                }
                break;
            case 3641717:
                if (str.equals("wait")) {
                    c = 18;
                    break;
                }
                break;
            case 87599244:
                if (str.equals("grabbing")) {
                    c = 19;
                    break;
                }
                break;
            case 92902992:
                if (str.equals("alias")) {
                    c = 20;
                    break;
                }
                break;
            case 101707897:
                if (str.equals("all-scroll")) {
                    c = 21;
                    break;
                }
                break;
            case 278706972:
                if (str.equals("e-resize")) {
                    c = 22;
                    break;
                }
                break;
            case 333026616:
                if (str.equals("nw-resize")) {
                    c = 23;
                    break;
                }
                break;
            case 560073902:
                if (str.equals("not-allowed")) {
                    c = 24;
                    break;
                }
                break;
            case 868416742:
                if (str.equals("nwse-resize")) {
                    c = 25;
                    break;
                }
                break;
            case 883107412:
                if (str.equals("zoom-out")) {
                    c = 26;
                    break;
                }
                break;
            case 1070544573:
                if (str.equals("context-menu")) {
                    c = 27;
                    break;
                }
                break;
            case 1397962786:
                if (str.equals("crosshair")) {
                    c = 28;
                    break;
                }
                break;
            case 1416507494:
                if (str.equals("nesw-resize")) {
                    c = 29;
                    break;
                }
                break;
            case 1584521930:
                if (str.equals("w-resize")) {
                    c = 30;
                    break;
                }
                break;
            case 1892836359:
                if (str.equals("row-resize")) {
                    c = 31;
                    break;
                }
                break;
            case 1951719868:
                if (str.equals("ns-resize")) {
                    c = ' ';
                    break;
                }
                break;
            case 2063643515:
                if (str.equals("no-drop")) {
                    c = '!';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 7:
            case 22:
            case 30:
                i = 1014;
                break;
            case 1:
            case 23:
            case 25:
                i = 1017;
                break;
            case 2:
            case 4:
            case 31:
            case ' ':
                i = 1015;
                break;
            case 3:
                i = 1009;
                break;
            case 5:
            case 18:
                i = 1004;
                break;
            case 6:
            case '\t':
            case 29:
                i = 1016;
                break;
            case '\b':
                i = 1002;
                break;
            case '\n':
                i = 1018;
                break;
            case 11:
                i = 1006;
                break;
            case '\f':
                i = 1011;
                break;
            case '\r':
                i = 1020;
                break;
            case 14:
                i = 1003;
                break;
            case 15:
            case 21:
                i = 1013;
                break;
            case 16:
                break;
            case 17:
                i = 1008;
                break;
            case 19:
                i = 1021;
                break;
            case 20:
                i = 1010;
                break;
            case 24:
            case '!':
                i = 1012;
                break;
            case 26:
                i = 1019;
                break;
            case 27:
                i = 1001;
                break;
            case 28:
                i = 1007;
                break;
            default:
                view.setPointerIcon(null);
                return;
        }
        view.setPointerIcon(PointerIcon.getSystemIcon(view.getContext(), i));
    }

    public static void o(Notification.Action.Builder builder, boolean z) {
        builder.setAllowGeneratedReplies(z);
    }

    public static void p(Notification.Builder builder) {
        builder.setRemoteInputHistory(null);
    }

    public static void q(Activity activity, int i, String str, t11 t11Var) {
        bf bfVar;
        ConferenceCall conferenceCall;
        LaunchActivity launchActivity;
        ?? tLObject = new TLObject();
        tLObject.slug = str;
        if (VoIPService.getSharedInstance() != null && (conferenceCall = VoIPService.getSharedInstance().conference) != null) {
            c2c c2cVar = conferenceCall.inputGroupCall;
            if ((c2cVar instanceof f2c) && TextUtils.equals(c2cVar.slug, tLObject.slug) && (launchActivity = LaunchActivity.N1) != null) {
                rd5.O0(launchActivity, l5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                return;
            }
        }
        if (t11Var == null) {
            bf bfVar2 = new bf(3, null, activity);
            bfVar2.r(300L);
            bfVar = bfVar2;
        } else {
            bfVar = null;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.call = tLObject;
        tLMethod.limit = 10;
        int sendRequest = ConnectionsManager.getInstance(i).sendRequest(tLMethod, new kv0(bfVar, t11Var, i, activity, (Object) tLObject, (byte) 4));
        if (t11Var != null) {
            t11Var.b = new pt2(i, sendRequest, (byte) 4);
            t11Var.d();
        }
    }

    public static void r(Window window, nu5 nu5Var) {
        window.removeOnFrameMetricsAvailableListener(nu5Var);
    }

    public static nu5 s(Window window, final ol3 ol3Var) {
        ?? r0 = new Window.OnFrameMetricsAvailableListener() {
            @Override
            public final void onFrameMetricsAvailable(Window window2, FrameMetrics frameMetrics, int i) {
                ol3.this.a(Long.valueOf(frameMetrics.getMetric(8)));
            }
        };
        window.addOnFrameMetricsAvailableListener(r0, new Handler(Looper.getMainLooper()));
        return r0;
    }
}
