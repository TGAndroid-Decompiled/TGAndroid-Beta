package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.TreeSet;
public final class u77 {
    public final Context a;
    public final String b;

    public u77(Context context) {
        String str;
        if (Build.VERSION.SDK_INT > 28) {
            str = "date_modified";
        } else {
            str = "datetaken";
        }
        this.b = str;
        this.a = context;
    }

    public final long[] a(Uri uri, boolean z) {
        long j;
        Cursor query = this.a.getContentResolver().query(uri, new String[]{"_id"}, "_data IS NOT NULL AND _data != ''", null, null);
        try {
            if (query != null) {
                int count = query.getCount();
                long[] jArr = new long[count];
                int i = 0;
                while (query.moveToNext() && i < count) {
                    int i2 = i + 1;
                    int i3 = query.getInt(0);
                    if (z) {
                        j = 4294967296L;
                    } else {
                        j = 0;
                    }
                    jArr[i] = j | (i3 & 4294967295L);
                    i = i2;
                }
                if (i != count) {
                    jArr = Arrays.copyOf(jArr, i);
                }
                query.close();
                return jArr;
            }
            throw new IllegalStateException("MediaStore returned no cursor for " + uri);
        } catch (Throwable th) {
            if (query != null) {
                try {
                    query.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final ue3 b(String str, String[] strArr) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap = new HashMap();
        c(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false, str, strArr, arrayList, hashMap);
        c(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, str, strArr, arrayList2, hashMap);
        return new ue3((Object) ((sx4[]) arrayList.toArray(new sx4[0])), (Object) ((sx4[]) arrayList2.toArray(new sx4[0])), (Object) hashMap, false, (byte) 6);
    }

    public final void c(Uri uri, boolean z, String str, String[] strArr, ArrayList arrayList, HashMap hashMap) {
        int i;
        int i2;
        int i3;
        int i4;
        String str2 = this.b;
        int i5 = 8;
        int i6 = 7;
        int i7 = 6;
        int i8 = 4;
        int i9 = 2;
        int i10 = 5;
        Cursor query = this.a.getContentResolver().query(uri, z ? new String[]{"_id", "bucket_id", "bucket_display_name", "_data", str2, "duration", "width", "height", "_size"} : new String[]{"_id", "bucket_id", "bucket_display_name", "_data", str2, "orientation", "width", "height", "_size"}, str, strArr, str2.concat(" DESC"));
        try {
            if (query != null) {
                arrayList.ensureCapacity(arrayList.size() + query.getCount());
                while (query.moveToNext()) {
                    String string = query.getString(3);
                    if (!TextUtils.isEmpty(string)) {
                        int i11 = query.getInt(1);
                        if (!hashMap.containsKey(Integer.valueOf(i11))) {
                            i = i9;
                            hashMap.put(Integer.valueOf(i11), query.getString(i));
                        } else {
                            i = i9;
                        }
                        int i12 = query.getInt(0);
                        int i13 = i8;
                        long j = query.getLong(i13);
                        if (z) {
                            i3 = 0;
                            i2 = i10;
                        } else {
                            i2 = i10;
                            i3 = query.getInt(i2);
                        }
                        if (z) {
                            i4 = (int) (query.getLong(i2) / 1000);
                        } else {
                            i4 = 0;
                        }
                        int i14 = i7;
                        int i15 = i6;
                        int i16 = i5;
                        arrayList.add(new sx4(i12, i11, i3, i4, query.getInt(i14), query.getInt(i15), j, query.getLong(i16), string, z));
                        i8 = i13;
                        i9 = i;
                        i10 = i2;
                        i7 = i14;
                        i6 = i15;
                        i5 = i16;
                    }
                }
                query.close();
                return;
            }
            throw new IllegalStateException("MediaStore returned no cursor for " + uri);
        } catch (Throwable th) {
            if (query != null) {
                try {
                    query.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final je4 d() {
        if (Build.VERSION.SDK_INT >= 30) {
            Context context = this.a;
            TreeSet treeSet = new TreeSet(MediaStore.getExternalVolumeNames(context));
            if (treeSet.size() != 1) {
                return null;
            }
            String str = (String) treeSet.iterator().next();
            long generation = MediaStore.getGeneration(context, str);
            ?? obj = new Object();
            obj.a = str + ":" + MediaStore.getVersion(context, str);
            obj.b = generation;
            return obj;
        }
        return null;
    }
}
