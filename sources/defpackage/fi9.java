package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.util.SparseArray;
import java.util.WeakHashMap;
public abstract class fi9 {
    public static final ThreadLocal a = new ThreadLocal();
    public static final WeakHashMap b = new WeakHashMap(0);
    public static final Object c = new Object();

    public static void a(ei9 ei9Var, int i, ColorStateList colorStateList, Resources.Theme theme) {
        synchronized (c) {
            WeakHashMap weakHashMap = b;
            SparseArray sparseArray = (SparseArray) weakHashMap.get(ei9Var);
            if (sparseArray == null) {
                sparseArray = new SparseArray();
                weakHashMap.put(ei9Var, sparseArray);
            }
            sparseArray.append(i, new di9(colorStateList, ei9Var.a.getConfiguration(), theme));
        }
    }
}
