package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;
public abstract class gyb {
    public static final HashMap a = new HashMap();
    public static final HashMap b;

    static {
        String[] strArr = {"get", "has", "literal", "match", "case", "coalesce", "interpolate", "step", "zoom", "geometry-type", "in", "boolean", "number", "string", "to-string", "to-number", "to-boolean", "!", "==", "!=", "<", "<=", ">", ">=", "all", "any", "+", "-", "*", "/", "%", "min", "max", "upcase", "downcase", "concat", "to-color", "id"};
        for (int i = 0; i < 38; i++) {
            a.put(strArr[i], 0);
        }
        b = new HashMap();
    }

    public static gyb a(Object obj) {
        ayb d;
        int length;
        double d2 = 1.0d;
        int i = 0;
        if (obj instanceof JSONArray) {
            JSONArray jSONArray = (JSONArray) obj;
            if (jSONArray.length() > 0 && (jSONArray.opt(0) instanceof String) && a.containsKey(jSONArray.optString(0))) {
                String optString = jSONArray.optString(0);
                optString.getClass();
                char c = 65535;
                switch (optString.hashCode()) {
                    case -2010588927:
                        if (optString.equals("interpolate")) {
                            c = 0;
                            break;
                        }
                        break;
                    case 3540684:
                        if (optString.equals("step")) {
                            c = 1;
                            break;
                        }
                        break;
                    case 3744723:
                        if (optString.equals("zoom")) {
                            c = 2;
                            break;
                        }
                        break;
                    case 103668165:
                        if (optString.equals("match")) {
                            c = 3;
                            break;
                        }
                        break;
                    case 182460591:
                        if (optString.equals("literal")) {
                            c = 4;
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                        JSONArray optJSONArray = jSONArray.optJSONArray(1);
                        if (optJSONArray != null && "exponential".equals(optJSONArray.optString(0))) {
                            d2 = optJSONArray.optDouble(1, 1.0d);
                        }
                        double d3 = d2;
                        gyb a2 = a(jSONArray.opt(2));
                        int length2 = (jSONArray.length() - 3) / 2;
                        double[] dArr = new double[length2];
                        gyb[] gybVarArr = new gyb[length2];
                        while (i < length2) {
                            int i2 = i << 1;
                            dArr[i] = jSONArray.optDouble(i2 + 3);
                            gybVarArr[i] = a(jSONArray.opt(i2 + 4));
                            i++;
                        }
                        return new byb(a2, d3, dArr, gybVarArr);
                    case 1:
                        gyb a3 = a(jSONArray.opt(1));
                        gyb a4 = a(jSONArray.opt(2));
                        int length3 = (jSONArray.length() - 3) / 2;
                        double[] dArr2 = new double[length3];
                        gyb[] gybVarArr2 = new gyb[length3];
                        while (i < length3) {
                            int i3 = i << 1;
                            dArr2[i] = jSONArray.optDouble(i3 + 3);
                            gybVarArr2[i] = a(jSONArray.opt(i3 + 4));
                            i++;
                        }
                        return new eyb(a3, a4, dArr2, gybVarArr2);
                    case 2:
                        return new Object();
                    case 3:
                        gyb a5 = a(jSONArray.opt(1));
                        int length4 = (jSONArray.length() - 3) / 2;
                        Object[][] objArr = new Object[length4];
                        gyb[] gybVarArr3 = new gyb[length4];
                        for (int i4 = 0; i4 < length4; i4++) {
                            int i5 = i4 << 1;
                            Object opt = jSONArray.opt(i5 + 2);
                            if (opt instanceof JSONArray) {
                                JSONArray jSONArray2 = (JSONArray) opt;
                                objArr[i4] = new Object[jSONArray2.length()];
                                for (int i6 = 0; i6 < jSONArray2.length(); i6++) {
                                    objArr[i4][i6] = e(jSONArray2.opt(i6));
                                }
                            } else {
                                Object[] objArr2 = new Object[1];
                                objArr2[0] = e(opt);
                                objArr[i4] = objArr2;
                            }
                            gybVarArr3[i4] = a(jSONArray.opt(i5 + 3));
                        }
                        return new dyb(a5, objArr, gybVarArr3, a(jSONArray.opt(jSONArray.length() - 1)));
                    case 4:
                        return new cyb(e(jSONArray.opt(1)));
                    default:
                        gyb[] gybVarArr4 = new gyb[jSONArray.length() - 1];
                        for (int i7 = 1; i7 < jSONArray.length(); i7++) {
                            gybVarArr4[i7 - 1] = a(jSONArray.opt(i7));
                        }
                        return new zxb(optString, gybVarArr4);
                }
            }
            return new cyb(e(jSONArray));
        }
        if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject.has("stops")) {
                JSONArray optJSONArray2 = jSONObject.optJSONArray("stops");
                if (optJSONArray2 == null) {
                    length = 0;
                } else {
                    length = optJSONArray2.length();
                }
                double[] dArr3 = new double[length];
                gyb[] gybVarArr5 = new gyb[length];
                for (int i8 = 0; i8 < length; i8++) {
                    JSONArray optJSONArray3 = optJSONArray2.optJSONArray(i8);
                    dArr3[i8] = optJSONArray3.optDouble(0);
                    gybVarArr5[i8] = a(optJSONArray3.opt(1));
                }
                return new byb(new Object(), jSONObject.optDouble("base", 1.0d), dArr3, gybVarArr5);
            }
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (!str.startsWith("#") && !str.startsWith("rgb") && !str.startsWith("hsl")) {
                d = null;
            } else {
                d = d(str);
            }
            if (d != null) {
                obj = d;
            }
            return new cyb(obj);
        }
        return new cyb(e(obj));
    }

    public static boolean b(Object obj, Object obj2) {
        if (obj != null && obj2 != null) {
            if ((obj instanceof Double) && (obj2 instanceof Double)) {
                if (((Double) obj).doubleValue() != ((Double) obj2).doubleValue()) {
                    return false;
                }
                return true;
            }
            return obj.equals(obj2);
        } else if (obj != obj2) {
            return false;
        } else {
            return true;
        }
    }

    public static defpackage.ayb d(java.lang.String r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gyb.d(java.lang.String):ayb");
    }

    public static Object e(Object obj) {
        if (obj != null && obj != JSONObject.NULL) {
            if (obj instanceof Number) {
                return Double.valueOf(((Number) obj).doubleValue());
            }
            if (obj instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) obj;
                ArrayList arrayList = new ArrayList(jSONArray.length());
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(e(jSONArray.opt(i)));
                }
                return arrayList;
            }
            return obj;
        }
        return null;
    }

    public static float f(Object obj, float f) {
        if (obj instanceof Double) {
            return ((Double) obj).floatValue();
        }
        if (obj instanceof Boolean) {
            if (((Boolean) obj).booleanValue()) {
                return 1.0f;
            }
            return 0.0f;
        }
        return f;
    }

    public static String g(Object obj) {
        if (obj instanceof Double) {
            double doubleValue = ((Double) obj).doubleValue();
            if (doubleValue == Math.rint(doubleValue) && Math.abs(doubleValue) < 1.0E15d) {
                return Long.toString((long) doubleValue);
            }
            return Double.toString(doubleValue);
        }
        return String.valueOf(obj);
    }

    public static boolean h(Object obj) {
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof Double) {
            if (((Double) obj).doubleValue() == 0.0d) {
                return false;
            }
            return true;
        } else if (obj instanceof String) {
            return !((String) obj).isEmpty();
        } else {
            if (obj == null) {
                return false;
            }
            return true;
        }
    }

    public Object c(s65 s65Var) {
        return Double.valueOf(s65Var.a);
    }
}
