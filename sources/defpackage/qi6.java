package defpackage;

import android.content.SharedPreferences;
import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.telegram.messenger.a;
public abstract class qi6 {
    public static final String[] a = {"en", "ru", "zh", "uk", "uz", "es", "ar", "fa", "tr", "de", "fr", "vi", "id", "ko", "pt", "it", "pl", "he", "ja", "sr", "my", "ro", "nl", "cs", "th", "el", "sk", "bg", "be", "hu", "bn", "km", "ms", "hi", "kk", "hr", "az", "tg", "am", "no", "sv", "fi", "da", "ky", "hy", "ca", "bs", "lt", "ur", "mt", "ka", "sl", "mn", "lv", "mk", "af", "et", "sq", "ku", "mr", "ta", "te", "ml", "si", "tk", "kn", "pa", "gu", "or", "as", "lo", "is", "tt", "ba", "yue", "tl", "gl", "so", "cy", "jv", "ps", "ne"};
    public static final HashMap b = new HashMap();
    public static final HashMap c;
    public static final HashMap d;
    public static volatile boolean e;
    public static final HashMap f;
    public static boolean g;
    public static volatile long h;
    public static final ExecutorService i;
    public static final HashMap j;
    public static final HashMap k;
    public static long l;
    public static final ArrayList m;

