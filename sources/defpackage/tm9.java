package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.util.SparseArray;
import java.util.WeakHashMap;
public abstract class tm9 {
    public static final ThreadLocal a = new ThreadLocal();
    public static final WeakHashMap b = new WeakHashMap(0);
    public static final Object c = new Object();

    public static void a(sm9 sm9Var, int i, ColorStateList colorStateList, Resources.Theme theme) {
        synchronized (c) {
            WeakHashMap weakHashMap = b;
            SparseArray sparseArray = (SparseArray) weakHashMap.get(sm9Var);
            if (sparseArray == null) {
                sparseArray = new SparseArray();
                weakHashMap.put(sm9Var, sparseArray);
            }
            sparseArray.append(i, new rm9(colorStateList, sm9Var.a.getConfiguration(), theme));
        }
    }
}
