package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.util.SparseArray;
import java.util.WeakHashMap;
public abstract class ij9 {
    public static final ThreadLocal a = new ThreadLocal();
    public static final WeakHashMap b = new WeakHashMap(0);
    public static final Object c = new Object();

    public static void a(hj9 hj9Var, int i, ColorStateList colorStateList, Resources.Theme theme) {
        synchronized (c) {
            WeakHashMap weakHashMap = b;
            SparseArray sparseArray = (SparseArray) weakHashMap.get(hj9Var);
            if (sparseArray == null) {
                sparseArray = new SparseArray();
                weakHashMap.put(hj9Var, sparseArray);
            }
            sparseArray.append(i, new gj9(colorStateList, hj9Var.a.getConfiguration(), theme));
        }
    }
}