    static {
        String[] strArr = {"in", "id", "iw", "he", "nb", "no", "nn", "no", "fil", "tl", "kmr", "ku", "ory", "or", "zh-hk", "yue", "zh-mo", "yue"};
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = i3 + 1;
            if (i4 >= 18) {
                break;
            }
            b.put(strArr[i3], strArr[i4]);
            i3 += 2;
        }
        HashMap hashMap = new HashMap();
        c = hashMap;
        hashMap.put("en", new int[]{2131748379, 2131748380, 2131748382, 2131748381});
        hashMap.put("es", new int[]{2131748376, 2131748377, 2131748378});
        hashMap.put("zh", new int[]{2131748370, 2131748369, 2131748371});
        hashMap.put("ar", new int[]{2131748386, 2131748389, 2131748387, 2131748388});
        hashMap.put("de", new int[]{2131748383, 2131748385, 2131748384});
        hashMap.put("fr", new int[]{2131748374, 2131748375});
        hashMap.put("uz", new int[]{2131748372, 2131748373});
        HashMap hashMap2 = new HashMap();
        d = hashMap2;
        hashMap2.put("en", new String[]{"en-US", "en-GB", "en-AU", "en-CA"});
        hashMap2.put("es", new String[]{"es-MX", "es-ES", "es-AR"});
        hashMap2.put("zh", new String[]{"zh-CN", "zh-TW", "zh-HK"});
        hashMap2.put("ar", new String[]{"ar-SA", "ar-EG", "ar-LB", "ar-AE"});
        hashMap2.put("de", new String[]{"de-DE", "de-AT", "de-CH"});
        hashMap2.put("fr", new String[]{"fr-FR", "fr-CA"});
        hashMap2.put("uz", new String[]{"uz-UZ", "uz-UZ"});
        f = new HashMap();
        Object[] objArr = {"core", 25417297L, "en", 3379341L, "en_in", 7045355L, "en_out", 7479962L, "ru", 3397292L, "ru_in", 7020295L, "ru_out", 7472329L, "zh", 3374439L, "zh_in", 7000540L, "zh_out", 7429201L, "uk", 3388325L, "uk_in", 7006911L, "uk_out", 7438969L, "uz", 3391899L, "uz_in", 7009632L, "uz_out", 7408571L, "es", 3374850L, "es_in", 7002879L, "es_out", 7457022L, "ar", 3380796L, "ar_in", 7006533L, "ar_out", 7463199L, "fa", 3387800L, "fa_in", 6999241L, "fa_out", 7398815L, "tr", 3386264L, "tr_in", 6998549L, "tr_out", 7404933L, "de", 3385888L, "de_in", 7011897L, "de_out", 7467510L, "fr", 3375121L, "fr_in", 7010033L, "fr_out", 7452482L, "vi", 3367444L, "vi_in", 6990790L, "vi_out", 7433852L, "id", 3374128L, "id_in", 7006154L, "id_out", 7401209L, "ko", 3385690L, "ko_in", 6992363L, "ko_out", 7397950L, "pt", 3380506L, "pt_in", 7018898L, "pt_out", 7459707L, "it", 3382260L, "it_in", 7019381L, "it_out", 7459229L, "pl", 3386460L, "pl_in", 7015779L, "pl_out", 7443220L, "he", 3377565L, "he_in", 7016354L, "he_out", 7461136L, "ja", 3390188L, "ja_in", 7017503L, "ja_out", 7403329L, "sr", 3392950L, "sr_in", 7018944L, "sr_out", 7453140L, "my", 3334082L, "my_in", 7013414L, "my_out", 7442684L, "ro", 3383101L, "ro_in", 7017321L, "ro_out", 7449489L, "nl", 3381864L, "nl_in", 7014683L, "nl_out", 7460399L, "cs", 3387294L, "cs_in", 7015393L, "cs_out", 7442849L, "th", 3412928L, "th_in", 7017665L, "th_out", 7439551L, "el", 3399769L, "el_in", 7019115L, "el_out", 7450839L, "sk", 3385979L, "sk_in", 7013771L, "sk_out", 7441522L, "bg", 3399875L, "bg_in", 7016825L, "bg_out", 7441896L, "be", 3406675L, "be_in", 7012569L, "be_out", 7441474L, "hu", 3393430L, "hu_in", 7015104L, "hu_out", 7460499L, "bn", 3404511L, "bn_in", 7002511L, "bn_out", 7400232L, "km", 3419899L, "km_in", 7005980L, "km_out", 7436735L, "ms", 3374283L, "ms_in", 7012281L, "ms_out", 7399537L, "hi", 3403029L, "hi_in", 7006245L, "hi_out", 7438581L, "kk", 3404135L, "kk_in", 7006090L, "kk_out", 7400285L, "hr", 3382127L, "hr_in", 7006960L, "hr_out", 7440552L, "az", 3396273L, "az_in", 7009167L, "az_out", 7399683L, "tg", 3395179L, "tg_in", 7012117L, "tg_out", 7401382L, "am", 3388488L, "am_in", 7004920L, "am_out", 7455979L, "no", 3380034L, "no_in", 7010545L, "no_out", 7458621L, "sv", 3386586L, "sv_in", 7013392L, "sv_out", 7459740L, "fi", 3385707L, "fi_in", 7011030L, "fi_out", 7457436L, "da", 3382438L, "da_in", 7010287L, "da_out", 7458005L, "ky", 3408270L, "ky_in", 7010168L, "ky_out", 7398709L, "hy", 3405815L, "hy_in", 6992563L, "hy_out", 7440826L, "ca", 3379207L, "ca_in", 7015160L, "ca_out", 7456974L, "bs", 3387367L, "bs_in", 7009348L, "bs_out", 7440872L, "lt", 3385021L, "lt_in", 7009186L, "lt_out", 7440323L, "ur", 3383618L, "ur_in", 7011668L, "ur_out", 7440682L, "mt", 3383308L, "mt_in", 7009613L, "mt_out", 7460085L, "ka", 3402812L, "ka_in", 6993384L, "ka_out", 7437504L, "sl", 3380524L, "sl_in", 7000951L, "sl_out", 7438624L, "mn", 3391663L, "mn_in", 6980201L, "mn_out", 7438093L, "lv", 3386453L, "lv_in", 6991830L, "lv_out", 7439114L, "mk", 3401900L, "mk_in", 7001455L, "mk_out", 7437898L, "af", 3378230L, "af_in", 7003444L, "af_out", 7457792L, "et", 3384703L, "et_in", 7004381L, "et_out", 7453188L, "sq", 3382852L, "sq_in", 7005426L, "sq_out", 7435064L, "ku", 3394550L, "ku_in", 6996873L, "ku_out", 7399638L, "mr", 3401585L, "mr_in", 6991631L, "mr_out", 7438991L, "ta", 3396960L, "ta_in", 6996051L, "ta_out", 7401013L, "te", 3405337L, "te_in", 6998664L, "te_out", 7398404L, "ml", 3395453L, "ml_in", 6999399L, "ml_out", 7398829L, "si", 3400159L, "si_in", 6970604L, "si_out", 7396488L, "tk", 3380901L, "tk_in", 6994813L, "tk_out", 7392316L, "kn", 3396591L, "kn_in", 6993443L, "kn_out", 7398539L, "pa", 3388779L, "pa_in", 6986550L, "pa_out", 7437529L, "gu", 3392050L, "gu_in", 6988932L, "gu_out", 7436269L, "or", 3410192L, "or_in", 6990995L, "or_out", 7396038L, "as", 3391238L, "as_in", 6992767L, "as_out", 7397627L, "lo", 3415249L, "lo_in", 6996360L, "lo_out", 7429619L, "is", 3386910L, "is_in", 7007167L, "is_out", 7455732L, "tt", 3396973L, "tt_in", 7001421L, "tt_out", 7395558L, "ba", 3404025L, "ba_in", 6998651L, "ba_out", 7395407L, "yue", 3371774L, "yue_in", 6975699L, "yue_out", 7418168L, "tl", 3377164L, "tl_in", 7002192L, "tl_out", 7400382L, "gl", 3377528L, "gl_in", 7003343L, "gl_out", 7451432L, "so", 3379146L, "so_in", 6988760L, "so_out", 7456041L, "cy", 3378920L, "cy_in", 6991859L, "cy_out", 7419051L, "jv", 3369059L, "jv_in", 6999443L, "jv_out", 7398668L, "ps", 3389734L, "ps_in", 7001597L, "ps_out", 7436460L, "ne", 3403907L, "ne_in", 6997796L, "ne_out", 7435864L};
        while (true) {
            int i5 = i2 + 1;
            if (i5 < 494) {
                f.put((String) objArr[i2], (Long) objArr[i5]);
                i2 += 2;
            } else {
                i = Executors.newSingleThreadExecutor(new z40((byte) 4));
                j = new HashMap();
                k = new HashMap();
                m = new ArrayList();
                return;
            }
        }
    }

    public static void a(Runnable runnable) {
        ArrayList arrayList = m;
        if (!arrayList.contains(runnable)) {
            arrayList.add(runnable);
        }
    }

    public static boolean b(String... strArr) {
        for (String str : strArr) {
            if (!i(str)) {
                return false;
            }
        }
        return true;
    }

    public static boolean c() {
        File[] listFiles = f().listFiles();
        if (listFiles == null) {
            return false;
        }
        for (File file : listFiles) {
            if (file.getName().endsWith(".ttpack")) {
                return true;
            }
        }
        return false;
    }

    public static boolean d(String... strArr) {
        for (String str : strArr) {
            if (j.containsKey(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean e() {
        au3 n;
        bu3 q = bu3.q(t9f.w0);
        int e2 = a.e();
        if (e2 == 1) {
            n = q.p();
        } else if (e2 == 2) {
            n = q.o();
        } else {
            n = q.n();
        }
        if (n != null && n.g) {
            return true;
        }
        return false;
    }

    public static File f() {
        File file = new File(a.h(), "tinytranslate");
        if (!e) {
            synchronized (qi6.class) {
                if (!e) {
                    SharedPreferences g1 = mk7.g1();
                    if (!"github-20261229".equals(g1.getString("ltr_models_version", null))) {
                        File[] listFiles = file.listFiles();
                        if (listFiles != null && listFiles.length > 0) {
                            ug4.b("LocalTranslate: packs of " + g1.getString("ltr_models_version", "the root folder") + ", dropping them for github-20261229");
                            for (File file2 : listFiles) {
                                file2.delete();
                            }
                        }
                        SharedPreferences.Editor edit = g1.edit();
                        for (String str : g1.getAll().keySet()) {
                            if (str.startsWith("ltr_stamp_") || str.startsWith("ltr_size_")) {
                                edit.remove(str);
                            }
                        }
                        edit.putString("ltr_models_version", "github-20261229").commit();
                    }
                    e = true;
                }
            }
        }
        return file;
    }

    public static void g(String[] strArr, ubf ubfVar) {
        q();
        String[] l2 = l(strArr);
        if (l2.length == 0) {
            if (ubfVar != null) {
                ubfVar.a(Boolean.TRUE);
                return;
            }
            return;
        }
        xi7 xi7Var = new xi7(new boolean[]{false}, new int[]{l2.length}, ubfVar, (byte) 29);
        for (String str : l2) {
            HashMap hashMap = k;
            ArrayList arrayList = (ArrayList) hashMap.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                hashMap.put(str, arrayList);
            }
            arrayList.add(xi7Var);
            HashMap hashMap2 = j;
            if (!hashMap2.containsKey(str)) {
                hashMap2.put(str, new long[]{0, r(str)});
                i.execute(new ow2(str, (byte) 7));
            }
        }
        n();
    }

    public static File h(String str) {
        return new File(f(), sh4.q(str, ".ttpack"));
    }

    public static boolean i(String str) {
        return h(str).exists();
    }

    public static void j(java.lang.String r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qi6.j(java.lang.String):void");
    }

    public static void k(String str, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, boolean[] zArr) {
        long j2;
        HttpURLConnection httpURLConnection = null;
        try {
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL("https://raw.githubusercontent.com/dkaraush/tinytranslate/main/models/" + str + ".ttpack.gz").openConnection();
            try {
                httpURLConnection2.setRequestMethod("HEAD");
                httpURLConnection2.setRequestProperty("Accept-Encoding", "identity");
                httpURLConnection2.setConnectTimeout(10000);
                httpURLConnection2.setReadTimeout(10000);
                if (httpURLConnection2.getResponseCode() == 200) {
                    j2 = httpURLConnection2.getContentLengthLong();
                } else {
                    j2 = -1;
                }
                if (j2 > 0) {
                    concurrentHashMap.put(str, Long.valueOf(j2));
                    concurrentHashMap2.put(str, t(httpURLConnection2, j2));
                } else {
                    zArr[0] = false;
                }
                httpURLConnection2.disconnect();
            } catch (Throwable th) {
                th = th;
                httpURLConnection = httpURLConnection2;
                try {
                    zArr[0] = false;
                    ug4.e("LocalTranslate: size of " + str, th);
                } finally {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String[] l(String... strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            if (!i(str)) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static long m(String... strArr) {
        long j2 = 0;
        for (String str : strArr) {
            if (!i(str)) {
                j2 = r(str) + j2;
            }
        }
        return j2;
    }

    public static void n() {
        nm.h3(new xq3((byte) 26));
    }

    public static String[] o(String str, String str2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet(Arrays.asList(u(str2)));
        linkedHashSet.addAll(Arrays.asList(s(str)));
        return (String[]) linkedHashSet.toArray(new String[0]);
    }

    public static long[] p(String... strArr) {
        long j2 = 0;
        long j3 = 0;
        for (String str : strArr) {
            long[] jArr = (long[]) j.get(str);
            long r = r(str);
            if (jArr != null) {
                long j4 = jArr[1];
                if (j4 > 0) {
                    r = j4;
                }
            }
            j3 += r;
            if (jArr != null) {
                j2 += Math.min(jArr[0], r);
            } else if (i(str)) {
                j2 += r;
            }
        }
        return new long[]{j2, j3};
    }

    public static void q() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - mk7.g1().getLong("ltr_sizes_checked", 0L) >= 86400000) {
            if (h != 0 && SystemClock.elapsedRealtime() - h < 60000) {
                return;
            }
            synchronized (qi6.class) {
                if (g) {
                    return;
                }
                g = true;
                new Thread(new ni6((byte) 0, currentTimeMillis), "LocalTranslateSizes").start();
            }
        }
    }

    public static long r(String str) {
        Long l2 = (Long) f.get(str);
        if (l2 != null) {
            return l2.longValue();
        }
        SharedPreferences g1 = mk7.g1();
        return g1.getLong("ltr_size_" + str, 0L);
    }

    public static String[] s(String str) {
        return new String[]{str, sh4.q(str, "_in")};
    }

    public static String t(HttpURLConnection httpURLConnection, long j2) {
        String headerField = httpURLConnection.getHeaderField("ETag");
        StringBuilder sb = new StringBuilder();
        sb.append(j2);
        sb.append("/");
        if (headerField == null) {
            headerField = "";
        }
        sb.append(headerField);
        return sb.toString();
    }

    public static String[] u(String str) {
        return new String[]{"core", str, sh4.q(str, "_out")};
    }

    public static int v(String str) {
        int[] iArr;
        int h2;
        if (str == null) {
            iArr = null;
        } else {
            iArr = (int[]) c.get(str);
        }
        if (iArr == null || (h2 = zt6.h("ltr_variant_", str, mk7.g1(), 0)) < 0 || h2 >= iArr.length) {
            return 0;
        }
        return h2;
    }

    public static String w(int i2, String str) {
        String str2;
        String H0 = h2f.H0(str, null, null);
        if (H0 != null) {
            str2 = h2f.B0(H0);
        } else {
            str2 = str;
        }
        String[] x = x(str);
        if (x != null && i2 >= 0 && i2 < x.length) {
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            sb.append(" (");
            return h50.k(sb, x[i2], ")");
        }
        return str2;
    }

    public static String[] x(String str) {
        int[] iArr;
        if (str == null) {
            iArr = null;
        } else {
            iArr = (int[]) c.get(str);
        }
        if (iArr == null) {
            return null;
        }
        String[] strArr = new String[iArr.length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            strArr[i2] = fj6.M0(iArr[i2], null);
        }
        return strArr;
    }
}
