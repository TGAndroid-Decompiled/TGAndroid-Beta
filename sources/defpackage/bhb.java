package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;
public abstract class bhb {
    public static final HashMap a = new HashMap();
    public static final HashMap b;

    static {
        String[] strArr = {"get", "has", "literal", "match", "case", "coalesce", "interpolate", "step", "zoom", "geometry-type", "in", "boolean", "number", "string", "to-string", "to-number", "to-boolean", "!", "==", "!=", "<", "<=", ">", ">=", "all", "any", "+", "-", "*", "/", "%", "min", "max", "upcase", "downcase", "concat", "to-color", "id"};
        for (int i = 0; i < 38; i++) {
            a.put(strArr[i], 0);
        }
        b = new HashMap();
    }

    public static bhb a(Object obj) {
        vgb d;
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
                        bhb a2 = a(jSONArray.opt(2));
                        int length2 = (jSONArray.length() - 3) / 2;
                        double[] dArr = new double[length2];
                        bhb[] bhbVarArr = new bhb[length2];
                        while (i < length2) {
                            int i2 = i << 1;
                            dArr[i] = jSONArray.optDouble(i2 + 3);
                            bhbVarArr[i] = a(jSONArray.opt(i2 + 4));
                            i++;
                        }
                        return new wgb(a2, d3, dArr, bhbVarArr);
                    case 1:
                        bhb a3 = a(jSONArray.opt(1));
                        bhb a4 = a(jSONArray.opt(2));
                        int length3 = (jSONArray.length() - 3) / 2;
                        double[] dArr2 = new double[length3];
                        bhb[] bhbVarArr2 = new bhb[length3];
                        while (i < length3) {
                            int i3 = i << 1;
                            dArr2[i] = jSONArray.optDouble(i3 + 3);
                            bhbVarArr2[i] = a(jSONArray.opt(i3 + 4));
                            i++;
                        }
                        return new zgb(a3, a4, dArr2, bhbVarArr2);
                    case 2:
                        return new Object();
                    case 3:
                        bhb a5 = a(jSONArray.opt(1));
                        int length4 = (jSONArray.length() - 3) / 2;
                        Object[][] objArr = new Object[length4];
                        bhb[] bhbVarArr3 = new bhb[length4];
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
                            bhbVarArr3[i4] = a(jSONArray.opt(i5 + 3));
                        }
                        return new ygb(a5, objArr, bhbVarArr3, a(jSONArray.opt(jSONArray.length() - 1)));
                    case 4:
                        return new xgb(e(jSONArray.opt(1)));
                    default:
                        bhb[] bhbVarArr4 = new bhb[jSONArray.length() - 1];
                        for (int i7 = 1; i7 < jSONArray.length(); i7++) {
                            bhbVarArr4[i7 - 1] = a(jSONArray.opt(i7));
                        }
                        return new ugb(optString, bhbVarArr4);
                }
            }
            return new xgb(e(jSONArray));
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
                bhb[] bhbVarArr5 = new bhb[length];
                for (int i8 = 0; i8 < length; i8++) {
                    JSONArray optJSONArray3 = optJSONArray2.optJSONArray(i8);
                    dArr3[i8] = optJSONArray3.optDouble(0);
                    bhbVarArr5[i8] = a(optJSONArray3.opt(1));
                }
                return new wgb(new Object(), jSONObject.optDouble("base", 1.0d), dArr3, bhbVarArr5);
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
            return new xgb(obj);
        }
        return new xgb(e(obj));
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

    public static defpackage.vgb d(java.lang.String r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bhb.d(java.lang.String):vgb");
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

    public Object c(wz4 wz4Var) {
        return Double.valueOf(wz4Var.a);
    }
}
