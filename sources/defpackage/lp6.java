package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
public final class lp6 {
    public static final Set e = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("a", "abbr", "acronym", "b", "bdo", "big", "br", "button", "cite", "code", "dfn", "em", "i", "img", "input", "kbd", "label", "map", "object", "q", "samp", "script", "select", "small", "span", "strong", "sub", "sup", "textarea", "time", "tt", "var")));
    public static final Set f = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("area", "base", "br", "col", "embed", "hr", "img", "input", "keygen", "link", "meta", "param", "source", "track", "wbr")));
    public static final Set g = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("address", "article", "aside", "blockquote", "canvas", "dd", "div", "dl", "dt", "fieldset", "figcaption", "figure", "footer", "form", "h1", "h2", "h3", "h4", "h5", "h6", "header", "hgroup", "hr", "li", "main", "nav", "noscript", "ol", "output", "p", "pre", "section", "table", "tfoot", "ul", "video")));
    public final ArrayList a = new ArrayList(0);
    public sl5 b = new sl5("", 0, Collections.EMPTY_MAP, null);
    public boolean c;
    public boolean d;

    public lp6(yj2 yj2Var, rfi rfiVar) {
    }

    public static Map a(w0f w0fVar) {
        boolean z;
        b00 b00Var = w0fVar.m;
        int i = b00Var.a;
        if (i > 0) {
            HashMap hashMap = new HashMap(i);
            int i2 = 0;
            while (true) {
                if (i2 < b00Var.a) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    String str = b00Var.c[i2];
                    String str2 = b00Var.b[i2];
                    if (str == null) {
                        str = "";
                    }
                    ?? obj = new Object();
                    if (str2 != null) {
                        obj.a = str2.trim();
                        if (str2.length() != 0) {
                            obj.b = str;
                            obj.c = b00Var;
                            i2++;
                            hashMap.put(obj.a.toLowerCase(Locale.US), obj.b);
                        } else {
                            qf6.j("String must not be empty");
                            return null;
                        }
                    } else {
                        qf6.j("Object must not be null");
                        return null;
                    }
                } else {
                    return DesugarCollections.unmodifiableMap(hashMap);
                }
            }
        } else {
            return Collections.EMPTY_MAP;
        }
    }

    public final void b(java.lang.Appendable r17, java.lang.String r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lp6.b(java.lang.Appendable, java.lang.String):void");
    }
}
